# Graph Report - Daily Reminder  (2026-12-02)

## Corpus Check
- 254 files · ~3,084,385 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 33 file(s) not represented in the graph (top: .xml 19, .ttf 5, (none) 3)

## Summary
- 2749 nodes · 7566 edges · 150 communities (95 shown, 55 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 370 edges (avg confidence: 0.91)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `17eeaaaf`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MizanDataTest
- MainActivity.kt
- Daily Deeds Reminder v1.1.0 release notes
- Daily Deeds Reminder 1.1.1
- PreferencesManager
- PrayerTimes.kt
- MainViewModel
- Prayer
- FavoriteKey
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
- assertequals
- steps
- LunarMonthsScreen
- NoteWords
- PrefsStorageInstrumentedTest
- Wird 1.8.1.4: the adhan can always be stopped, and the place can be changed from the adhan settings (pre-release)
- PrayerAlarmConfig
- Ongoing log
- CoordinateInput
- MafatihRepositoryTest
- IslamicDecor.kt
- Astro
- PrefsStorage
- TasbihState
- BackupCodec
- updates
- QuranPages
- SensorEventListener
- Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)
- DayContentKind
- ReligiousAlarms.kt
- VoiceViewModel
- WorshipViewModel.kt
- Place
- Daily Deeds Reminder 1.2.1
- Khums.kt
- Test
- WeekdayContentScreen.kt
- ReaderFonts
- Daily Deeds Reminder 1.4.0
- AdhanService
- QuranRepository
- Google Play listing: draft answers (not submitted)
- Labels.kt
- .handle
- Wird 1.8.0 (formerly Daily Deeds Reminder)
- Test
- F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)
- THIRD_PARTY_NOTICES.md
- PrayerAlarmReceiver.kt
- Wird 1.8.3: the mushaf with TalkBack, a faster start, safer tasbih and khums (pre-release)
- WorshipViewModel
- KhumsDraft
- PrayerTimesScreen
- WidgetUpdater.kt
- ToolsViewModel
- Daily Deeds Reminder 1.3.0
- Wird 1.8.1: the complete Tafsir al-Mizan
- Daily Deeds Reminder 1.5.0
- FavoritesScreen
- TodayScreen.kt
- VoiceAndPolicyTest
- QuranResume
- DataReloadsTest
- MizanData
- MizanKind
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
- ReligiousAlarms.kt
- FavoritesScreen.kt
- Theme.kt
- .open
- .build
- MainActivity
- Distribution: signing, verification, Google Play and Play Protect
- ReminderType
- Licence of the bundled text datasets
- MafatihViewModel
- AdhanFadeTest
- MushafFit.kt
- MushafAyahTextTest.kt
- DeedCard.kt
- QadaFullDayTest
- Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)
- AppNavigation
- Wird 1.8.1.1: reliability fixes (pre-release)
- AdhanModelsTest
- .parse
- PlacePickerCard
- MizanFormat
- .date
- .onCreate
- VoicePackDownloader.kt
- MushafFitCacheTest
- merge_stack.sh
- InputStream
- QuranDataIntegrityTest
- Wird 1.8.1.2: two bundled adhan recordings (pre-release)
- NoEmptySourceFilesTest.kt
- Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)
- Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)
- SahifaViewModel.kt
- BundledVoicesTest
- LocaleSupport
- merge_stack.sh
- .next
- ReaderLinesTest
- WeekdayContentScreen
- Verification
- Bundled adhan recordings
- OwnVoiceIdTest
- AppLanguageTest
- Security notes
- NightOccasionsTest
- StringResourcesTest
- ArabicDigitsTest
- 7. Status after v1.8.1.5, and review round 2
- Verification
- AdhanMode
- Adhan voice packs

## God Nodes (most connected - your core abstractions)
1. `PreferencesManager` - 133 edges
2. `Prayer` - 97 edges
3. `Ongoing log` - 79 edges
4. `ToolsViewModel` - 70 edges
5. `WorshipViewModel` - 48 edges
6. `Place` - 45 edges
7. `FavoriteKey` - 41 edges
8. `AdhanService` - 40 edges
9. `AppNavigation()` - 38 edges
10. `PrayerContext` - 35 edges

