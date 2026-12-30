<p align="center">
  <img src="docs/banner.png" alt="Black Jack" width="100%">
</p>

<p align="center">
  A blackjack table for up to six players on one computer.<br>
  Made with plain Java and Swing. No game engine.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-22%2B-deb85f?style=for-the-badge" alt="Java 22 or newer">
  <img src="https://img.shields.io/badge/Seats-1%20to%206-0c2018?style=for-the-badge" alt="1 to 6 seats">
  <img src="https://img.shields.io/badge/Dealer-Stops%20at%2017-1c8c62?style=for-the-badge" alt="Dealer stops at 17">
</p>

<p align="center">
  <img src="docs/gameplay.gif" alt="Players taking seats and playing a round" width="720">
</p>

## The game

Take a seat, get two cards and try to get closer to 21 than the dealer without going over. Play alone or fill the table with friends. Everyone at the table plays against the same dealer.

## What you can do

- **Sit** at any of the 6 open seats
- **Drag** a seat to move it, or drop it on another player to swap places
- **Play** a round with any number of players, from 1 to 6
- **Hit or stand** on anything below 21
- **Leave** the table at any time, even in the middle of a round

## Screenshots

| Start from the menu | Drag your seat |
|:---:|:---:|
| <img src="docs/menu.png" alt="The main menu"> | <img src="docs/seats.png" alt="Dragging a seat to a new place"> |
| **Hit or stand** | **See who won** |
| <img src="docs/choices.png" alt="Players choosing to hit or stand"> | <img src="docs/results.png" alt="The results of a round"> |

## Controls

Everything is done with the mouse.

| Action | How |
|---|---|
| Sit down | Click **SIT** |
| Change seats | Drag your seat left or right between rounds |
| Deal the cards | Click **START** |
| Take a card | Click **HIT** |
| Keep your hand | Click **STAND** |
| Leave the table | Click **EXIT** on your seat |

## Rules

| Rule | |
|---|---|
| **Number cards** | Worth their number |
| **J, Q, K** | Worth 10 |
| **Ace** | Always worth 1 |
| **Player** | Can hit on anything below 21 |
| **Dealer** | Must hit below 17 and stops at 17 or more |
| **Over 21** | You bust and lose, even if the dealer busts too |
| **Same score** | Tie |

## Play the game

1. Install [Java 22 or newer](https://www.oracle.com/java/technologies/downloads/).
2. Download [**BlackJack.jar**](https://github.com/fk-Prince/BlackJack/raw/main/out/artifacts/BlackJack_jar/BlackJack.jar), or [**BlackJack.exe**](https://github.com/fk-Prince/BlackJack/raw/main/out/artifacts/BlackJack_jar/BlackJack.exe) on Windows.
3. Double-click it, or run the jar from a terminal:

```bash
java -jar BlackJack.jar
```

## Run from source

You need JDK 22 or newer. The libraries the game uses, [FlatLaf](https://www.formdev.com/flatlaf/) and [MigLayout](https://www.miglayout.com/), are already inside `BlackJack.jar`, so the commands below take them from there.

```bash
git clone https://github.com/fk-Prince/BlackJack.git
cd BlackJack
javac -encoding UTF-8 -d target/classes -cp out/artifacts/BlackJack_jar/BlackJack.jar -sourcepath src/main/java src/main/java/org/example/BlackJack.java
```

Then start the game.

Windows:

```bash
java -cp "target/classes;src/main/resources;out/artifacts/BlackJack_jar/BlackJack.jar" org.example.BlackJack
```

macOS and Linux:

```bash
java -cp "target/classes:src/main/resources:out/artifacts/BlackJack_jar/BlackJack.jar" org.example.BlackJack
```

## Credits

| | |
|---|---|
| **Game Developer** | Prince |
