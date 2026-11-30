# Fantasy Football Trade Analyzer

A Java program that helps users decide whether a fantasy football trade is worth accepting.

## The Problem

Fantasy football players sometimes have trouble deciding if a trade is fair. This program compares players' average fantasy points per game to help users make better decisions.

## How It Works

The program loads NFL player statistics from a CSV file. Users enter the players they are giving away and receiving. The program calculates each side's fantasy points per game and recommends whether to accept the trade.

![System Diagram](docs/Flowchart.png)

## Tech Stack

- Java
- BufferedReader and ArrayList
- NFL statistics CSV from nflverse
- VS Code and GitHub

## How to Run

1. Install Java JDK 25 or newer.
2. Open Terminal and run:

```bash
git clone https://github.com/VenkataVud/Fantasy-Football-Trade-Analyzer.git
cd Fantasy-Football-Trade-Analyzer
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

Make sure `data/player_stats.csv` is included in the project.

## Example Input and Output

```text
Loaded 1842 players.
=== Fantasy Football Trade Analyzer ===

Choose a scoring format:
1. Standard
2. Half-PPR
3. Full-PPR
Enter your choice: 3

How many players are you giving away? 1
Enter player name: Malik Nabers
Malik Nabers added!

How many players are you receiving? 1
Enter player name: Jaxson Dart
Jaxson Dart added!

=== Trade Results ===
You Give:
Malik Nabers (WR): 15.57 PPG
Total: 15.57 PPG

You Receive:
Jaxson Dart (QB): 18.20 PPG
Total: 18.20 PPG

Recommendation: Accept the trade!
```

## Roadmap

- [x] Load NFL player statistics
- [x] Create Player class
- [x] Allow users to select players
- [x] Calculate trade values
- [x] Display trade recommendations
- [x] Add input validation and duplicate checking
- [x] Add different fantasy scoring formats
- [ ] Automatically update NFL statistics
- [ ] Create a website interface

## Demo

[Watch my project walkthrough](https://youtu.be/SPW9qxOjC8A)