## Surprising Connections (you probably didn't know these)
- `Verification` --references--> `PrefsStorageInstrumentedTest`  [INFERRED]
  docs/releases/v1.8.2.md → app/src/androidTest/java/com/dailydeeds/reminder/data/PrefsStorageInstrumentedTest.kt
- `Prioritized summary` --references--> `MainActivity`  [INFERRED]
  docs/security/2026-11-27-apk-audit.md → app/src/main/java/com/dailydeeds/reminder/MainActivity.kt
- `7.1 Done` --references--> `DataReloads`  [INFERRED]
  docs/IMPROVEMENT_PLAN.md → app/src/main/java/com/dailydeeds/reminder/data/DataReloads.kt
- `Result files` --references--> `BundledVoicesTest`  [INFERRED]
  docs/licenses/ADHAN_AUDIO.md → app/src/test/java/com/dailydeeds/reminder/adhan/BundledVoicesTest.kt
- `Permissions (checked by `VoiceAndPolicyTest`)` --references--> `VoiceAndPolicyTest`  [INFERRED]
  docs/SECURITY.md → app/src/test/java/com/dailydeeds/reminder/adhan/VoiceAndPolicyTest.kt

## Import Cycles
- None detected.

## Communities (150 total, 55 thin omitted)

### Community 1 - "MainActivity.kt"
Cohesion: 0.05
Nodes (5): AdhanPlayingBanner(), AppTab, AppTopBar(), ReaderCounterScreen(), Design (stage 0, done)

### Community 2 - "Daily Deeds Reminder v1.1.0 release notes"
Cohesion: 0.08
Nodes (17): Historical completion report: original 11 deeds, successful unit tests and debug assembly, Change-of-state supplication at night: no fixed repetition count, v1.1.0: release/v1.1.0 branch, debug application ID, version code 2, Supplication entrusting one's future to Allah: anytime, three repetitions, Quran 16:6 before sleep: three repetitions, Daily Deeds Reminder v1.1.0 release notes, Short ziyara of Sahib al-Zaman: anytime, hand over heart, Thursday morning readings when leaving home to seek a need (+9 more)

### Community 3 - "Daily Deeds Reminder 1.1.1"
Cohesion: 0.50
Nodes (3): Daily Deeds Reminder 1.1.1, Distribution, Validation

### Community 5 - "PrayerTimes.kt"
Cohesion: 0.09
Nodes (8): PrayerParams, PrayerTimes, Raw, Qibla, PrayerMethodsTest, Ref, PrayerTimesTest, Ref

### Community 6 - "MainViewModel"
Cohesion: 0.05
Nodes (25): DeedsRepository, Deed, DeedCategory, AFTER_PRAYER, ALL, ANYTIME, BEDTIME, MORNING_EVENING (+17 more)

### Community 7 - "Prayer"
Cohesion: 0.09
Nodes (10): AlarmWords, ArabicAlarmWords, EnglishAlarmWords, PersianAlarmWords, Prayer, DHUHR, FAJR, ISHA (+2 more)

### Community 8 - "FavoriteKey"
Cohesion: 0.13
Nodes (7): Ayah, FavoriteKey, FavoritesList, Mafatih, Sahifa, Weekday, FavoritesTest

### Community 10 - "Daily Deeds Reminder 1.2.2"
Cohesion: 0.33
Nodes (5): Daily Deeds Reminder 1.2.2, Known limits, New, Source and licence, Verification

### Community 11 - "steps"
Cohesion: 0.07
Nodes (26): KEYSTORE_B64, RELEASE_KEY_ALIAS, RELEASE_KEY_PASSWORD, RELEASE_KEYSTORE_PASSWORD, jobs, release, name, on (+18 more)

### Community 12 - "MafatihRepository"
Cohesion: 0.12
Nodes (12): MafatihDataProvider, MafatihRepository, MafatihCategoryType, ADIYAH, AMAL, INDEX, JUMUAH, MUNAJAT (+4 more)

### Community 13 - "DeviceLocation.kt"
Cohesion: 0.06
Nodes (17): City, Nearest, PlaceSearch, Found, freshLocation(), hasLocationPermission(), lastKnownLocation(), locateDevice() (+9 more)

