# Graph Report - Daily Reminder  (2026-12-11)

## Corpus Check
- 255 files · ~3,086,255 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 33 file(s) not represented in the graph (top: .xml 19, .ttf 5, (none) 3)

## Summary
- 2770 nodes · 7660 edges · 152 communities (92 shown, 60 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 375 edges (avg confidence: 0.91)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `87bff7e3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MizanData
- MainActivity.kt
- Daily Deeds Reminder v1.1.0 release notes
- Daily Deeds Reminder 1.1.1
- PreferencesManager
- PrayerTimes.kt
- Deed
- Prayer
- FavoriteKey
- QuranReaderScreen.kt
- Daily Deeds Reminder 1.2.2
- steps
- MafatihRepository
- DeviceLocation.kt
- Agent Directives & Operational Rules
- ReaderHelpers.kt
- BlessedEvesTest
- Astro
- build_mizan.py
- Repository Soul & Core Identity
- assertequals
- with
- .item
- NoteWords
- PrefsStorageInstrumentedTest
- Wird 1.8.1.4: the adhan can always be stopped, and the place can be changed from the adhan settings (pre-release)
- WorshipLogicTest.kt
- PrayerTimesScreen
- CoordinateInput
- MafatihRepositoryTest
- IslamicDecor.kt
- WorshipViewModel.kt
- PrefsStorage
- TasbihState
- BackupCodec
- updates
- QuranPages
- MizanDataTest
- Wird 1.8.1.5: the Quran page by page, and deleting favourites from the list (pre-release)
- DayContentKind
- Place
- VoiceViewModel
- WorshipViewModel.kt
- PrayerSettings
- Daily Deeds Reminder 1.2.1
- Test
- Test
- QuranMushafScreen.kt
- ReaderFonts
- Daily Deeds Reminder 1.4.0
- AdhanService
- QuranRepository
- Google Play listing: draft answers (not submitted)
- MizanScreens.kt
- QuranScreen.kt
- PlaceSearch
- Wird 1.8.0 (formerly Daily Deeds Reminder)
- Test
- F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)
- THIRD_PARTY_NOTICES.md
- .handle
- Wird 1.8.3: the mushaf with TalkBack, a faster start, safer tasbih and khums (pre-release)
- WorshipViewModel
- KhumsDraft
- ToolsViewModel
- ToolsViewModel
- Daily Deeds Reminder 1.3.0
- Wird 1.8.1: the complete Tafsir al-Mizan
- Daily Deeds Reminder 1.5.0
- FavoritesScreen
- FavoritesScreen.kt
- VoiceAndPolicyTest
- QuranResume
- DataReloadsTest
- Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)
- ReaderReadingContent.kt
- Test
- RamadanScreen.kt
- PreferencesManager.kt
- Daily Deeds Reminder 1.6.0
- VoiceStore
- .isBootKey
- LunarMonthDeeds
- manifest.json
- TimetablePdf.kt
- .open
- WorshipViewModel.kt
- DeedCategory
- Daily Deeds Reminder 1.7.0
- Privacy policy / سياسة الخصوصية: Wird / ورد
- MushafPage
- PrayerAlarmConfig
- PlacePickerDialogs.kt
- Theme.kt
- AdhanFadeTest
- ToolsViewModel.kt
- MainActivity
- PrayerAlarmReceiver.kt
- SettingsScreen.kt
- Licence of the bundled text datasets
- MafatihViewModel
- ReaderLinesTest
- MushafFit.kt
- .nearest
- NoteWordsTest.kt
- QadaFullDayTest
- Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)
- Test
- Wird 1.8.1.1: reliability fixes (pre-release)
- 7. Status after v1.8.1.5, and review round 2
- Test
- UiLanguageLeftoversTest
- AdhanMode
- .date
- MizanData
- KhumsYear
- MushafFitCacheTest
- PrayerSettingsScreen.kt
- MizanFormat
- PlaceSearch
- Wird 1.8.1.2: two bundled adhan recordings (pre-release)
- NoEmptySourceFilesTest.kt
- Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)
- Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)
- MizanIndexBuilder
- ZahraPanel
- ReminderTimeCalculator.kt
- InputStream
- BroadcastReceiver
- merge_stack.sh
- PrayerContext
- CoordinateRoundingTest.kt
- WeekdayContentScreen
- BootReceiver.kt
- RtlContent
- .refresh
- PlaceSearchLatinTest
- AppLanguageTest
- MizanHeader
- .occasionsOn
- Reason
- RtlContent
- ArabicDigits
- .nearest
- ReaderCounterScreen

## God Nodes (most connected - your core abstractions)
1. `PreferencesManager` - 133 edges
2. `Prayer` - 97 edges
3. `Ongoing log` - 82 edges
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
- `Widget` --references--> `PrayerWidgetProvider`  [INFERRED]
  docs/SECURITY.md → app/src/main/java/com/dailydeeds/reminder/widget/PrayerWidgetProvider.kt
- `Permissions (checked by `VoiceAndPolicyTest`)` --references--> `VoiceAndPolicyTest`  [INFERRED]
  docs/SECURITY.md → app/src/test/java/com/dailydeeds/reminder/adhan/VoiceAndPolicyTest.kt

## Import Cycles
- None detected.

## Communities (152 total, 60 thin omitted)

### Community 0 - "MizanData"
Cohesion: 0.16
Nodes (9): MizanData, MizanEntry, MizanHeader, MizanHit, MizanKind, FRONT, INDEX, SECTION (+1 more)

### Community 2 - "Daily Deeds Reminder v1.1.0 release notes"
Cohesion: 0.08
Nodes (17): Historical completion report: original 11 deeds, successful unit tests and debug assembly, Change-of-state supplication at night: no fixed repetition count, v1.1.0: release/v1.1.0 branch, debug application ID, version code 2, Supplication entrusting one's future to Allah: anytime, three repetitions, Quran 16:6 before sleep: three repetitions, Daily Deeds Reminder v1.1.0 release notes, Short ziyara of Sahib al-Zaman: anytime, hand over heart, Thursday morning readings when leaving home to seek a need (+9 more)

### Community 3 - "Daily Deeds Reminder 1.1.1"
Cohesion: 0.50
Nodes (3): Daily Deeds Reminder 1.1.1, Distribution, Validation

### Community 5 - "PrayerTimes.kt"
Cohesion: 0.07
Nodes (11): QiblaScreen(), rememberTrueHeading(), SensorEventListener, PrayerParams, PrayerTimes, Raw, Qibla, PrayerMethodsTest (+3 more)

### Community 6 - "Deed"
Cohesion: 0.19
Nodes (8): DeedsRepository, Deed, DeedType, COUNTER, MULTI_STAGE_COUNTER, READING, TasbeehStage, DeedsRepositoryTest

### Community 7 - "Prayer"
Cohesion: 0.05
Nodes (22): AlarmWords, ArabicAlarmWords, EnglishAlarmWords, PersianAlarmWords, AlarmText, PrayerAlarmText, Prayer, DHUHR (+14 more)

### Community 8 - "FavoriteKey"
Cohesion: 0.05
Nodes (20): Ayah, FavoriteKey, FavoritesList, Mafatih, Sahifa, Weekday, FavoriteCard(), FavoriteFilter (+12 more)

### Community 9 - "QuranReaderScreen.kt"
Cohesion: 0.22
Nodes (6): Failed, Loading, MizanSearchState, MizanState, MizanViewModel, Ready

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
Cohesion: 0.15
Nodes (9): Found, freshLocation(), hasLocationPermission(), lastKnownLocation(), locateDevice(), LocationOutcome, NoPermission, ServicesOff (+1 more)

### Community 15 - "Agent Directives & Operational Rules"
Cohesion: 0.40
Nodes (4): Agent Directives & Operational Rules, Core Mandatory Workflow, Knowledge graph (graphify): look up first, read second, Quality & Verification Standards

### Community 16 - "ReaderHelpers.kt"
Cohesion: 0.20
Nodes (3): KeepScreenOn(), ScreenOnHolds, vibratorOf()

### Community 18 - "Astro"
Cohesion: 0.12
Nodes (14): Astro, Ecliptic, Equatorial, Eclipse, EclipseKind, LUNAR, SOLAR, Eclipses (+6 more)

### Community 19 - "build_mizan.py"
Cohesion: 0.06
Nodes (34): android_resources(), circle_path(), crescent_path(), draw_mark(), f(), octagram(), play_assets(), star_path() (+26 more)

### Community 20 - "Repository Soul & Core Identity"
Cohesion: 0.40
Nodes (4): Non-Negotiable Directives, Purpose & Ethos, Repository Soul & Core Identity, Triad of Accountability

### Community 23 - "with"
Cohesion: 0.10
Nodes (20): runs-on, steps, jobs, build, name, on, pull_request, push (+12 more)

### Community 24 - ".item"
Cohesion: 0.15
Nodes (13): buildRows(), Entry, Header, ItemRow(), ListRow, mafatihRows(), MafatihReaderScreen(), MafatihScreen() (+5 more)

### Community 25 - "NoteWords"
Cohesion: 0.11
Nodes (10): EclipseType, ANNULAR, HYBRID, PARTIAL, PENUMBRAL, TOTAL, ArabicNoteWords, EnglishNoteWords (+2 more)

### Community 27 - "PrefsStorageInstrumentedTest"
Cohesion: 0.14
Nodes (6): PrefsStorageInstrumentedTest, Compatibility, Not verified (needs a person with a phone), Verification, What changed, Wird 1.8.5: privacy and supply-chain hardening (pre-release)

### Community 28 - "Wird 1.8.1.4: the adhan can always be stopped, and the place can be changed from the adhan settings (pre-release)"
Cohesion: 0.18
Nodes (10): Blessed nights on the right evening, Changing the place («another area»), Compatibility notes, New section: «أعمال الأشهر القمرية», Not verified (needs a person with a phone), Occasions added (dates from Mafatih al-Jinan), Other adhan fixes, Stopping the adhan (+2 more)

### Community 29 - "WorshipLogicTest.kt"
Cohesion: 0.13
Nodes (8): HijriDay, PrayerTimesResult, WidgetModel, Khums, KhumsResult, Timetable, TimetableRow, TimetableTest

### Community 30 - "PrayerTimesScreen"
Cohesion: 0.16
Nodes (10): cardBorder(), rememberNow(), countdownText(), PrayerTimesScreen(), PrayerStrip(), ResumeTiles(), TodayHero(), TodayWeekdayTiles() (+2 more)

### Community 31 - "CoordinateInput"
Cohesion: 0.15
Nodes (12): Axis, LATITUDE, LONGITUDE, CoordinateInput, Empty, Invalid, Reason, NOT_A_NUMBER (+4 more)

### Community 32 - "MafatihRepositoryTest"
Cohesion: 0.06
Nodes (9): MafatihRepositoryTest, QuranRepositoryTest, SearchRepositoryTest, ReminderTimeCalculatorTest, ColorSchemeContrastTest, Daily Deeds Reminder 1.2.0, Distribution, Key Features (+1 more)

### Community 33 - "IslamicDecor.kt"
Cohesion: 0.10
Nodes (6): CircularProgressBar(), EmeraldBanner(), IslamicPattern(), khatam(), OrnamentDivider(), OrnateTitle()

### Community 36 - "TasbihState"
Cohesion: 0.13
Nodes (3): TasbihState, TasbihSafetyTest, TasbihTest

### Community 37 - "BackupCodec"
Cohesion: 0.26
Nodes (5): BackupCodec, Error, Import, Ok, Ongoing log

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
Nodes (22): Entry, SearchRepository, WeekdayRepository, DayContent, DayContentKind, DUA, ZIYARAT, SearchResultItem (+14 more)

### Community 43 - "Place"
Cohesion: 0.15
Nodes (10): AdhanPlanner, AlarmKind, IMSAK, MAIN, PRE, PlannedAlarm, Place, PlacePresets (+2 more)

### Community 44 - "VoiceViewModel"
Cohesion: 0.13
Nodes (7): LazyViewModels, Failed, Idle, Loaded, Loading, RemoteVoicesState, VoiceViewModel

### Community 46 - "PrayerSettings"
Cohesion: 0.16
Nodes (7): CalcMethod, CUSTOM, LEVA, TEHRAN, PrayerSettings, VoiceIds, AdhanModelsTest

### Community 47 - "Daily Deeds Reminder 1.2.1"
Cohesion: 0.33
Nodes (5): Daily Deeds Reminder 1.2.1, Fixed, Improved, Known limits, Verification

### Community 48 - "Test"
Cohesion: 0.25
Nodes (3): KhumsInput, KhumsTest, QadaTest

### Community 54 - "Daily Deeds Reminder 1.4.0"
Cohesion: 0.33
Nodes (5): Content, Daily Deeds Reminder 1.4.0, Look and feel, Notes and limits, Verification

### Community 55 - "AdhanService"
Cohesion: 0.13
Nodes (5): AdhanService, Callback, VolumeProvider, 1.1 The adhan does not stop when you pull down the notification panel, Adhan and alarm reliability

### Community 56 - "QuranRepository"
Cohesion: 0.16
Nodes (7): QuranDataProvider, QuranRepository, Ayah, RevelationType, MADANI, MAKKI, Surah

### Community 57 - "Google Play listing: draft answers (not submitted)"
Cohesion: 0.18
Nodes (10): Content rating and audience, Content rights (read before submitting), Data safety form, Full description (English), Google Play listing: draft answers (not submitted), Graphics (in `branding/play/`), Permission declarations and justifications, Release checklist (+2 more)

### Community 58 - "MizanScreens.kt"
Cohesion: 0.26
Nodes (13): entryTitle(), MizanAyahScreen(), MizanCard(), MizanHomeContent(), MizanHomeScreen(), MizanReaderScreen(), MizanSurahScreen(), ParagraphView() (+5 more)

### Community 59 - "QuranScreen.kt"
Cohesion: 0.11
Nodes (18): appLocale(), displayName(), gregorianMonthName(), localNumber(), surahDisplayName(), surahTitle(), GlobalSearchScreen(), resultWording() (+10 more)

### Community 61 - "Wird 1.8.0 (formerly Daily Deeds Reminder)"
Cohesion: 0.22
Nodes (8): Application id changed: move your data, Google Play preparation (nothing published), Known limits, Name and logo, Release signing and verification, Verification, Why Google warned on every install, Wird 1.8.0 (formerly Daily Deeds Reminder)

### Community 62 - "Test"
Cohesion: 0.14
Nodes (12): AddTo, Bulk, QadaDialog, QadaEntry, QadaKind, ASR, DHUHR, FAJR (+4 more)

### Community 63 - "F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)"
Cohesion: 0.23
Nodes (7): BootWork, ALL, NONE, PRAYER_ONLY, DirectBoot, DirectBootTest, F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)

### Community 65 - ".handle"
Cohesion: 0.15
Nodes (9): AdhanActionReceiver, Confirmed good (reviewed, no issue), Executive summary, F-3 — `MainActivity` is exported and accepts intent extras from any app — **INFO** (by design; no data exposure), F-4 — `androidx.profileinstaller.ProfileInstallReceiver` exported — **INFO** (library component, permission-protected), Findings, Prioritized summary, Target artifact (+1 more)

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
Cohesion: 0.18
Nodes (9): 1.2 You can't set the prayer times to another area, 1. Your two notes, 2. Other findings, 3. Feature improvements found in the code, 4. Proposed release order, 5. Checked and found clean, 6. Open questions for you, Rest of the app (+1 more)

### Community 76 - "FavoritesScreen.kt"
Cohesion: 0.07
Nodes (5): FilterChipRow(), daysAwayText(), CalendarScreen(), HubEntry, WorshipHubScreen()

### Community 77 - "VoiceAndPolicyTest"
Cohesion: 0.06
Nodes (18): BundledVoice, BundledVoices, ParseResult, RemoteVoice, VoiceManifest, VoiceUrlPolicy, fetchManifest(), BundledVoicesTest (+10 more)

### Community 78 - "QuranResume"
Cohesion: 0.15
Nodes (8): Kind, AYAH, PAGE, SURAH, QuranResume, Target, QuranReaderScreen(), QuranResumeTest

### Community 80 - "Wird 1.8.4: the features still missing — resume tile, a full day of qada, blessed-night eves, adhan fade-in (pre-release)"
Cohesion: 0.18
Nodes (10): Adhan, Backup import, Blessed nights, Compatibility, Make-up prayers (qada), Not verified (needs a person with a phone), The Quran, Today (+2 more)

### Community 81 - "ReaderReadingContent.kt"
Cohesion: 0.09
Nodes (7): CounterOrb(), CounterStageRow(), readerLineShape(), ReaderCounterContent(), ReaderReadingContent(), ReaderTextCard(), SahifaScreen()

### Community 82 - "Test"
Cohesion: 0.18
Nodes (4): AlarmGuard, PendingSnoozes, AlarmGuardTest, PendingSnoozesTest

### Community 83 - "RamadanScreen.kt"
Cohesion: 0.08
Nodes (26): AppNavigation(), rememberStrongBuzz(), qadaTitle(), AyatScreen(), EclipseCard(), AmountField(), KhumsScreen(), money() (+18 more)

### Community 85 - "Daily Deeds Reminder 1.6.0"
Cohesion: 0.25
Nodes (7): Adhan, Daily Deeds Reminder 1.6.0, Known limits, Prayer times, Security, Verification, Voices

### Community 89 - "LunarMonthDeeds"
Cohesion: 0.28
Nodes (3): LunarMonthDeeds, Section, LunarMonthDeedsTest

### Community 95 - "Daily Deeds Reminder 1.7.0"
Cohesion: 0.17
Nodes (11): Backup, Daily Deeds Reminder 1.7.0, Khums calculator (حاسبة الخمس), Known limits, Make-up prayers and fasts (القضاء), Ramadan and Imsak timetable (رمضان والإمساك), Salat al-Ayat (صلاة الآيات), Tasbih (المسبحة) (+3 more)

### Community 96 - "Privacy policy / سياسة الخصوصية: Wird / ورد"
Cohesion: 0.50
Nodes (3): English, Privacy policy / سياسة الخصوصية: Wird / ورد, العربية

### Community 97 - "MushafPage"
Cohesion: 0.21
Nodes (8): AyahActionsDialog(), AyahRun(), ayahShareText(), ayahText(), GoToPageDialog(), MushafPage(), QuranMushafScreen(), SurahTitle()

### Community 98 - "PrayerAlarmConfig"
Cohesion: 0.19
Nodes (3): PrayerAlarmConfig, AdhanVoiceChoice, AdhanVoiceChoiceTest

### Community 99 - "PlacePickerDialogs.kt"
Cohesion: 0.11
Nodes (6): appLanguage(), coordinateErrorText(), PlacePickerCard(), CitySearchDialog(), CoordinateField(), CoordinatesDialog()

### Community 101 - "AdhanFadeTest"
Cohesion: 0.31
Nodes (3): AdhanFade, AdhanFadeTest, Verification

### Community 102 - "ToolsViewModel.kt"
Cohesion: 0.19
Nodes (6): Countdown, TimeFormat, DailyNote, DailyNotes, DailyNotesConfig, DailyNotesTest

### Community 105 - "SettingsScreen.kt"
Cohesion: 0.19
Nodes (8): ReminderWording, findActivity(), LanguagePicker(), NoteText(), ReminderSettingCard(), SectionTitle(), SettingsCard(), SettingsScreen()

### Community 106 - "Licence of the bundled text datasets"
Cohesion: 0.40
Nodes (4): Copyright of the original works, Licence of the bundled text datasets, Other texts, Texts from the OpenITI corpus (CC BY-NC-SA 4.0)

### Community 108 - "ReaderLinesTest"
Cohesion: 0.44
Nodes (3): readerBlocks(), readerLines(), ReaderLinesTest

### Community 109 - "MushafFit.kt"
Cohesion: 0.18
Nodes (4): fitMushafFontSize(), MushafFitCache, MushafFitKey, MushafLayout

### Community 113 - "Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)"
Cohesion: 0.29
Nodes (6): Install, Not verified (needs a person with a phone), Rights of the adhan recordings, Switching between adhans, Verification, Wird 1.8.1.3: switch the adhan for all prayers at once (pre-release)

### Community 115 - "Wird 1.8.1.1: reliability fixes (pre-release)"
Cohesion: 0.22
Nodes (8): App, Install, Known and unchanged, Not verified on a device (no physical phone available), Prayer alarms, Security and hardening, Verification, Wird 1.8.1.1: reliability fixes (pre-release)

### Community 116 - "7. Status after v1.8.1.5, and review round 2"
Cohesion: 0.29
Nodes (7): 7.1 Done, 7.2 Still open from sections 2 and 3, 7.3 New findings (round 2), 7.4 Small features worth adding, 7.5 Proposed release order (replaces section 4), 7.6 Checked and found clean (round 2), 7. Status after v1.8.1.5, and review round 2

### Community 118 - "UiLanguageLeftoversTest"
Cohesion: 0.12
Nodes (10): UiLanguageLeftoversTest, StringResourcesTest, Changes visible in Arabic, Compatibility, Known limits, Not verified (needs a person with a phone), Stays Arabic on purpose, Verification (+2 more)

### Community 119 - "AdhanMode"
Cohesion: 0.33
Nodes (5): AdhanMode, ADHAN, NOTIFICATION, OFF, SILENT

### Community 120 - ".date"
Cohesion: 0.19
Nodes (6): CalendarNames, AppLanguage, ARABIC, ENGLISH, PERSIAN, CalendarNamesTest

### Community 121 - "MizanData"
Cohesion: 0.14
Nodes (8): ReminderSettings, ReminderType, BEDTIME, EVENING, MORNING, NIGHT, THURSDAY, AlarmScheduler

### Community 124 - "PrayerSettingsScreen.kt"
Cohesion: 0.21
Nodes (9): canScheduleExactAlarms(), PermissionHealthCard(), Heading(), PrayerSettingsScreen(), SettingsBox(), Stepper(), SwitchRow(), voiceLabel() (+1 more)

### Community 127 - "Wird 1.8.1.2: two bundled adhan recordings (pre-release)"
Cohesion: 0.25
Nodes (7): Also in this release (from 1.8.1.1), Install, Not verified (needs a person with a phone), The adhan, Verification, Where the recordings come from (read this), Wird 1.8.1.2: two bundled adhan recordings (pre-release)

### Community 129 - "Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)"
Cohesion: 0.33
Nodes (5): Compatibility, Fixes, Not verified (needs a person with a phone), Verification, Wird 1.8.1.6: small fixes, including a backup regression from 1.8.1.5 (pre-release)

### Community 130 - "Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)"
Cohesion: 0.25
Nodes (7): Alarms, Compatibility, Not verified (needs a person with a phone), Platform, Prayer times, Verification, Wird 1.8.2: Android 16 target, alarms that survive a restart, high-latitude prayer times (pre-release)

### Community 135 - "BroadcastReceiver"
Cohesion: 0.18
Nodes (5): BlessedEveReceiver, DailyReminderReceiver, OccasionAlarmReceiver, BroadcastReceiver, LocaleSupport

### Community 137 - "PrayerContext"
Cohesion: 0.17
Nodes (5): PrayerContext, PrayerInstant, ImsakPlannerTest, PrayerScheduleTest, WidgetModelTest

### Community 142 - "RtlContent"
Cohesion: 0.18
Nodes (10): DeedCategory, AFTER_PRAYER, ALL, ANYTIME, BEDTIME, MORNING_EVENING, NIGHT, QURAN (+2 more)

### Community 150 - "MizanHeader"
Cohesion: 0.20
Nodes (8): Backup import, Components, Dependencies, Network, Permissions (checked by `VoiceAndPolicyTest`), Security notes, Signing, Widget

### Community 151 - ".occasionsOn"
Cohesion: 0.12
Nodes (11): Occasion, OccasionKind, BIRTH, EID, EVENT, MARTYRDOM, NIGHT, ShiaCalendar (+3 more)

### Community 152 - "Reason"
Cohesion: 0.25
Nodes (8): Reason, EMPTY, NO_VALID_DATA, NOT_A_BACKUP, OTHER_APP, TOO_LARGE, TOO_MANY_ENTRIES, UNSUPPORTED_VERSION

### Community 153 - "RtlContent"
Cohesion: 0.24
Nodes (7): RtlContent(), Design (stage 0, done), Progress, Review findings carried forward (review of stages 0-2), Rules, Stages (one commit each, a full build after each stage or two), v1.9.0: UI languages (Arabic, English, Persian)

### Community 156 - ".nearest"
Cohesion: 0.29
Nodes (6): Compatibility, Known limits, Not verified (needs a person with a phone), Verification, What changed, Wird 1.9.0: the app in Arabic, English and Persian (pre-release)

## Knowledge Gaps
- **110 isolated node(s):** `OFF`, `SILENT`, `NOTIFICATION`, `ADHAN`, `LEVA` (+105 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 694 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ongoing log` connect `BackupCodec` to `PreferencesManager`, `Prayer`, `FavoriteKey`, `BroadcastReceiver`, `QuranReaderScreen.kt`, `MafatihRepository`, `BootReceiver.kt`, `ReaderHelpers.kt`, `BlessedEvesTest`, `assertequals`, `.item`, `RtlContent`, `ArabicDigits`, `PrefsStorageInstrumentedTest`, `NoteWords`, `CoordinateInput`, `WorshipViewModel.kt`, `PrefsStorage`, `TasbihState`, `QuranPages`, `DayContentKind`, `Place`, `VoiceViewModel`, `WorshipViewModel.kt`, `Test`, `AdhanService`, `QuranRepository`, `QuranScreen.kt`, `Test`, `F-1 — Whole settings file placed in device-protected (direct-boot) storage — **LOW** (privacy / data-minimization)`, `KhumsDraft`, `ToolsViewModel`, `VoiceAndPolicyTest`, `QuranResume`, `DataReloadsTest`, `VoiceStore`, `.isBootKey`, `LunarMonthDeeds`, `MushafPage`, `PrayerAlarmConfig`, `PlacePickerDialogs.kt`, `AdhanFadeTest`, `MainActivity`, `MafatihViewModel`, `ReaderLinesTest`, `MushafFit.kt`, `QadaFullDayTest`, `UiLanguageLeftoversTest`, `.date`, `MushafFitCacheTest`, `PlaceSearch`?**
  _High betweenness centrality (0.195) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `PreferencesManager` (e.g. with `.aFreshInstallRoutesKeysToTheRightStore()` and `.backupRoundTripsAcrossBothStores()`) actually correct?**
  _`PreferencesManager` has 6 INFERRED edges - model-reasoned connections that need verification._
- **What connects `OFF`, `SILENT`, `NOTIFICATION` to the rest of the system?**
  _110 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.07096774193548387 - nodes in this community are weakly interconnected._
- **Why does `PreferencesManager` connect `PreferencesManager` to `MainActivity.kt`, `Deed`, `BroadcastReceiver`, `FavoriteKey`, `MizanHeader`, `PrefsStorageInstrumentedTest`, `WorshipViewModel.kt`, `PrefsStorage`, `TasbihState`, `BackupCodec`, `Place`, `WorshipViewModel.kt`, `PrayerSettings`, `ReaderFonts`, `AdhanService`, `Test`, `.handle`, `WorshipViewModel`, `KhumsDraft`, `AdhanService.kt`, `ToolsViewModel`, `ToolsViewModel`, `DataReloadsTest`, `Test`, `RamadanScreen.kt`, `PreferencesManager.kt`, `MainViewModel.kt`, `.isBootKey`, `PrayerAlarmConfig`, `MainActivity`, `PrayerAlarmReceiver.kt`, `MafatihViewModel`, `MizanData`, `KhumsYear`?**
  _High betweenness centrality (0.102) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Prayer` (e.g. with `Progress` and `Stages (one commit each, a full build after each stage or two)`) actually correct?**
  _`Prayer` has 2 INFERRED edges - model-reasoned connections that need verification._
- **Should `Daily Deeds Reminder v1.1.0 release notes` be split into smaller, more focused modules?**
  _Cohesion score 0.08374384236453201 - nodes in this community are weakly interconnected._