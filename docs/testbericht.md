Testbericht backend

Datum: 13.12.2026
Commit: d836221bfed190dfbde8a90f53f0d5c54392d4c8
Pipeline-Ergebnis: rot -> oh oh

## 1. Umfang
* geprüft: Backend -> Controller (GameController) und Service (GameService, TitleNormalizer, GameBadges) (und H2 Datenbank).
* Nicht geprüft: SteamController, produktive Db, Frontend.

## 2. Ergebnis
Alle automatisierten Testfälle im Backend

tc-01 -> GameControllerTest (3 Tests) -> return 200/404 -> nicht bestanden
tc-02 -> GameApiIntegrationTest (4 Tests) -> return 200/404 -> bestanden
tc-03 -> GameServiceTest (6 Tests) -> Rückgabewert -> bestanden
tc-04 -> GameBadgesTest (2 Tests) -> true oder false -> bestanden
tc-05 -> TitleNormalizer (6 Tests) -> normaliser Titel/ error -> bestanden

## 3. Offene Defekte
tc-01 -> sucht im Test Elden Ring 2 statt Elden Ring
Suche -> 500 statt 400 schweregrad mittel

## 4. Kennzahlen
Total: 49 % (204 von 412 Instructions abgedeckt)
Abdeckung
* ch.diethelm.backend.controller: 12% coverage -> 17 von 131
* ch.diethelm.backend.config: 59% cov -> 89 von 149
* ch.diethelm.backend,service: 76% cov -> 95 von 129
* Branch-Abdeckung (Total): 100%
Durchlaufquote: 21/21 = 100%
Erfolgsquote: 20/21 = 95%
Fehlerdichte: 5%

## 5. Empfehlung
Alle 20 auto. Tests sind grün (Erfolgsquote 95), jedoch liegt die Abdeckung nur 49%
und SteamContrller nicht getestet und kann offene defekt haben. Aber man kann es freigeben