# Architecture

MVVM, single `app` module for now (split into core/feature modules if it grows).

- `domain/model` : `CatalogTitle` (metadata only), `PlayableSource` + `LicenseInfo` (licence, attribution, source URL,
  `verifiedHeight`). `qualityLabel()` only labels 4K/1080p/etc. from a verified height.
- `domain/provider` : `ContentProvider` interface. A title is playable only if `resolvePlayable()` returns a source.
  Planned providers: public domain, Creative Commons, Internet Archive, official free OTT catalogs, licensed, user library,
  metadata-only (TMDB, "where to watch" availability where authorized).
- `data` : providers, Retrofit/Room/DataStore (later phases).
- `ui` : Compose screens; `FocusCard` is the shared D-pad focus component (scale + violet border).

## Rules
1. Metadata existing does not mean playable. No Play button without an authorized `PlayableSource`.
2. No scraping, pirate extraction, paywall/DRM bypass.
3. OTT services (Netflix, Prime, etc.) are discovery and deep-link targets only, via authorized availability data.
   Their logos are trademarks; use only where their brand terms allow.
4. TMDB attribution is required in About and licenses (Phase 4).
