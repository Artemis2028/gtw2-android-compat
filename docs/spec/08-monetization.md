# 08. Monetization (as built in the reference port-22 release)

Model: **free app with ads; one non-consumable in-app purchase "full_game"
(product id `full_game`) removes ads and unlocks everything.** The price is
set in the store console (UNVERIFIED here). Platform-specific plumbing (AdMob,
Play Billing) is in 10.

## 1. Free tier

Free (no purchase): USA vs RUSSIA, either side as the human; no alliances for
anyone (neither the human's alliance map nor the AI's automatic allies);
difficulty and speed settings, saves of such games.

Locked behind `full_game`: the other four sides (CHINA, EUROPE, AFRICA,
SOUTH AMERICA, for either role: player or opponent; they show locked tags and
a lock dim of 40% in the pick screens; tapping one opens the Unlock screen,
01), alliances (Alliances button on Prep leads to Unlock / is not offered),
and continuing any save that involves a locked side or any ally.
Owning `full_game` makes all of this available and removes every ad.

Entitlement: owned flag is cached locally and re-checked with the store on
every app start and every return to the foreground; the store's answer wins,
so a refund or revoked purchase locks the game again (saves are kept).
Purchase and restore both update it live (screens refresh). Unacknowledged
purchases are acknowledged on every launch (the store refunds an unacknowledged
purchase after 3 days). Pending purchases show a "pending" message.
Messages shown on the Unlock screen: latest store status string.

## 2. Banner ads (free players only)

- Size: standard banner (320 x 50 dp), bottom centre.
- **Allowed screens (whitelist, everything else shows none):** Menu, Settings,
  Slots (new and continue), Prep. Never on: choose player/opponent, arsenal,
  yield editor, alliance map, battle, Game Over, Unlock.
- Screens on the whitelist keep an empty strip at the bottom equal to the
  banner height (converted to UI units: 1080 x bannerDp x density / screen
  height in pixels, capped at 220 UI units) so no button sits under the ad.
- Collapse: if the banner is not loaded or fails, the strip height is 0
  (layout collapses). A failed load retries every 60 s. Owning the game hides
  and destroys the banner immediately.

## 3. Interstitial (full-screen) ads

- Shown at one moment only: when the player presses Continue on the Game
  Over screen (win or loss), after the next Prep screen is created.
- Only for free players; only if an ad has finished loading; and only if at
  least **2.5 minutes (150 s)** passed since the last interstitial **or since
  the app started** (so launching never leads to an ad).

## 4. Consent and privacy

- Before any ad request: Google UMP consent flow (first launch / when
  required by region). Ads are requested only when consent allows. If the
  consent update fails, the flow ends and ads follow whatever consent state
  allows.
- Settings shows a "Privacy options" row only when the consent system says a
  privacy-options entry is required (EEA/UK etc.); it reopens the consent
  form.
- No ads and no consent flow for owners of the full game.
- No personal data collected by the game itself (UNVERIFIED vs. the Play
  data-safety form; rely on the store listing).

## 5. Unlock screen

Title "Unlock the full war". Bullet lines (each prefixed "+ "): "Every nation,
as player and as opponent"; "Alliances for you and for the enemy"; "No ads".
Line: "One-time purchase. Restore it any time from Settings." Buy button:
"Unlock full game" (with " - <price>" appended once the store has returned a
price; after purchase it reads "Full game unlocked"). Small button "Restore
purchase". A status line shows the latest store message ("Opening Google
Play...", "Checking purchases...", then purchased / restored / nothing to
restore / pending / error text from the store layer). Back button reads
"Back", or "Continue" once the full game is owned (it then returns to what
the player was doing). No banner on this screen. The Alliances button on
Prep and locked nation tiles open this screen for free players.