### Community 15 - "Agent Directives & Operational Rules"
Cohesion: 0.40
Nodes (4): Agent Directives & Operational Rules, Core Mandatory Workflow, Knowledge graph (graphify): look up first, read second, Quality & Verification Standards

### Community 16 - "PrayerSettingsScreen.kt"
Cohesion: 0.18
Nodes (3): CalendarNames, appLanguage(), CitySearchDialog()

### Community 18 - "ShiaCalendar"
Cohesion: 0.10
Nodes (15): HijriDay, Occasion, OccasionKind, BIRTH, EID, EVENT, MARTYRDOM, NIGHT (+7 more)

### Community 19 - "build_mizan.py"
Cohesion: 0.06
Nodes (34): android_resources(), circle_path(), crescent_path(), draw_mark(), f(), octagram(), play_assets(), star_path() (+26 more)

### Community 20 - "Repository Soul & Core Identity"
Cohesion: 0.40
Nodes (4): Non-Negotiable Directives, Purpose & Ethos, Repository Soul & Core Identity, Triad of Accountability

### Community 23 - "steps"
Cohesion: 0.10
Nodes (20): runs-on, steps, jobs, build, name, on, pull_request, push (+12 more)

### Community 24 - "LunarMonthsScreen"
Cohesion: 0.20
Nodes (8): DeedRow(), LunarMonthsData, LunarMonthsScreen(), MonthsList(), section(), LunarMonthDeeds, Section, LunarMonthDeedsTest

### Community 25 - "NoteWords"
Cohesion: 0.11
Nodes (10): EclipseType, ANNULAR, HYBRID, PARTIAL, PENUMBRAL, TOTAL, ArabicNoteWords, EnglishNoteWords (+2 more)

### Community 28 - "Wird 1.8.1.4: the adhan can always be stopped, and the place can be changed from the adhan settings (pre-release)"
Cohesion: 0.18
Nodes (10): Blessed nights on the right evening, Changing the place («another area»), Compatibility notes, New section: «أعمال الأشهر القمرية», Not verified (needs a person with a phone), Occasions added (dates from Mafatih al-Jinan), Other adhan fixes, Stopping the adhan (+2 more)

### Community 29 - "PrayerAlarmConfig"
Cohesion: 0.20
Nodes (3): PrayerAlarmConfig, AdhanVoiceChoice, AdhanVoiceChoiceTest

### Community 30 - "Ongoing log"
Cohesion: 0.11
Nodes (12): LazyViewModels, KeepScreenOn(), GlobalSearchScreen(), SearchResultCard(), MafatihReaderScreen(), QuranReaderScreen(), QuranModeBar(), QuranScreen() (+4 more)

### Community 31 - "CoordinateInput"
Cohesion: 0.13
Nodes (15): coordinateErrorText(), CoordinateField(), CoordinatesDialog(), Axis, LATITUDE, LONGITUDE, CoordinateInput, Empty (+7 more)

### Community 32 - "MafatihRepositoryTest"
Cohesion: 0.06
Nodes (9): MafatihRepositoryTest, QuranRepositoryTest, SearchRepositoryTest, ReminderTimeCalculatorTest, ColorSchemeContrastTest, Daily Deeds Reminder 1.2.0, Distribution, Key Features (+1 more)

### Community 33 - "IslamicDecor.kt"
Cohesion: 0.16
Nodes (6): EmeraldBanner(), IslamicPattern(), khatam(), OrnamentDivider(), OrnateTitle(), SurahTitle()

### Community 34 - "Astro"
Cohesion: 0.12
Nodes (14): Astro, Ecliptic, Equatorial, Eclipse, EclipseKind, LUNAR, SOLAR, Eclipses (+6 more)

### Community 36 - "TasbihState"
Cohesion: 0.10
Nodes (5): Stage, TasbihState, ZahraStages, TasbihSafetyTest, TasbihTest

### Community 37 - "BackupCodec"
Cohesion: 0.13
Nodes (12): BackupCodec, Error, Import, Ok, Reason, EMPTY, NO_VALID_DATA, NOT_A_BACKUP (+4 more)

