<div align="center">

<img src="assets/banner.svg" width="100%" alt="Acyka android-login: sign in with Acyka on Android" />

**Sign in with Acyka from an Android app.**

One dependency and one `ActivityResultContract`. Nobody types a password if Acyka is installed.

[**acyka.dev**](https://acyka.dev) · [how it works](https://acyka.dev/en/native) · [for Android](https://acyka.dev/en/native/android)

</div>

## What happens

1. Your app opens the Acyka app, which already knows who the person is.
2. The person sees the name of your app and what it asks for, and allows it.
3. Acyka answers your app with a code, and the library exchanges it for tokens.

If Acyka is not installed, the same thing happens in a browser tab.

## Try the example

You need an application from the [console](https://console.acyka.dev/new): add the platform
Android to it, with the package name `cc.acyka.example` and the SHA-256 of the key you sign with
(`./gradlew signingReport` prints it). The console gives you a client id and an App URL.

```bash
git clone https://github.com/cykacloud/acyka-android-login && cd acyka-android-login
./gradlew :app:installDebug -Pacyka.clientId=acy_… -Pacyka.loginHost=app100001.login.acyka.dev
```

## Put it in your app

The library is in Acyka's own registry, so the address goes into `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://acyka.dev/packages/maven") { content { includeGroup("cc.acyka") } }
    }
}
```

and into the build file of the app, with your App URL without `https://`:

```kotlin
android.defaultConfig.manifestPlaceholders["acykaLoginHost"] = "app100001.login.acyka.dev"

dependencies { implementation("cc.acyka:login-android:1.2.0") }
```

Then sign in:

```kotlin
private val login = registerForActivityResult(AcykaLogin()) { answer ->
    when (answer) {
        is AcykaAnswer.Code -> lifecycleScope.launch(Dispatchers.IO) { keep(answer.exchange()) }
        AcykaAnswer.Cancelled -> Unit
        is AcykaAnswer.Failed -> show(answer.error)
    }
}

login.launch(AcykaRequest("acy_…", scopes = listOf("openid", "profile", "lists:read")))
```

[`MainActivity.kt`](app/src/main/kotlin/cc/acyka/example/MainActivity.kt) is the whole of it.

## Two things that go wrong

- **The answer opens in a browser instead of the app.** The key in the console is not the
  one the app is signed with. A debug build and a build from Google Play have different
  ones, and the console takes both.
- **It worked yesterday.** Tokens last an hour. Ask for `offline_access` to renew them,
  and keep them encrypted and out of backups.

## Others like it

| | |
|---|---|
| [acyka-card](https://github.com/cykacloud/acyka-card) | What you are watching, on your README |
| [acyka-telegram-starter](https://github.com/cykacloud/acyka-telegram-starter) | A Telegram bot, TypeScript |
| [acyka-discord-starter](https://github.com/cykacloud/acyka-discord-starter) | A Discord bot, TypeScript |
| [acyka-web-starter](https://github.com/cykacloud/acyka-web-starter) | A page with no server, TypeScript |
| [acyka-terminal](https://github.com/cykacloud/acyka-terminal) | A command line, Python |
| [acyka-apple-login](https://github.com/cykacloud/acyka-apple-login) | Signing in on iPhone, iPad and Mac, Swift |
| [acyka-sdk](https://github.com/cykacloud/acyka-sdk) | The API itself in six languages |

MIT. Take it, rename it, and make it yours.
