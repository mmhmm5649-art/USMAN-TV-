# Secrets and configuration

| Name | Where | Needed from | Purpose |
|---|---|---|---|
| `TMDB_API_KEY` | GitHub repo > Settings > Secrets and variables > Actions | Phase 2 | TMDB metadata. Injected into `BuildConfig.TMDB_API_KEY`. |
| `SIGNING_KEYSTORE_BASE64` | GitHub Secret | Release build | Base64 of release keystore. |
| `SIGNING_KEY_ALIAS` | GitHub Secret | Release build | Key alias. |
| `SIGNING_KEYSTORE_PASSWORD` | GitHub Secret | Release build | Keystore password. |
| `SIGNING_KEY_PASSWORD` | GitHub Secret | Release build | Key password. |

Never commit keys, keystores, passwords or tokens. `.gitignore` already excludes `*.jks`, `*.keystore`,
`keystore.properties`, `secrets.properties` and `.env`.
A debug APK builds fine without any secret.
