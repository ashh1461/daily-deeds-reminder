# Graph Report - Daily Reminder  (2026-12-10)

## Corpus Check
- 254 files · ~3,085,214 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 33 file(s) not represented in the graph (top: .xml 19, .ttf 5, (none) 3)

## Summary
- 2761 nodes · 7646 edges · 158 communities (94 shown, 64 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 369 edges (avg confidence: 0.91)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `792cc6b6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MizanDataTest
- MainActivity.kt
- Daily Deeds Reminder v1.1.0 release notes
- Daily Deeds Reminder 1.1.1
- PreferencesManager
- PrayerTimes.kt
- DeedsRepositoryTest
- Prayer
- FavoriteKey
- QuranReaderScreen.kt
- Daily Deeds Reminder 1.2.2
- steps
- MafatihRepository
- DeviceLocation.kt
- Agent Directives & Operational Rules
- PrayerSettingsScreen.kt
- BlessedEvesTest
- ShiaCalendar
- build_mizan.py
- Repository Soul & Core Identity
- with
- .reminder
- NoteWords
- PrefsStorageInstrumentedTest
- Wird 1.8.1.4: the adhan can always be stopped, and the place can be changed from the adhan settings (pre-release)
- PrayerContext
- PrayerTimesScreen
- CoordinateInput
- MafatihRepositoryTest
- IslamicDecor.kt
- PrefsStorage
- TasbihState
- BackupCodec
- updates
- QuranPages
- QiblaScreen.kt
- Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)
- DayContentKind
- Place
- VoiceViewModel
- WorshipViewModel.kt
- ToolsViewModel
- Daily Deeds Reminder 1.2.1
- KhumsTest
- Test
- WeekdayContentScreen.kt
- ReaderFonts
- Daily Deeds Reminder 1.4.0
- AdhanService
- QuranRepository
- Google Play listing: draft answers (not submitted)
- QuranMushafScreen.kt
- Labels.kt
- PlaceSearch
- Wird 1.8.0 (formerly Daily Deeds Reminder)
- Test
- F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)
- THIRD_PARTY_NOTICES.md
- .handle
- Wird 1.8.3: the mushaf with TalkBack, a faster start, safer tasbih and khums (pre-release)
- WorshipViewModel
- KhumsDraft
- Test
- ToolsViewModel
- ToolsViewModel
- Daily Deeds Reminder 1.3.0
- Wird 1.8.1: the complete Tafsir al-Mizan
- Daily Deeds Reminder 1.5.0
- FavoritesScreen
- TodayScreen.kt
- VoiceAndPolicyTest
- QuranResume
- DataReloadsTest
- Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)
- Deed
- Test
- KhumsScreen
- v1.9.0: UI languages (Arabic, English, Persian)
- Daily Deeds Reminder 1.6.0
- VoiceStore
- Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)
- .isBootKey
- MizanHeader
- manifest.json
- materialtheme
- TodayHero
- WorshipViewModel.kt
- DeedCategory
- Daily Deeds Reminder 1.7.0
- Privacy policy / سياسة الخصوصية: Wird / ورد
- MushafPage
- PrayerAlarmConfig
- TodayScreen.kt
- Theme.kt
- .open
- ToolsViewModel.kt
- MainActivity
- Distribution: signing, verification, Google Play and Play Protect
- SettingsScreen
- Licence of the bundled text datasets
- MafatihViewModel
- AdhanFadeTest
- MushafFit.kt
- .nearest
- CounterWidgets.kt
- QadaFullDayTest
- Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)
- ToolScaffold
- Wird 1.8.1.1: reliability fixes (pre-release)
- AdhanModelsTest
- Test
- UiLanguageLeftoversTest
- Distribution: signing, verification, Google Play and Play Protect
- .date
- MizanData
- KhumsYear
- MushafFitCacheTest
- merge_stack.sh
- InputStream
- PlaceSearch
- Wird 1.8.1.2: two bundled adhan recordings (pre-release)
- NoEmptySourceFilesTest.kt
- Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)
- Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)
- SearchViewModel
- ZahraPanel
- WeekdayRoute
- DataReloads
- LocaleSupport
- merge_stack.sh
- AppSmokeInstrumentedTest.kt
- CoordinateRoundingTest.kt
- AppNavigation
- Findings
- BootReceiver.kt
- RtlContent
- MizanFormat
- .setUp
- .refresh
- AddTo
- PlaceSearchLatinTest
- AppLanguageTest
- MizanHeader
- .occasionsOn
- Reason
- StringResourcesTest
- ArabicDigits
- Reason
- .nearest
- ReaderCounterScreen

## God Nodes (most connected - your core abstractions)
1. `PreferencesManager` - 133 edges
2. `Prayer` - 97 edges
3. `Ongoing log` - 79 edges
4. `ToolsViewModel` - 70 edges
5. `WorshipViewModel` - 48 edges
6. `Place` - 45 edges
7. `AdhanService` - 40 edges
8. `FavoriteKey` - 39 edges
9. `AppNavigation()` - 38 edges
10. `PrayerContext` - 35 edges

## Surprising Connections (you probably didn't know these)
- `Verification` --references--> `PrefsStorageInstrumentedTest`  [INFERRED]
  docs/releases/v1.8.2.md → app/src/androidTest/java/com/dailydeeds/reminder/data/PrefsStorageInstrumentedTest.kt
- `Prioritized summary` --references--> `MainActivity`  [INFERRED]
  docs/security/2026-11-27-apk-audit.md → app/src/main/java/com/dailydeeds/reminder/MainActivity.kt
- `7.1 Done` --references--> `DataReloads`  [INFERRED]
  docs/IMPROVEMENT_PLAN.md → app/src/main/java/com/dailydeeds/reminder/data/DataReloads.kt
- `Permissions (checked by `VoiceAndPolicyTest`)` --references--> `VoiceAndPolicyTest`  [INFERRED]
  docs/SECURITY.md → app/src/test/java/com/dailydeeds/reminder/adhan/VoiceAndPolicyTest.kt
- `Verification` --references--> `PrefsStorageInstrumentedTest`  [INFERRED]
  docs/releases/v1.8.5.md → app/src/androidTest/java/com/dailydeeds/reminder/data/PrefsStorageInstrumentedTest.kt

## Import Cycles
- None detected.

## Communities (158 total, 64 thin omitted)

### Community 0 - "MizanDataTest"
Cohesion: 0.06
Nodes (14): MizanData, MizanStore, MizanFormat, MizanIndexBuilder, MizanEntry, MizanHeader, MizanHit, MizanKind (+6 more)

### Community 2 - "Daily Deeds Reminder v1.1.0 release notes"
Cohesion: 0.08
Nodes (17): Historical completion report: original 11 deeds, successful unit tests and debug assembly, Change-of-state supplication at night: no fixed repetition count, v1.1.0: release/v1.1.0 branch, debug application ID, version code 2, Supplication entrusting one's future to Allah: anytime, three repetitions, Quran 16:6 before sleep: three repetitions, Daily Deeds Reminder v1.1.0 release notes, Short ziyara of Sahib al-Zaman: anytime, hand over heart, Thursday morning readings when leaving home to seek a need (+9 more)

### Community 3 - "Daily Deeds Reminder 1.1.1"
Cohesion: 0.50
Nodes (3): Daily Deeds Reminder 1.1.1, Distribution, Validation

### Community 5 - "PrayerTimes.kt"
Cohesion: 0.05
Nodes (22): PrayerParams, PrayerTimes, Raw, Qibla, Astro, Ecliptic, Equatorial, Eclipse (+14 more)

### Community 7 - "Prayer"
Cohesion: 0.09
Nodes (9): AlarmWords, ArabicAlarmWords, EnglishAlarmWords, PersianAlarmWords, Prayer, DHUHR, FAJR, ISHA (+1 more)

### Community 8 - "FavoriteKey"
Cohesion: 0.08
Nodes (19): Ayah, FavoriteKey, FavoritesList, Mafatih, Sahifa, Weekday, FavoriteCard(), FavoriteFilter (+11 more)

### Community 9 - "QuranReaderScreen.kt"
Cohesion: 0.15
Nodes (17): entryTitle(), MizanAyahScreen(), MizanCard(), MizanHomeContent(), MizanHomeScreen(), MizanReaderScreen(), MizanSurahScreen(), ParagraphView() (+9 more)

### Community 10 - "Daily Deeds Reminder 1.2.2"
Cohesion: 0.33
Nodes (5): Daily Deeds Reminder 1.2.2, Known limits, New, Source and licence, Verification

### Community 11 - "steps"
Cohesion: 0.07
Nodes (26): KEYSTORE_B64, RELEASE_KEY_ALIAS, RELEASE_KEY_PASSWORD, RELEASE_KEYSTORE_PASSWORD, jobs, release, name, on (+18 more)

### Community 12 - "MafatihRepository"
Cohesion: 0.05
Nodes (33): MafatihDataProvider, MafatihRepository, MafatihCategoryType, ADIYAH, AMAL, INDEX, JUMUAH, MUNAJAT (+25 more)

### Community 13 - "DeviceLocation.kt"
Cohesion: 0.15
Nodes (9): Found, freshLocation(), hasLocationPermission(), lastKnownLocation(), locateDevice(), LocationOutcome, NoPermission, ServicesOff (+1 more)

### Community 15 - "Agent Directives & Operational Rules"
Cohesion: 0.40
Nodes (4): Agent Directives & Operational Rules, Core Mandatory Workflow, Knowledge graph (graphify): look up first, read second, Quality & Verification Standards

### Community 18 - "ShiaCalendar"
Cohesion: 0.15
Nodes (14): HijriDay, Occasion, OccasionKind, BIRTH, EID, EVENT, MARTYRDOM, NIGHT (+6 more)

### Community 19 - "build_mizan.py"
Cohesion: 0.06
Nodes (34): android_resources(), circle_path(), crescent_path(), draw_mark(), f(), octagram(), play_assets(), star_path() (+26 more)

### Community 20 - "Repository Soul & Core Identity"
Cohesion: 0.40
Nodes (4): Non-Negotiable Directives, Purpose & Ethos, Repository Soul & Core Identity, Triad of Accountability

### Community 23 - "with"
Cohesion: 0.10
Nodes (20): runs-on, steps, jobs, build, name, on, pull_request, push (+12 more)

### Community 24 - ".reminder"
Cohesion: 0.18
Nodes (4): AlarmText, PrayerAlarmText, AlarmWordsTest, PrayerAlarmTextTest

### Community 25 - "NoteWords"
Cohesion: 0.11
Nodes (10): EclipseType, ANNULAR, HYBRID, PARTIAL, PENUMBRAL, TOTAL, ArabicNoteWords, EnglishNoteWords (+2 more)

### Community 28 - "Wird 1.8.1.4: the adhan can always be stopped, and the place can be changed from the adhan settings (pre-release)"
Cohesion: 0.18
Nodes (10): Blessed nights on the right evening, Changing the place («another area»), Compatibility notes, New section: «أعمال الأشهر القمرية», Not verified (needs a person with a phone), Occasions added (dates from Mafatih al-Jinan), Other adhan fixes, Stopping the adhan (+2 more)

### Community 29 - "PrayerContext"
Cohesion: 0.17
Nodes (5): PrayerContext, Timetable, ImsakPlannerTest, TimetableTest, WidgetModelTest

### Community 30 - "PrayerTimesScreen"
Cohesion: 0.18
Nodes (11): rememberNow(), countdownText(), PrayerTimesScreen(), PrayerStrip(), ResumeTiles(), TodayHero(), TodayWeekdayTiles(), DailyProgressCard() (+3 more)

### Community 31 - "CoordinateInput"
Cohesion: 0.21
Nodes (11): CitySearchDialog(), CoordinateField(), CoordinatesDialog(), Axis, LATITUDE, LONGITUDE, CoordinateInput, Empty (+3 more)

### Community 33 - "IslamicDecor.kt"
Cohesion: 0.14
Nodes (6): cardBorder(), EmeraldBanner(), IslamicPattern(), khatam(), OrnamentDivider(), OrnateTitle()

### Community 37 - "BackupCodec"
Cohesion: 0.27
Nodes (4): BackupCodec, Error, Import, Ok

### Community 38 - "updates"
Cohesion: 0.29
Nodes (6): interval, updates, directory, package-ecosystem, schedule, version

### Community 39 - "QuranPages"
Cohesion: 0.21
Nodes (4): Page, QuranPages, Segment, QuranPagesTest

### Community 40 - "QiblaScreen.kt"
Cohesion: 0.29
Nodes (3): QiblaScreen(), rememberTrueHeading(), SensorEventListener

### Community 41 - "Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)"
Cohesion: 0.29
Nodes (6): Compatibility, Deleting favourites from the list, Not verified (needs a person with a phone), The Quran as mushaf pages, Verification, Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)

### Community 42 - "DayContentKind"
Cohesion: 0.17
Nodes (11): Entry, SearchRepository, SearchResultItem, SearchResultType, ALL, DEEDS, MAFATIH, QURAN (+3 more)

### Community 43 - "Place"
Cohesion: 0.12
Nodes (16): AdhanMode, ADHAN, NOTIFICATION, OFF, SILENT, AdhanPlanner, AlarmKind, IMSAK (+8 more)

### Community 44 - "VoiceViewModel"
Cohesion: 0.18
Nodes (6): Failed, Idle, Loaded, Loading, RemoteVoicesState, VoiceViewModel

### Community 47 - "Daily Deeds Reminder 1.2.1"
Cohesion: 0.33
Nodes (5): Daily Deeds Reminder 1.2.1, Fixed, Improved, Known limits, Verification

### Community 48 - "KhumsTest"
Cohesion: 0.42
Nodes (3): Khums, KhumsInput, KhumsTest

### Community 52 - "WeekdayContentScreen.kt"
Cohesion: 0.09
Nodes (5): KeepScreenOn(), MafatihReaderScreen(), readerLineShape(), QuranReaderScreen(), RtlContent()

### Community 54 - "Daily Deeds Reminder 1.4.0"
Cohesion: 0.33
Nodes (5): Content, Daily Deeds Reminder 1.4.0, Look and feel, Notes and limits, Verification

### Community 55 - "AdhanService"
Cohesion: 0.08
Nodes (5): AdhanService, Callback, VolumeProvider, 1.1 The adhan does not stop when you pull down the notification panel, Adhan and alarm reliability

### Community 56 - "QuranRepository"
Cohesion: 0.16
Nodes (7): QuranDataProvider, QuranRepository, Ayah, RevelationType, MADANI, MAKKI, Surah

### Community 57 - "Google Play listing: draft answers (not submitted)"
Cohesion: 0.18
Nodes (10): Content rating and audience, Content rights (read before submitting), Data safety form, Full description (English), Google Play listing: draft answers (not submitted), Graphics (in `branding/play/`), Permission declarations and justifications, Release checklist (+2 more)

### Community 59 - "Labels.kt"
Cohesion: 0.19
Nodes (16): appLocale(), coordinateErrorText(), daysAwayText(), gregorianMonthName(), localNumber(), qadaTitle(), surahDisplayName(), surahTitle() (+8 more)

### Community 60 - "PlaceSearch"
Cohesion: 0.24
Nodes (3): City, PlaceSearch, PlaceSearchTest

### Community 61 - "Wird 1.8.0 (formerly Daily Deeds Reminder)"
Cohesion: 0.22
Nodes (8): Application id changed: move your data, Google Play preparation (nothing published), Known limits, Name and logo, Release signing and verification, Verification, Why Google warned on every install, Wird 1.8.0 (formerly Daily Deeds Reminder)

### Community 62 - "Test"
Cohesion: 0.17
Nodes (9): QadaEntry, QadaKind, ASR, DHUHR, FAJR, FAST, ISHA, MAGHRIB (+1 more)

### Community 63 - "F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)"
Cohesion: 0.23
Nodes (7): BootWork, ALL, NONE, PRAYER_ONLY, DirectBoot, DirectBootTest, F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)

### Community 65 - ".handle"
Cohesion: 0.15
Nodes (8): AdhanActionReceiver, PrayerAlarmReceiver, BroadcastReceiver, Confirmed good (reviewed, no issue), Executive summary, Prioritized summary, Target artifact, Wird — APK Static Security Audit

### Community 66 - "Wird 1.8.3: the mushaf with TalkBack, a faster start, safer tasbih and khums (pre-release)"
Cohesion: 0.15
Nodes (12): A faster cold start, Backup import, Compatibility, Khums, Mafatih and Sahifa reader, Not verified (needs a person with a phone), Qibla, Small fixes (+4 more)

### Community 72 - "Daily Deeds Reminder 1.3.0"
Cohesion: 0.33
Nodes (5): Accuracy, Daily Deeds Reminder 1.3.0, Known limits, New, Verification

### Community 73 - "Wird 1.8.1: the complete Tafsir al-Mizan"
Cohesion: 0.29
Nodes (6): Known limits, Licence correction, Tafsir al-Mizan, complete, Verification, What is still not full, Wird 1.8.1: the complete Tafsir al-Mizan

### Community 74 - "Daily Deeds Reminder 1.5.0"
Cohesion: 0.33
Nodes (5): Daily Deeds Reminder 1.5.0, New structure, Search, settings and fixes, Verification, What changed in the Mafatih tab

### Community 75 - "FavoritesScreen"
Cohesion: 0.13
Nodes (14): 2. Other findings, 3. Feature improvements found in the code, 4. Proposed release order, 5. Checked and found clean, 6. Open questions for you, 7.1 Done, 7.2 Still open from sections 2 and 3, 7.3 New findings (round 2) (+6 more)

### Community 77 - "VoiceAndPolicyTest"
Cohesion: 0.06
Nodes (17): BundledVoice, BundledVoices, ParseResult, RemoteVoice, VoiceManifest, VoiceUrlPolicy, BundledVoicesTest, OwnVoiceIdTest (+9 more)

### Community 78 - "QuranResume"
Cohesion: 0.19
Nodes (7): Kind, AYAH, PAGE, SURAH, QuranResume, Target, QuranResumeTest

### Community 80 - "Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)"
Cohesion: 0.17
Nodes (11): Adhan, Backup import, Blessed nights, Compatibility, Make-up prayers (qada), Not verified (needs a person with a phone), The Quran, Today (+3 more)

### Community 81 - "Deed"
Cohesion: 0.26
Nodes (6): DeedsRepository, Deed, TasbeehStage, CounterOrb(), CounterStageRow(), ReaderCounterContent()

### Community 82 - "Test"
Cohesion: 0.18
Nodes (3): PendingSnoozes, AlarmGuardTest, PendingSnoozesTest

### Community 83 - "KhumsScreen"
Cohesion: 0.16
Nodes (17): appLanguage(), AyatScreen(), EclipseCard(), AmountField(), KhumsScreen(), money(), NumberDialog(), QadaScreen() (+9 more)

### Community 84 - "v1.9.0: UI languages (Arabic, English, Persian)"
Cohesion: 0.25
Nodes (3): WeekdayRepository, DayContent, WeekdayRepositoryTest

### Community 85 - "Daily Deeds Reminder 1.6.0"
Cohesion: 0.25
Nodes (7): Adhan, Daily Deeds Reminder 1.6.0, Known limits, Prayer times, Security, Verification, Voices

### Community 86 - "VoiceStore"
Cohesion: 0.17
Nodes (3): fetchManifest(), Installed, VoiceStore

### Community 92 - "TodayHero"
Cohesion: 0.21
Nodes (5): ColorSchemeContrastTest, Daily Deeds Reminder 1.2.0, Distribution, Key Features, Validation

### Community 95 - "Daily Deeds Reminder 1.7.0"
Cohesion: 0.17
Nodes (11): Backup, Daily Deeds Reminder 1.7.0, Khums calculator (حاسبة الخمس), Known limits, Make-up prayers and fasts (القضاء), Ramadan and Imsak timetable (رمضان والإمساك), Salat al-Ayat (صلاة الآيات), Tasbih (المسبحة) (+3 more)

### Community 96 - "Privacy policy / سياسة الخصوصية: Wird / ورد"
Cohesion: 0.50
Nodes (3): English, Privacy policy / سياسة الخصوصية: Wird / ورد, العربية

### Community 97 - "MushafPage"
Cohesion: 0.26
Nodes (8): AyahActionsDialog(), AyahRun(), ayahShareText(), ayahText(), GoToPageDialog(), MushafPage(), QuranMushafScreen(), SurahTitle()

### Community 98 - "PrayerAlarmConfig"
Cohesion: 0.06
Nodes (14): AdhanFade, AdhanGlobalSettings, CalcMethod, CUSTOM, LEVA, TEHRAN, PrayerAlarmConfig, PrayerSettings (+6 more)

### Community 99 - "TodayScreen.kt"
Cohesion: 0.09
Nodes (5): DeedType, COUNTER, MULTI_STAGE_COUNTER, READING, canScheduleExactAlarms()

### Community 100 - "Theme.kt"
Cohesion: 0.06
Nodes (7): rememberStrongBuzz(), ScreenOnHolds, vibratorOf(), findActivity(), DailyReminderTheme(), TimetablePdf, Review findings carried forward (review of stages 0-2)

### Community 102 - "ToolsViewModel.kt"
Cohesion: 0.19
Nodes (5): OccasionAlarmReceiver, DailyNote, DailyNotes, DailyNotesConfig, DailyNotesTest

### Community 105 - "SettingsScreen"
Cohesion: 0.26
Nodes (8): PermissionHealthCard(), LanguagePicker(), NoteText(), ReminderSettingCard(), SectionTitle(), SettingsCard(), SettingsScreen(), WorshipHubScreen()

### Community 106 - "Licence of the bundled text datasets"
Cohesion: 0.40
Nodes (4): Copyright of the original works, Licence of the bundled text datasets, Other texts, Texts from the OpenITI corpus (CC BY-NC-SA 4.0)

### Community 109 - "MushafFit.kt"
Cohesion: 0.15
Nodes (5): fitMushafFontSize(), MushafFitCache, MushafFitKey, MushafLayout, Ongoing log

### Community 113 - "Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)"
Cohesion: 0.29
Nodes (6): Install, Not verified (needs a person with a phone), Rights of the adhan recordings, Switching between adhans, Verification, Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)

### Community 114 - "ToolScaffold"
Cohesion: 0.20
Nodes (6): CalendarScreen(), ToolScaffold(), Box2(), Title(), VoicePacksScreen(), Design (stage 0, done)

### Community 115 - "Wird 1.8.1.1: reliability fixes (pre-release)"
Cohesion: 0.22
Nodes (8): App, Install, Known and unchanged, Not verified on a device (no physical phone available), Prayer alarms, Security and hardening, Verification, Wird 1.8.1.1: reliability fixes (pre-release)

### Community 119 - "Distribution: signing, verification, Google Play and Play Protect"
Cohesion: 0.20
Nodes (9): Distribution: signing, verification, Google Play and Play Protect, Google Play preparation (not published yet), Google's developer verification, Identity, If Play Protect still flags a build, Moving from the old debug build, Releasing, The signing key (+1 more)

### Community 120 - ".date"
Cohesion: 0.16
Nodes (5): AppLanguage, ARABIC, ENGLISH, PERSIAN, CalendarNamesTest

### Community 121 - "MizanData"
Cohesion: 0.14
Nodes (9): ReminderSettings, ReminderType, BEDTIME, EVENING, MORNING, NIGHT, THURSDAY, ReminderWording (+1 more)

### Community 124 - "merge_stack.sh"
Cohesion: 0.22
Nodes (10): PlacePickerCard(), Heading(), PrayerSettingsScreen(), SettingsBox(), Stepper(), SwitchRow(), voiceLabel(), VoiceMenu() (+2 more)

### Community 126 - "PlaceSearch"
Cohesion: 0.24
Nodes (5): QuranDataIntegrityTest, Progress, Remaining, v1.2.1 corrective release (2026-10-07), Verification limits

### Community 127 - "Wird 1.8.1.2: two bundled adhan recordings (pre-release)"
Cohesion: 0.25
Nodes (7): Also in this release (from 1.8.1.1), Install, Not verified (needs a person with a phone), The adhan, Verification, Where the recordings come from (read this), Wird 1.8.1.2: two bundled adhan recordings (pre-release)

### Community 129 - "Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)"
Cohesion: 0.33
Nodes (5): Compatibility, Fixes, Not verified (needs a person with a phone), Verification, Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)

### Community 130 - "Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)"
Cohesion: 0.25
Nodes (7): Alarms, Compatibility, Not verified (needs a person with a phone), Platform, Prayer times, Verification, Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)

### Community 131 - "SearchViewModel"
Cohesion: 0.18
Nodes (3): LazyViewModels, SahifaViewModel, SearchViewModel

### Community 132 - "ZahraPanel"
Cohesion: 0.29
Nodes (6): ClearCountDialog(), CounterButton(), TasbihScreen(), ZahraPanel(), Stage, ZahraStages

### Community 133 - "WeekdayRoute"
Cohesion: 0.17
Nodes (6): DayContentKind, DUA, ZIYARAT, ReminderTimeCalculator, WeekdayRoute, WeekdayRouteTest

### Community 139 - "AppNavigation"
Cohesion: 0.22
Nodes (5): AdhanPlayingBanner(), AppNavigation(), AppTopBar(), DaySelectorRow(), WeekdayContentScreen()

### Community 140 - "Findings"
Cohesion: 0.67
Nodes (3): F-3 — `MainActivity` is exported and accepts intent extras from any app — **INFO** (by design; no data exposure), F-4 — `androidx.profileinstaller.ProfileInstallReceiver` exported — **INFO** (library component, permission-protected), Findings

### Community 142 - "RtlContent"
Cohesion: 0.18
Nodes (10): DeedCategory, AFTER_PRAYER, ALL, ANYTIME, BEDTIME, MORNING_EVENING, NIGHT, QURAN (+2 more)

### Community 143 - "MizanFormat"
Cohesion: 0.33
Nodes (5): Compatibility, Not verified (needs a person with a phone), Verification, What changed, Wird 1.8.5: privacy and supply-chain hardening (pre-release)

### Community 147 - "AddTo"
Cohesion: 0.67
Nodes (3): AddTo, Bulk, QadaDialog

### Community 150 - "MizanHeader"
Cohesion: 0.22
Nodes (7): Backup import, Components, Dependencies, Network, Permissions (checked by `VoiceAndPolicyTest`), Security notes, Signing

### Community 152 - "Reason"
Cohesion: 0.25
Nodes (8): Reason, EMPTY, NO_VALID_DATA, NOT_A_BACKUP, OTHER_APP, TOO_LARGE, TOO_MANY_ENTRIES, UNSUPPORTED_VERSION

### Community 153 - "StringResourcesTest"
Cohesion: 0.21
Nodes (5): StringResourcesTest, Not in v1.9.0, Rules, Stages (one commit each, a full build after each stage or two), v1.9.0: UI languages (Arabic, English, Persian)

### Community 155 - "Reason"
Cohesion: 0.67
Nodes (3): Reason, NOT_A_NUMBER, OUT_OF_RANGE

### Community 156 - ".nearest"
Cohesion: 0.20
Nodes (7): NoteWordsTest, Compatibility, Known limits, Not verified (needs a person with a phone), Verification, What changed, Wird 1.9.0: the app in Arabic, English and Persian (pre-release)

### Community 160 - "ReaderCounterScreen"
Cohesion: 0.20
Nodes (4): ReaderCounterScreen(), ReaderReadingContent(), ReaderTextCard(), ReaderTopBar()

## Knowledge Gaps
- **110 isolated node(s):** `OFF`, `SILENT`, `NOTIFICATION`, `ADHAN`, `LEVA` (+105 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 687 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **64 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ongoing log` connect `MushafFit.kt` to `SearchViewModel`, `PreferencesManager`, `WeekdayRoute`, `DataReloads`, `Prayer`, `FavoriteKey`, `LocaleSupport`, `QuranReaderScreen.kt`, `MafatihRepository`, `BootReceiver.kt`, `PrayerSettingsScreen.kt`, `BlessedEvesTest`, `.reminder`, `NoteWords`, `ArabicDigits`, `PrefsStorageInstrumentedTest`, `CoordinateInput`, `PrefsStorage`, `TasbihState`, `BackupCodec`, `QuranPages`, `DayContentKind`, `Place`, `WorshipViewModel.kt`, `ToolsViewModel`, `Test`, `WeekdayContentScreen.kt`, `AdhanService`, `QuranRepository`, `Labels.kt`, `Test`, `F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)`, `KhumsDraft`, `ToolsViewModel`, `VoiceAndPolicyTest`, `QuranResume`, `DataReloadsTest`, `VoiceStore`, `.isBootKey`, `MushafPage`, `PrayerAlarmConfig`, `MainActivity`, `MafatihViewModel`, `QadaFullDayTest`, `.date`, `MushafFitCacheTest`, `merge_stack.sh`, `PlaceSearch`?**
  _High betweenness centrality (0.177) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `PreferencesManager` (e.g. with `.aFreshInstallRoutesKeysToTheRightStore()` and `.backupRoundTripsAcrossBothStores()`) actually correct?**
  _`PreferencesManager` has 6 INFERRED edges - model-reasoned connections that need verification._
- **What connects `OFF`, `SILENT`, `NOTIFICATION` to the rest of the system?**
  _110 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `MizanDataTest` be split into smaller, more focused modules?**
  _Cohesion score 0.055130784708249496 - nodes in this community are weakly interconnected._
- **Why does `PreferencesManager` connect `PreferencesManager` to `MainActivity.kt`, `ZahraPanel`, `DeedsRepositoryTest`, `LocaleSupport`, `FavoriteKey`, `.setUp`, `PrayerSettingsScreen.kt`, `MizanHeader`, `PrefsStorageInstrumentedTest`, `WorshipViewModel.kt`, `PrefsStorage`, `TasbihState`, `Place`, `WorshipViewModel.kt`, `ToolsViewModel`, `ReaderFonts`, `AdhanService`, `Test`, `.handle`, `WorshipViewModel`, `KhumsDraft`, `ToolsViewModel`, `ToolsViewModel`, `DataReloadsTest`, `Test`, `Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)`, `PrayerAlarmConfig`, `ToolsViewModel.kt`, `MainActivity`, `MafatihViewModel`, `MushafFit.kt`, `MizanData`, `KhumsYear`?**
  _High betweenness centrality (0.102) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Prayer` (e.g. with `Progress` and `Stages (one commit each, a full build after each stage or two)`) actually correct?**
  _`Prayer` has 2 INFERRED edges - model-reasoned connections that need verification._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06439393939393939 - nodes in this community are weakly interconnected._