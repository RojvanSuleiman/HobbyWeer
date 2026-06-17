# Weer Deskundigen Hobbyclub — Android Studio Project

Native Android-app gebouwd in **Android Studio met Kotlin** voor het examen-opdracht
"Weer Deskundigen Hobbyclub" (keuze 6). Ontwikkeld door **Rojvan**.

## 📦 Inhoud

```
android-studio-project/
├── app/
│   ├── build.gradle              ← App-module configuratie
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/hobbyclub/weer/
│       │   ├── WeerApp.kt
│       │   ├── data/
│       │   │   ├── UserStore.kt        ← Lokale leden + sessie (SharedPreferences)
│       │   │   └── WeatherApi.kt       ← Retrofit OpenWeatherMap-service
│       │   ├── model/WeatherResponse.kt
│       │   └── ui/
│       │       ├── SplashActivity.kt   ← Bepaalt login of weerscherm
│       │       ├── LoginActivity.kt    ← Inloggen
│       │       ├── RegisterActivity.kt ← Registreren (voorkomt dubbele e-mails)
│       │       ├── WeatherActivity.kt  ← Hoofdscherm met weerdata
│       │       └── CreditsActivity.kt  ← Credits + uitloggen
│       └── res/
│           ├── layout/               ← Portrait layouts
│           ├── drawable/             ← Vector icons, achtergronden, knoppen
│           ├── mipmap-*/             ← App-icoon (alle densities)
│           └── values/               ← strings.xml, colors.xml, themes.xml, styles.xml
├── build.gradle                  ← Project-niveau
├── settings.gradle
├── gradle.properties
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── gradlew                       ← Linux/Mac Gradle wrapper
├── gradlew.bat                   ← Windows Gradle wrapper
└── README.md
```

## ✅ Voldoet aan alle opdrachteisen

| Eis | Implementatie |
|---|---|
| Eigen logo (ImageView) | `ic_logo.xml` vector + ImageView in alle schermen |
| Eigen naam (TextView) | "Rojvan" als TextView in `activity_credits.xml` |
| Stad kiezen + temperatuur ophalen | EditText + Button → OpenWeatherMap API call |
| Regen / droog indicator | Badge met "Het regent" / "Het is droog" + icoon |
| Tekst + grafisch | Temperatuur als grote TextView + weericoon (ImageView) |
| Inloggen verplicht | SplashActivity routeert zonder sessie naar LoginActivity |
| Geen dubbele registraties | `UserStore.register()` controleert bestaande e-mail |
| Android-app | Native Kotlin, AndroidX, Material 3 |
| Portrait + landscape | `configChanges` in manifest, ScrollView layouts werken in beide |
| Clubkleurstelling | Blauw/wit (`colors.xml`: brand_primary `#0284C7`) |
| Naam in credits | "Ontwikkeld door: **Rojvan**" prominent in CreditsActivity |
| Wind + luchtvochtigheid | Aparte metric chips op het weerscherm |

## 🚀 Project openen in Android Studio

1. **Open Android Studio** (Hedgehog of nieuwer, 2023.1.1+)
2. Klik **File → Open...**
3. Selecteer de map `android-studio-project/` (deze hele map, NIET een submap)
4. Klik **Open**
5. Android Studio doet automatisch een **Gradle Sync** — dit downloadt:
   - Gradle 8.7
   - Android Gradle Plugin 8.5.2
   - Kotlin 1.9.24
   - Alle dependencies (Retrofit, Material 3, Coil, Coroutines)
   
   ⏳ Eerste sync duurt 2-5 minuten (internet vereist).

6. Wacht op melding **"Gradle sync finished"** rechts onderaan.

## ▶️ App draaien op emulator of telefoon

### Optie A: Emulator
1. **Tools → Device Manager → Create Device**
2. Kies een telefoon (bijv. Pixel 6, API 34)
3. Klik **▶ Run 'app'** (groene play-knop bovenin) of `Shift+F10`

### Optie B: Echte Android telefoon
1. Schakel op je telefoon **Ontwikkelaarsopties** in (tik 7× op **Build-nummer** in Instellingen → Over telefoon)
2. Schakel **USB-foutopsporing** in
3. Verbind via USB → bevestig op de telefoon
4. Klik **▶ Run 'app'**

## 📱 APK bouwen voor inlevering

### Snelle Debug APK (voor demo / examen)
1. Menu: **Build → Build Bundle(s) / APK(s) → Build APK(s)**
2. Wacht tot "BUILD SUCCESSFUL" verschijnt rechts onderaan
3. Klik op **locate** in de pop-up — opent Verkenner met de APK
4. APK staat in: `app/build/outputs/apk/debug/app-debug.apk`
5. Stuur deze APK naar je docent / installeer op je telefoon

### Of via terminal:
```bash
cd android-studio-project
./gradlew assembleDebug          # Linux/Mac
gradlew.bat assembleDebug        # Windows
```

## 🔑 OpenWeatherMap API-sleutel

De sleutel is hardcoded in `app/src/main/java/com/hobbyclub/weer/data/WeatherApi.kt`:

```kotlin
const val API_KEY: String = "623ccd582a89d964f217f079f12ca351"
```

⚠️ **Belangrijk**: een **nieuw aangemaakte** OpenWeatherMap-sleutel werkt pas
na ongeveer **2 uur** (activatietijd OWM free tier). Als je `401 Invalid API key`
ziet, wacht 2 uur en probeer opnieuw, of maak een nieuwe sleutel aan via
https://home.openweathermap.org/api_keys en vervang de waarde in `WeatherApi.kt`.

Geen wijziging nodig in build of layouts — alleen die ene regel.

## 🧪 Demo-flow voor examen

1. App start → **LoginActivity** (geen account → klik "Registreer")
2. **RegisterActivity** → vul e-mail (bv. `lid@hobbyclub.nl`) + wachtwoord (≥4 tekens) + bevestig → "Registreren"
3. Direct ingelogd → **WeatherActivity** (hoofdscherm)
4. Tik op een stad-chip ("Amsterdam") of typ een stad → "Zoek"
5. Zie: stad, temperatuur in °C, weericoon, regen/droog badge, wind, luchtvochtigheid
6. Tik op het logo rechtsboven → **CreditsActivity** met clublogo, "Ontwikkeld door: Rojvan", uitlogknop
7. Probeer dezelfde e-mail nogmaals te registreren → error "Dit e-mailadres is al geregistreerd."

## ⚙️ Vereisten

- **Android Studio** Hedgehog (2023.1.1) of nieuwer
- **JDK 17** (meegeleverd met Android Studio)
- **Android SDK API 34** (downloadt via SDK Manager bij eerste sync)
- **minSdk 24** (Android 7.0 Nougat) — werkt op vrijwel elke Android telefoon

## 📝 Plan van aanpak (kort)

- **Inlogscherm**: lokaal via SharedPreferences (geen backend nodig). Wachtwoorden gehashed met SHA-256.
- **Weergave**: combinatie van **tekst + grafisch** (zon/wolk/regen vector iconen + duidelijke temperatuurtekst).
- **API**: OpenWeatherMap free `/data/2.5/weather` endpoint via Retrofit + Gson.
- **Architecture**: 4 Activities + Splash, ViewBinding, Kotlin Coroutines voor async API-calls.
- **UX**: blauw/wit clubkleurstelling, glassmorphism cards, Apple-Weather-stijl hero.
