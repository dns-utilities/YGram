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
if ($factory -notmatch '(?s)leftShortcut == 1.+?return new org\.telegram\.ui\.ygram\.SavedMessagesTab\(' -or
    $factory -notmatch '(?s)leftShortcut == 2.+?return new org\.telegram\.ui\.ygram\.StarredMessagesActivity\.Tab\(' -or
    $factory -notmatch '(?s)leftShortcut == 3.+?return new org\.telegram\.ui\.ygram\.ActivityFeed\(true\)' -or
    $tabs.Contains('index == INDEX_NEWS && leftShortcut != 0')) {
    throw 'Saved, Starred and Activity must resolve in the pager, including on swipes.'
}
$reveal = Get-Content -Raw "$ui/ygram/AccountReveal.java"
if (!$tabs.Contains('AccountReveal.run(activity, tabs[INDEX_PROFILE]') -or
    !$reveal.Contains('getWindow().getDecorView()') -or !$reveal.Contains('coverRadius(x, y, width, height)') -or
    !$reveal.Contains('FLAG_SECURE') -or !$reveal.Contains('getOverlay().remove(') -or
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
if ($tabs.Contains('shortcutBarFactor') -or $tabs.Contains('getPageBottomInset(') -or
    $pager.Contains('getPageBottomInset(') -or $tabs.Contains('alpha *= 1f - viewPager.getPositionVisibility(positionNewsOrContacts())') -or
    !$stars.Contains('R.string.YGramNothingStarred') -or !$stars.Contains('R.string.YGramEmptyCategory')) {
    throw 'Keep the tab bar above both shortcuts and show an explicit empty Starred state.'
}
# Both scrolling pages supply their own backdrop. Only the lists reserve clearance.
$saved = Get-Content -Raw "$ui/ygram/SavedMessagesTab.java"
$media = Get-Content -Raw "$ui/Components/MediaActivity.java"
if ($factory.Contains('new ChatActivity(') -or $saved.Contains('ChatActivityEnterView') -or
    !$saved.Contains('getBaseSimpleGlass().getGlassSource()') -or
    !$saved.Contains('getBaseSimpleGlass().getFrostedGlassSource()') -or
    !$media.Contains('SavedMessagesTab ? dp(DialogsActivity.MAIN_TABS_HEIGHT_WITH_MARGINS)') -or
    !$saved.Contains('extends MediaActivity') -or !$saved.Contains('SharedMediaLayout.TAB_SAVED_DIALOGS') -or
    !$saved.Contains('getClientUserId()') -or !$saved.Contains('sharedMediaPreloader.removeDelegate(this)')) {
    throw 'Check the embedded Saved reader, self-chat route, privacy and footer clearance.'
}
$menu = Get-Content -Raw "$ui/SettingsActivity.java"
$restart = Get-Content -Raw "$ui/ygram/RestartPrompt.java"
if (!$menu.Contains('R.drawable.msg_reset, context.getString(R.string.YGramRestart)') -or
    !$menu.Contains('RestartPrompt.show(SettingsActivity.this') -or
    !$restart.Contains('Intent.makeRestartActivityTask(') -or
    !$restart.Contains('setNegativeButton(') -or !$restart.Contains('setPositiveButton(') -or
    !$theme.Contains('wheel.bind(prefs.getInt("ygram_left_shortcut"') -or !$theme.Contains('wheel::reset') -or
    ([regex]::Matches($theme, 'RestartPrompt\.show\(')).Count -ne 3) {
    throw 'Check the manual restart action and all three layout confirmation paths.'
}
$library = Get-Content -Raw "$ui/ygram/MediaListFragment.java"
if ($stars -notmatch 'class Tab extends StarredMessagesActivity' -or
    !$stars.Contains('extends MediaListFragment') -or !$library.Contains('implements MainTabsActivity.TabFragmentDelegate') -or
    !$library.Contains('SharedMediaLayout.attachMediaTabs') -or !$library.Contains('SharedMediaLayout.styleMediaTabs') -or
    !$stars.Contains('StarRef.filter(') -or !$stars.Contains('menu.addChecked(filter == null') -or
    !$stars.Contains('AlertsCreator.createSingleChoiceDialog') -or
    !$library.Contains('getBaseSimpleGlass().getGlassSource()') -or
    !$library.Contains('getBaseSimpleGlass().getFrostedGlassSource()') -or
    $library -notmatch '(?s)BaseFragmentSimpleGlass\.setListViewParams\(listView,[^;]+DialogsActivity\.MAIN_TABS_HEIGHT_WITH_MARGINS') {
    throw 'Check the Starred list backdrop, native footer fade and last-row clearance.'
}
$export = Get-Content -Raw "$ui/ygram/ChatExport.java"
$manifest = Get-Content -Raw "$root/AndroidManifest.xml"
$chat = Get-Content -Raw "$ui/ChatActivity.java"
$users = Get-Content -Raw "$ui/ChatUsersActivity.java"
$preview = Get-Content -Raw "$ui/ContentPreviewViewer.java"
$keyboard = Get-Content -Raw "$ui/Components/EmojiView.java"
$composer = Get-Content -Raw "$ui/Components/ChatActivityEnterView.java"
$gif = Get-Content -Raw "$ui/ygram/GifSticker.java"
$pack = Get-Content -Raw "$ui/ygram/wa/PackExport.java"
$picker = Get-Content -Raw "$ui/ygram/StickerPackPicker.java"
$cell = Get-Content -Raw "$ui/Cells/ChatMessageCell.java"
$folders = Get-Content -Raw "$ui/Components/FilterTabsView.java"
if (!$gif.Contains('NotificationCenter.fileLoaded') -or $gif.Contains('Thread.sleep') -or
    $gif.Contains('setPositiveButton') -or !$gif.Contains('ALERT_TYPE_SPINNER') -or
    !$chat.Contains('canAddSticker(selectedObject)') -or !$cell.Contains('delegate.canOpenLooseSticker(currentMessageObject)') -or
    !$picker.Contains('TL_messages_getMyStickers') -or !$picker.Contains('Emoji.parseEmojis(value, count)') -or
    !$picker.Contains('TL_stickers_addStickerToSet') -or !$picker.Contains('if (!hasRegularPack) chooseEmoji(null)') -or
    !$picker.Contains('TL_stickers_createStickerSet') -or !$picker.Contains('fresh.id != message.getId()') -or
    !$picker.Contains('!refreshed && valid()') -or
    !$picker.Contains('UserConfig.selectedAccount == account')) {
    throw 'Check one-tap GIF conversion, tap routing and explicit owner-only sticker pack editing.'
}
if (!$saved.Contains('this::onInsetsInternal') -or !$saved.Contains('simpleActionBar.setBackButtonDrawable(null)') -or
    !$saved.Contains('FragmentFloatingButton.createDefaultLayoutParams()') -or !$saved.Contains('presentFragment(new ChatActivity(args))') -or
    !$stars.Contains('ItemOptions.makeOptions(this, categoryMenu)') -or $stars.Contains('choose(null)') -or
    !$folders.Contains('canvas.clipPath(tagClip)') -or !$folders.Contains('if (useFolderTags()) return;') -or
    !$export.Contains('option(list, R.string.YGramAdvanced, false') -or
    !$export.Contains('useFilters ? senders.getText()') -or !$export.Contains('useFilters ? contains.getText()')) {
    throw 'Check the embedded header, floating button, anchored category menu, folder bounds and optional filters.'
}
$photos = Get-Content -Raw "$ui/PhotoViewer.java"
$sender = Get-Content -Raw "$root/java/org/telegram/messenger/SendMessagesHelper.java"
if (!$preview.Contains('delegate.sendGifSticker(source)') -or !$keyboard.Contains('delegate.sendGifSticker(gif)') -or
    !$composer.Contains('GifSticker.start(parentFragment') -or $chat.Contains('YGRAM_GIF') -or
    $gif -match 'createStickerSet|addStickerToSet' -or $pack.Contains('YGramWAParts') -or
    !$pack.Contains('startActivityForResult') -or !$pack.Contains('open(pending.get(position))') -or
    !$photos.Contains('PhotoTimer.pick(') -or !$sender.Contains('PhotoTimer.sent(currentAccount, newMsgObj)') -or
    !$chat.Contains('lazilyAddSubItem(YGRAM_EXPORT') -or $chat.Contains('setSubItemShown(YGRAM_EXPORT') -or
    !$chat.Contains('ChatExport.allowed(ChatActivity.this)') -or !$users.Contains('toggleRemoved(position)')) {
    throw 'Check the keyboard GIF, sequential sticker transfer, timer, export and inline moderation paths.'
}
if ($saved.Contains('CategoryStrip') -or $stars.Contains('CategoryStrip') -or
    !$library.Contains('ScrollSlidingTextTabStrip') -or !$stars.Contains('args.putInt("message_id", ref.message)') -or
    !$tabs.Contains('getMessagesController().newsFeedAllowed()') -or
    !$chat.Contains('YGramOption.SAVED_SWIPE.enabled()') -or
    !$chat.Contains('message.canDeleteMessage(false, currentChat)') -or
    !$users.Contains('type == TYPE_BANNED && !isCommunity && ChatObject.canBlockUsers(currentChat)')) {
    throw 'Check native saved dialogs, categories, server News eligibility, gesture and moderation guards.'
}
if ($manifest -notmatch '(?s)<provider android:name="org\.telegram\.ui\.ygram\.wa\.XgramWaStickerProvider"[^>]+android:readPermission="com.whatsapp.sticker.READ"' -or
    $export.IndexOf('if (!filter.accepts(') -lt 0 -or
    $export.IndexOf('if (!filter.accepts(') -gt $export.IndexOf('file = attachment(')) {
    throw 'Check WhatsApp provider access and filtering before media downloads.'
}
$dialogs = Get-Content -Raw "$ui/DialogsActivity.java"
$feed = Get-Content -Raw "$ui/ygram/ActivityFeed.java"
$bot = Get-Content -Raw "$ui/ygram/BotDestinations.java"
$share = Get-Content -Raw "$ui/Components/ShareAlert.java"
if (!$saved.Contains('R.drawable.floating_pencil') -or
    $chat -notmatch '(?s)canAddSticker\(message\) && !MessageObject.isStickerHasSet\(message.getDocument\(\)\)\) \{\s+createMenu\(cell, true,' -or
    !$chat.Contains('if (showQuickForward()) return;') -or !$chat.Contains('batch.size() != canForwardMessagesCount') -or
    !$share.Contains('hideSendersNameView.setChecked(!showSendersName)') -or !$share.Contains('YGramOption.HIDE_FORWARD_NAME.enabled()')) {
    throw 'Check the loose sticker menu, Saved pencil and quick forwarding controls.'
}
if (!$dialogs.Contains('activityBell.setEnabled(visibility >= 0.95f)') -or
    !$dialogs.Contains('if (activityBell != null) checkUi_itemOptionsVisibility()') -or
    !$feed.Contains('owner != getUserConfig().getClientUserId()') -or !$feed.Contains('MessageTools.canKeep(m)') -or
    !$feed.Contains('MessageObject.getReplyToDialogId(m) == dialog') -or
    !$feed.Contains('WHERE uid=? AND mid=? AND out=1') -or $feed -match 'markDialogAsRead|sendRequest\(|getSharedPreferences\(' -or
    !$bot.Contains('if (!ready(t))') -or !$bot.Contains('TL_channelParticipantAdmin') -or
    !$bot.Contains('YGramBotConfirm') -or !$bot.Contains('TL_channels_getParticipant')) {
    throw 'Check Activity cache boundaries and the reviewed bot destination queue.'
}
$wheel = Get-Content -Raw "$ui/ygram/ShortcutPicker.java"
$strip = Get-Content -Raw "$ui/Components/ScrollSlidingTextTabStrip.java"
$strings = Get-Content -Raw "$root/res/values/strings.xml"
foreach ($match in [regex]::Matches($stars, 'formatPluralString\("([^"]+)"')) {
    $key = $match.Groups[1].Value
    if (!$strings.Contains('name="' + $key + '_other"')) {throw "Missing Starred plural $key"}
}
if (!$wheel.Contains('NumberPicker') -or !$wheel.Contains('SCROLL_STATE_IDLE') -or !$wheel.Contains('ACTION_CANCEL') -or
    !$folders.Contains('TagStyle.draw') -or !$strip.Contains('TagStyle.draw') -or !(Get-Content -Raw "$ui/Components/SharedMediaLayout.java").Contains('tabs.enableMediaTags()') -or
    !$library.Contains('tabs.selectTabWithId') -or !$library.Contains('selectedPage() == 0') -or
    !$saved.Contains('simpleActionBar.updateColors()') -or !$stars.Contains('loadingItem()') -or
    $stars.Contains('R.string.Loading') -or !$cell.Contains('starMarker = hasStar(messageObject)') -or
    !$bot.Contains('UItem.asProfileCell(c)') -or !$bot.Contains('dialogsMyChannels') -or
    !$bot.Contains('dialogsMyGroups') -or !$bot.Contains('dialogsCanAddUsers')) {
    throw 'Check shared tab styling, swipe ownership, Saved theme rebinding, star timing and native bot rows.'
}
foreach ($glyph in 'saved','star','activity') {
    $icon = "ygram_${glyph}_filled"
    $vector = [xml](Get-Content -Raw "$root/res/drawable/$icon.xml")
    if ($vector.vector.viewportWidth -ne '24' -or $vector.vector.viewportHeight -ne '24' -or
        !(Get-Content -Raw "$ui/Components/glass/GlassTabView.java").Contains("R.drawable.$icon")) {throw "Check selected glyph $glyph"}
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
    if ($label -match 'Info$|^YGram(StarShort|SavedShort|News|Standard|Restart|Stars)$') {continue}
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
