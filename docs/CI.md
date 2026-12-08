# CI/CD

| Workflow | Trigger | Does | Artifact |
|---|---|---|---|
| `ci.yml` | every push, PR, manual | unit tests, then debug APK | `usman-tv-debug-apk`, `build-logs-and-reports` |
| `release.yml` | manual or tag `v*` | tests, then signed release APK | `usman-tv-release-apk` (+ GitHub Release on tags) |

## When a build fails
Open the failed run, then Summary. The "Build failed" block lists the compiler errors. Copy it to Claude, apply the fix, push, repeat.
Full logs are in the `build-logs-and-reports` artifact.

## Making a release keystore (on an Android phone, using Termux)
    pkg install openjdk-17
    keytool -genkeypair -v -keystore usman-tv.jks -alias usmantv -keyalg RSA -keysize 2048 -validity 10000
    base64 -w0 usman-tv.jks
Put the base64 output in the `SIGNING_KEYSTORE_BASE64` secret, and the passwords and alias in the other secrets.
Keep `usman-tv.jks` backed up privately: losing it means you cannot update installed apps. Never commit it or paste it in chat.