### Community 38 - "updates"
Cohesion: 0.29
Nodes (6): interval, updates, directory, package-ecosystem, schedule, version

### Community 39 - "QuranPages"
Cohesion: 0.23
Nodes (4): Page, QuranPages, Segment, QuranPagesTest

### Community 41 - "Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)"
Cohesion: 0.29
Nodes (6): Compatibility, Deleting favourites from the list, Not verified (needs a person with a phone), The Quran as mushaf pages, Verification, Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)

### Community 42 - "DayContentKind"
Cohesion: 0.05
Nodes (21): Entry, SearchRepository, WeekdayRepository, DayContent, DayContentKind, DUA, ZIYARAT, SearchResultItem (+13 more)

### Community 43 - "ReligiousAlarms.kt"
Cohesion: 0.14
Nodes (11): AdhanPlanner, AlarmKind, IMSAK, MAIN, PRE, PlannedAlarm, scheduleAll(), PrayerContext (+3 more)

### Community 44 - "VoiceViewModel"
Cohesion: 0.18
Nodes (6): Failed, Idle, Loaded, Loading, RemoteVoicesState, VoiceViewModel

### Community 46 - "Place"
Cohesion: 0.17
Nodes (4): Place, PlacePresets, ReminderTimeCalculator, WidgetModel

### Community 47 - "Daily Deeds Reminder 1.2.1"
Cohesion: 0.33
Nodes (5): Daily Deeds Reminder 1.2.1, Fixed, Improved, Known limits, Verification

### Community 48 - "Khums.kt"
Cohesion: 0.28
Nodes (4): Khums, KhumsInput, KhumsResult, KhumsTest

### Community 53 - "ReaderFonts"
Cohesion: 0.16
Nodes (3): Range, ReaderFonts, ReaderFontsTest

### Community 54 - "Daily Deeds Reminder 1.4.0"
Cohesion: 0.33
Nodes (5): Content, Daily Deeds Reminder 1.4.0, Look and feel, Notes and limits, Verification

### Community 55 - "AdhanService"
Cohesion: 0.08
Nodes (4): AdhanService, Callback, VolumeProvider, 1.1 The adhan does not stop when you pull down the notification panel

### Community 56 - "QuranRepository"
Cohesion: 0.16
Nodes (7): QuranDataProvider, QuranRepository, Ayah, RevelationType, MADANI, MAKKI, Surah

### Community 57 - "Google Play listing: draft answers (not submitted)"
Cohesion: 0.18
Nodes (10): Content rating and audience, Content rights (read before submitting), Data safety form, Full description (English), Google Play listing: draft answers (not submitted), Graphics (in `branding/play/`), Permission declarations and justifications, Release checklist (+2 more)

### Community 59 - "Labels.kt"
Cohesion: 0.23
Nodes (8): appLocale(), countdownText(), daysAwayText(), gregorianMonthName(), qadaTitle(), surahDisplayName(), Countdown, TimeFormat

### Community 60 - ".handle"
Cohesion: 0.18
Nodes (4): AlarmText, PrayerAlarmText, AlarmWordsTest, PrayerAlarmTextTest

### Community 61 - "Wird 1.8.0 (formerly Daily Deeds Reminder)"
Cohesion: 0.22
Nodes (8): Application id changed: move your data, Google Play preparation (nothing published), Known limits, Name and logo, Release signing and verification, Verification, Why Google warned on every install, Wird 1.8.0 (formerly Daily Deeds Reminder)

### Community 62 - "Test"
Cohesion: 0.13
Nodes (10): QadaEntry, QadaKind, ASR, DHUHR, FAJR, FAST, ISHA, MAGHRIB (+2 more)

### Community 63 - "F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)"
Cohesion: 0.21
Nodes (6): BootWork, ALL, NONE, PRAYER_ONLY, DirectBoot, DirectBootTest

### Community 65 - "PrayerAlarmReceiver.kt"
Cohesion: 0.08
Nodes (17): AdhanActionReceiver, BlessedEveReceiver, BootReceiver, PrayerAlarmReceiver, BroadcastReceiver, 2. Other findings, Adhan and alarm reliability, Rest of the app (+9 more)

