# Run from the checkout root. Complements tap-through tests on the supported phone.
$ErrorActionPreference = 'Stop'
$root = 'TMessagesProj/src/main'
$ui = "$root/java/org/telegram/ui"
$settings = Get-Content -Raw "$ui/ProfileActivity.java"
$theme = Get-Content -Raw "$ui/ThemeActivity.java"
$privacy = Get-Content -Raw "$ui/PrivacySettingsActivity.java"
# The tab title and click handler alone cannot redirect a gesture. Both paths use the pager factory.
$tabs = Get-Content -Raw "$ui/MainTabsActivity.java"
$factoryStart = $tabs.IndexOf('protected BaseFragment createBaseFragmentAt(')
$factoryEnd = $tabs.IndexOf('return new NewsActivity();', $factoryStart)
if ($factoryEnd -le $factoryStart) {throw 'Check the stock News route after upstream changes.'}
$factory = $tabs.Substring($factoryStart, $factoryEnd - $factoryStart)
if ($factory -notmatch '(?s)leftShortcut == 1.+?return new ChatActivity\(' -or
    $factory -notmatch '(?s)leftShortcut == 2.+?return new org\.telegram\.ui\.ygram\.StarredMessagesActivity\.Tab\(' -or
    $tabs.Contains('index == INDEX_NEWS && leftShortcut != 0')) {
    throw 'Saved and Starred must both resolve in the pager, including on swipes.'
}
if ($tabs -notmatch 'veil.setBounds\(0, 0, root.getWidth\(\), root.getHeight\(\)\)' -or
    $tabs -notmatch 'tabsView.circularProfile && !callsTabShown' -or
    $theme -match 'classicRow' -or
    $settings -notmatch 'YGramGlass\).*"glassRow".*THEME_TYPE_THEMES_BROWSER') {
    throw 'Check account transition bounds, detached Profile and the Themes destination.'
}
# Telegram's ItemOptions takes and clears the view listener on long press. Profile needs
# its own dispatch while still delegating unclaimed events to the original tab.
$glassTab = Get-Content -Raw "$ui/Components/glass/GlassTabView.java"
$swipe = Get-Content -Raw "$ui/ygram/ProfileAccountSwipe.java"
$pager = Get-Content -Raw "$ui/ViewPagerActivity.java"
$stars = Get-Content -Raw "$ui/ygram/StarredMessagesActivity.java"
if ($glassTab -notmatch '(?s)class ProfileTab extends GlassTabView.+?dispatchTouchEvent\(.+?swipe\.onProfileTouch\(this, event\).+?super\.dispatchTouchEvent\(event\)' -or
    !$glassTab.Contains('new ProfileTab(context,') -or $swipe.Contains('tab.setOnTouchListener(') -or
    !$tabs.Contains('R.string.MainTabsProfile, accountSwipe)')) {
    throw 'Profile swipe must remain attached on first launch and after the account menu closes.'
}
if ($tabs.Contains('shortcutBarFactor') -or !$tabs.Contains('getPageBottomInset(int position)') -or
    !$pager.Contains('pageParams.bottomMargin = getPageBottomInset(position)') -or
    !$stars.Contains('R.string.YGramNothingStarred') -or !$stars.Contains('R.string.YGramEmptyCategory')) {
    throw 'Keep the tab bar above both shortcuts and show an explicit empty Starred state.'
}
# The Starred page itself must extend behind the native bar. Reserve space on its
# scrollable list only and keep the full-page margin and shadow exception Saved-only.
if ($tabs -notmatch '(?s)getPageBottomInset\(int position\)\s*\{[^}]*return leftShortcut == 1 &&' -or
    $tabs -notmatch '(?s)private void checkUi_fadeView\(\).*?if \(leftShortcut == 1\)\s*\{[^}]*alpha \*= 1f - viewPager.getPositionVisibility' -or
    $stars -notmatch 'class Tab extends StarredMessagesActivity implements MainTabsActivity\.TabFragmentDelegate' -or
    !$stars.Contains('getBaseSimpleGlass().getGlassSource()') -or
    !$stars.Contains('getBaseSimpleGlass().getFrostedGlassSource()') -or
    $stars -notmatch '(?s)BaseFragmentSimpleGlass\.setListViewParams\(listView,[^;]+DialogsActivity\.MAIN_TABS_HEIGHT_WITH_MARGINS') {
    throw 'Check the Starred list backdrop, native footer fade and last-row clearance.'
}
$labels = ([xml](Get-Content -Raw "$root/res/values/ygram.xml")).resources.string.name
if (($labels | Sort-Object -Unique).Count -ne $labels.Count) { throw 'Duplicate setting label' }
$ids = @{}
$indexed = @{}
foreach ($line in $settings.Split([char]10)) {
    if ($line -notmatch 'new SearchResult\((\d+), .*?R.string.(YGram\w+)\), "(\w+)", getString\(R.string.(\w+)\)') {continue}
    $id = $Matches[1]
    $label = $Matches[2]
    $row = $Matches[3]
    $destination = if ($Matches[4] -eq 'PrivacySettings') {$privacy} else {$theme}
    if ($ids.ContainsKey($id) -or $label -cnotin $labels) {throw "Bad result $id $label"}
    if ($destination -cnotmatch "\b$row\s*=.*rowCount\+\+") {throw "Missing row for $label"}
    $ids[$id] = $true
    $indexed[$label] = $true
}
$surfaces = $theme + $privacy + (Get-Content -Raw "$ui/ygram/ChatOptionsSheet.java")
foreach ($label in [regex]::Matches($surfaces, 'R\.string\.(YGram\w+)') | ForEach-Object {$_.Groups[1].Value} | Sort-Object -Unique) {
    if ($label -cnotin $labels) {throw "Missing resource $label"}
    if ($label -match 'Info$|^YGram(StarShort|SavedShort|Standard|Restart|Stars)$') {continue}
    if (!$indexed.ContainsKey($label)) {throw "No settings search destination for $label"}
}
if (!$indexed.Count) {throw 'Empty YGram index'}
$icons = [xml](Get-Content -Raw 'TMessagesProj_App/src/main/res/values-anydpi-v23/branding.xml')
$icons = @($icons.resources.item | Where-Object { $_.type -eq 'mipmap' -and $_.name -match 'foreground_sa$' })
if (!$icons.Count) {throw 'Missing launcher previews'}
foreach ($icon in $icons) {
    if ($icon.InnerText -ne '@drawable/ygram_foreground') {throw "Preview must use inset foreground: $($icon.name)"}
}
"Validated $($indexed.Count) search results and $($icons.Count) launcher foreground mappings."
