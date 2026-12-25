# 20243007052 – Assignment Two: Whack-a-Mole

Whack-a-Mole for COMPX202/Y05853 Assignment Two.

*Student ID:* 20243007052
*Paper:* COMPX202/Y05853 Mobile Computing and Software Architecture

A 30 second reaction game. A mole pops out of one of nine holes at random; tap it before
it ducks back down to score a point. When the countdown finishes the player saves their
score with a name and an avatar colour, and the five best scores are shown on the
leaderboard.

## Screens

| MainActivity | GameActivity | PlayerActivity | LeaderboardActivity |
|---|---|---|---|
| ![Main](docs/screenshots/01_main.png) | ![Game](docs/screenshots/02_game.png) | ![Player](docs/screenshots/03_player.png) | ![Leaderboard](docs/screenshots/04_leaderboard.png) |

All four screenshots were taken on the Pixel 5 emulator (API 36) running the debug build.

## Activities

| Activity | Purpose |
|---|---|
| `MainActivity` | Banner plus the **Play Game** and **Leaderboard** buttons. |
| `GameActivity` | 3x3 board, time and score readouts; hosts a `GameLogic` instance. |
| `PlayerActivity` | Shows the finished score, collects a name and an avatar colour, saves the entry. |
| `LeaderboardActivity` | Lists the five best scores with avatar, name and score. |

`GameActivity`, `PlayerActivity` and `LeaderboardActivity` are declared with
`android:noHistory="true"` in the manifest, which is what makes the Back button return to
`MainActivity` exactly as the Appendix C state diagram requires.

## Java classes

| Class | Role |
|---|---|
| `Mole` | One hole: its index, its `ImageView` and whether it is currently visible. |
| `Player` | A saved leaderboard entry: name, avatar `Drawable` and score. |
| `GameLogic` | The game rules: mole loop (`Handler`), countdown (`CountDownTimer`), scoring and the two text readouts. |
| `Leaderboard` | Singleton that keeps the five best `Player` entries, sorted highest score first. |

### Notes on the design

* The mole loop uses one `Runnable` re-posted on a `Handler`, so no thread ever blocks the
  UI. A mole is shown for `MOLE_DISPLAY_TIME` (900 ms), then hidden for the same time
  before the next mole appears in a random hole.
* `CountDownTimer` runs for `GAME_DURATION` (30 s). On the last tick the game stops and
  `PlayerActivity` is started with the score in an Intent extra.
* Two small methods exist beyond the Appendix D class diagram: `GameLogic.onMoleTapped(int)`
  (the board ImageViews need a click handler) and `GameLogic.stopGame()` (cancels the timers
  if the user leaves mid-game). Both are commented in the code.
* The layout IDs, weights, margins and text appearances follow Appendix A; the layout files
  are `activity_main.xml`, `activity_game.xml`, `activity_player.xml` and
  `activity_leaderboard.xml`.
* Launcher icons are generated from the supplied mole artwork by `make_icons.py`.

## Building and running

1. Open the `20243007052-AssignmentTwo` folder in Android Studio (Gradle 9.6, AGP 9.3.0).
2. Let Gradle sync, then run the `app` configuration on an emulator or device (min SDK 24).

From the command line:

```bash
./gradlew assembleDebug     # build the app
./gradlew testDebugUnitTest # run the Leaderboard unit tests
```

`local.properties` is not committed, so Android Studio / Gradle will create it with your own
SDK path on first sync.

## Tests

`LeaderboardTest` checks the three leaderboard rules: the list never grows past five
entries, entries are ordered from the highest score down, and a score that is worse than
the five kept ones is not added.

## Commit history

The history is split by part of the specification, with one commit per screen, per group of
classes and per fix, for example:

- `Part A: create the Gradle project, theme, launcher icon and supplied artwork`
- `Part B: lay out the MainActivity / GameActivity / PlayerActivity / LeaderboardActivity screens`
- `Part C: navigate from MainActivity to the game and the leaderboard`
- `Part C: close the keyboard when the player finishes typing their name`
- `Part D: model the mole holes and the game rules` / `run the game from GameActivity`
- `Part D: collect the player name and avatar for a score` / `keep and display the top five scores`
- `Part I: document the app and add emulator screenshots` / `unit test the leaderboard's five score limit`

Run `git log --oneline` for the full list.