### Community 66 - "Wird 1.8.3: the mushaf with TalkBack, a faster start, safer tasbih and khums (pre-release)"
Cohesion: 0.15
Nodes (12): A faster cold start, Backup import, Compatibility, Khums, Mafatih and Sahifa reader, Not verified (needs a person with a phone), Qibla, Small fixes (+4 more)

### Community 69 - "PrayerTimesScreen"
Cohesion: 0.20
Nodes (10): buildRows(), Entry, Header, ItemRow(), ListRow, mafatihRows(), SearchField(), MafatihScreen() (+2 more)

### Community 70 - "WidgetUpdater.kt"
Cohesion: 0.15
Nodes (3): PrayerWidgetProvider, WidgetUpdater, Widget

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
Cohesion: 0.20
Nodes (12): FavoriteCard(), FavoriteFilter, ALL, AYAH, MAFATIH, SAHIFA, WEEKDAY, FavoriteRow (+4 more)

### Community 76 - "TodayScreen.kt"
Cohesion: 0.10
Nodes (5): CircularProgressBar(), cardBorder(), DailyProgressCard(), HubEntry, WorshipHubScreen()

### Community 78 - "QuranResume"
Cohesion: 0.18
Nodes (7): Kind, AYAH, PAGE, SURAH, QuranResume, Target, QuranResumeTest

### Community 81 - "MizanKind"
Cohesion: 0.18
Nodes (8): MizanEntry, MizanKind, FRONT, INDEX, SECTION, MizanParagraph, ParagraphView(), quoted()

### Community 82 - "Test"
Cohesion: 0.18
Nodes (4): AlarmGuard, PendingSnoozes, AlarmGuardTest, PendingSnoozesTest

### Community 83 - "KhumsScreen"
Cohesion: 0.12
Nodes (23): AyatScreen(), EclipseCard(), AmountField(), KhumsScreen(), money(), AddTo, Bulk, NumberDialog() (+15 more)

### Community 84 - "v1.9.0: UI languages (Arabic, English, Persian)"
Cohesion: 0.40
Nodes (4): Not in v1.9.0, Rules, Stages (one commit each, a full build after each stage or two), v1.9.0: UI languages (Arabic, English, Persian)

### Community 85 - "Daily Deeds Reminder 1.6.0"
Cohesion: 0.25
Nodes (7): Adhan, Daily Deeds Reminder 1.6.0, Known limits, Prayer times, Security, Verification, Voices

### Community 87 - "Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)"
Cohesion: 0.17
Nodes (11): Adhan, Backup import, Blessed nights, Compatibility, Make-up prayers (qada), Not verified (needs a person with a phone), The Quran, Today (+3 more)

### Community 89 - "MizanHeader"
Cohesion: 0.27
Nodes (4): MizanIndexBuilder, MizanHeader, entryTitle(), rangeLabel()

### Community 92 - "TodayHero"
Cohesion: 0.36
Nodes (6): rememberNow(), PrayerStrip(), ResumeTiles(), TodayHero(), TodayWeekdayTiles(), TodayScreen()

### Community 95 - "Daily Deeds Reminder 1.7.0"
Cohesion: 0.17
Nodes (11): Backup, Daily Deeds Reminder 1.7.0, Khums calculator (حاسبة الخمس), Known limits, Make-up prayers and fasts (القضاء), Ramadan and Imsak timetable (رمضان والإمساك), Salat al-Ayat (صلاة الآيات), Tasbih (المسبحة) (+3 more)

### Community 96 - "Privacy policy / سياسة الخصوصية: Wird / ورد"
Cohesion: 0.50
Nodes (3): English, Privacy policy / سياسة الخصوصية: Wird / ورد, العربية

### Community 97 - "MushafPage"
Cohesion: 0.23
Nodes (8): localNumber(), AyahActionsDialog(), AyahRun(), ayahShareText(), ayahText(), GoToPageDialog(), MushafPage(), QuranMushafScreen()

### Community 98 - "ReligiousAlarms.kt"
Cohesion: 0.21
Nodes (6): CalcMethod, CUSTOM, LEVA, TEHRAN, PrayerSettings, VoiceIds

