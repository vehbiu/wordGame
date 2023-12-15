# Word Game
A Wordle-style desktop game in JavaFX: guess the hidden 5-letter word before you run out of tries or time.

<p align="center"><img src="docs/demo.gif" alt="Playing a round: picking a difficulty, making guesses, winning, then the word list and round history tabs" width="700"></p>

## Screenshots
| Round in progress | Round won |
| --- | --- |
| ![Two guesses on the board with colored letters](docs/round-in-progress.png) | ![The word guessed on the third try, with the Play Again button](docs/round-won.png) |
| **Word list search** | **Round history** |
| ![Word list filtered with the pattern cr-n-](docs/word-list.png) | ![Round history showing a won round and its guesses](docs/round-history.png) |

## How to play
1. Pick Easy, Medium or Hard.
2. Type a 5-letter word and press Enter or click Try Guess.
3. Green means the letter is in the right spot, yellow means it is in the word but in another spot, red means it is not in the word.
4. Find the word before the rows or the timer run out, then click Play Again.

## Features
- Three difficulties with fewer rows and less time as it gets harder (Easy: 5 rows, 60 s; Medium: 4 rows, 45 s; Hard: 3 rows, 30 s)
- Timer that starts on your first guess
- Points for winning, and a penalty for losing
- Guesses are checked against a list of about 15,000 words; the text turns green or red as you type
- Word List tab to search the list, with `-` as a wildcard (for example `cr-n-`)
- Round History tab with each past round's answer, guesses and result

## Built with
- Java 20, JavaFX, Maven

## Running it
Requires JDK 20+.
```bash
./mvnw clean javafx:run
```