### Community 100 - "Theme.kt"
Cohesion: 0.06
Nodes (7): rememberStrongBuzz(), ScreenOnHolds, vibratorOf(), findActivity(), DailyReminderTheme(), TimetablePdf, Review findings carried forward (review of stages 0-2)

### Community 102 - ".build"
Cohesion: 0.18
Nodes (5): DailyNote, DailyNotes, DailyNotesConfig, KhumsYear, DailyNotesTest

### Community 104 - "Distribution: signing, verification, Google Play and Play Protect"
Cohesion: 0.20
Nodes (9): Distribution: signing, verification, Google Play and Play Protect, Google Play preparation (not published yet), Google's developer verification, Identity, If Play Protect still flags a build, Moving from the old debug build, Releasing, The signing key (+1 more)

### Community 105 - "ReminderType"
Cohesion: 0.09
Nodes (16): ReminderSettings, ReminderType, BEDTIME, EVENING, MORNING, NIGHT, THURSDAY, AlarmScheduler (+8 more)

### Community 106 - "Licence of the bundled text datasets"
Cohesion: 0.40
Nodes (4): Copyright of the original works, Licence of the bundled text datasets, Other texts, Texts from the OpenITI corpus (CC BY-NC-SA 4.0)

### Community 109 - "MushafFit.kt"
Cohesion: 0.18
Nodes (4): fitMushafFontSize(), MushafFitCache, MushafFitKey, MushafLayout

### Community 113 - "Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)"
Cohesion: 0.29
Nodes (6): Install, Not verified (needs a person with a phone), Rights of the adhan recordings, Switching between adhans, Verification, Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)

### Community 114 - "AppNavigation"
Cohesion: 0.10
Nodes (22): AppNavigation(), CalendarScreen(), MizanAyahScreen(), MizanCard(), MizanHomeContent(), MizanHomeScreen(), MizanReaderScreen(), MizanSurahScreen() (+14 more)

### Community 115 - "Wird 1.8.1.1: reliability fixes (pre-release)"
Cohesion: 0.22
Nodes (8): App, Install, Known and unchanged, Not verified on a device (no physical phone available), Prayer alarms, Security and hardening, Verification, Wird 1.8.1.1: reliability fixes (pre-release)

### Community 117 - ".parse"
Cohesion: 0.19
Nodes (4): ParseResult, RemoteVoice, VoiceManifest, VoiceUrlPolicy

### Community 118 - "PlacePickerCard"
Cohesion: 0.33
Nodes (3): PlacePickerCard(), 1.2 You can't set the prayer times to another area, 1. Your two notes

### Community 120 - ".date"
Cohesion: 0.19
Nodes (5): AppLanguage, ARABIC, ENGLISH, PERSIAN, CalendarNamesTest

### Community 124 - "merge_stack.sh"
Cohesion: 0.46
Nodes (7): Heading(), PrayerSettingsScreen(), SettingsBox(), Stepper(), SwitchRow(), voiceLabel(), VoiceMenu()

### Community 126 - "QuranDataIntegrityTest"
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

### Community 134 - "BundledVoicesTest"
Cohesion: 0.25
Nodes (3): BundledVoice, BundledVoices, BundledVoicesTest

### Community 138 - "ReaderLinesTest"
Cohesion: 0.44
Nodes (3): readerBlocks(), readerLines(), ReaderLinesTest

### Community 143 - "Verification"
Cohesion: 0.33
Nodes (5): Compatibility, Not verified (needs a person with a phone), Verification, What changed, Wird 1.8.5: privacy and supply-chain hardening (pre-release)

### Community 145 - "Bundled adhan recordings"
Cohesion: 0.40
Nodes (4): Bundled adhan recordings, Processing, Result files, Where they come from

### Community 150 - "Security notes"
Cohesion: 0.22
Nodes (7): Backup import, Components, Dependencies, Network, Permissions (checked by `VoiceAndPolicyTest`), Security notes, Signing

### Community 155 - "7. Status after v1.8.1.5, and review round 2"
Cohesion: 0.15
Nodes (12): 3. Feature improvements found in the code, 4. Proposed release order, 5. Checked and found clean, 6. Open questions for you, 7.1 Done, 7.2 Still open from sections 2 and 3, 7.3 New findings (round 2), 7.4 Small features worth adding (+4 more)

### Community 156 - "Verification"
Cohesion: 0.20
Nodes (7): NoteWordsTest, Compatibility, Known limits, Not verified (needs a person with a phone), Verification, What changed, Wird 1.9.0: the app in Arabic, English and Persian (pre-release)

### Community 157 - "AdhanMode"
Cohesion: 0.33
Nodes (5): AdhanMode, ADHAN, NOTIFICATION, OFF, SILENT

### Community 161 - "Adhan voice packs"
Cohesion: 0.50
Nodes (3): Adding a voice, Adhan voice packs, Rights gate

## Knowledge Gaps
- **110 isolated node(s):** `OFF`, `SILENT`, `NOTIFICATION`, `ADHAN`, `LEVA` (+105 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 687 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **55 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ongoing log` connect `Ongoing log` to `PreferencesManager`, `BundledVoicesTest`, `Prayer`, `FavoriteKey`, `LocaleSupport`, `ReaderLinesTest`, `MainViewModel`, `MafatihRepository`, `PrayerSettingsScreen.kt`, `BlessedEvesTest`, `OwnVoiceIdTest`, `assertequals`, `LunarMonthsScreen`, `NoteWords`, `ArabicDigitsTest`, `PrefsStorageInstrumentedTest`, `PrayerAlarmConfig`, `CoordinateInput`, `PrefsStorage`, `TasbihState`, `BackupCodec`, `QuranPages`, `DayContentKind`, `ReligiousAlarms.kt`, `WorshipViewModel.kt`, `Test`, `AdhanService`, `QuranRepository`, `.handle`, `Test`, `F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)`, `PrayerAlarmReceiver.kt`, `KhumsDraft`, `PrayerTimesScreen`, `ToolsViewModel`, `VoiceAndPolicyTest`, `QuranResume`, `DataReloadsTest`, `VoiceStore`, `.isBootKey`, `MushafPage`, `MainActivity`, `MafatihViewModel`, `AdhanFadeTest`, `MushafFit.kt`, `QadaFullDayTest`, `AppNavigation`, `PlacePickerCard`, `.date`, `MushafFitCacheTest`, `QuranDataIntegrityTest`?**
  _High betweenness centrality (0.180) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `PreferencesManager` (e.g. with `.aFreshInstallRoutesKeysToTheRightStore()` and `.backupRoundTripsAcrossBothStores()`) actually correct?**
  _`PreferencesManager` has 6 INFERRED edges - model-reasoned connections that need verification._
- **What connects `OFF`, `SILENT`, `NOTIFICATION` to the rest of the system?**
  _110 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.04983388704318937 - nodes in this community are weakly interconnected._
- **Why does `PreferencesManager` connect `PreferencesManager` to `MainActivity.kt`, `MainViewModel`, `LocaleSupport`, `FavoriteKey`, `PrayerSettingsScreen.kt`, `Security notes`, `PrefsStorageInstrumentedTest`, `PrayerAlarmConfig`, `Ongoing log`, `PrefsStorage`, `TasbihState`, `ReligiousAlarms.kt`, `WorshipViewModel.kt`, `Place`, `ReaderFonts`, `AdhanService`, `.handle`, `Test`, `PrayerAlarmReceiver.kt`, `WorshipViewModel`, `KhumsDraft`, `WidgetUpdater.kt`, `ToolsViewModel`, `DataReloadsTest`, `Test`, `KhumsScreen`, `ReligiousAlarms.kt`, `.build`, `MainActivity`, `ReminderType`, `MafatihViewModel`, `VoicePackDownloader.kt`?**
  _High betweenness centrality (0.111) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Prayer` (e.g. with `Progress` and `Stages (one commit each, a full build after each stage or two)`) actually correct?**
  _`Prayer` has 2 INFERRED edges - model-reasoned connections that need verification._
- **Should `Daily Deeds Reminder v1.1.0 release notes` be split into smaller, more focused modules?**
  _Cohesion score 0.08374384236453201 - nodes in this community are weakly interconnected._