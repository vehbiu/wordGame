package me.vehbi.wordgame;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import me.vehbi.wordgame.game.Difficulty;
import me.vehbi.wordgame.game.Game;
import me.vehbi.wordgame.store.Words;
import me.vehbi.wordgame.util.NotifUtil;
import me.vehbi.wordgame.util.TimeUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class HelloController {
    @FXML
    private Text pts;
    @FXML
    private Text timeLeft;
    @FXML
    private ListView<String> roundHistory;
    @FXML
    private Pane actionsPane;
    @FXML
    private Button playAgain;
    @FXML
    private Pane letterRows;
    @FXML
    private TextField guessWord;
    @FXML
    private ListView<String> validWordList;
    @FXML
    private TabPane mainPane;

    private final ArrayList<ArrayList<Group>> letterBoxes = new ArrayList<>();

    @FXML
    private void initialize() {
        validWordList.getItems().addAll(Words.words);
        letterRows.getChildren().forEach(pane -> {
            Pane item = (Pane) pane;
            letterBoxes.add(new ArrayList<>() {{
                item.getChildren().forEach(charBox -> add((Group) charBox));
            }});
            item.getChildren().forEach(charBox -> {
                Text textArea = (Text) ((Group) charBox).getChildren().get(1);
                textArea.setText("-");
                ((Rectangle) ((Group) charBox).getChildren().get(0)).setFill(Color.GRAY);
            });
        });
        Game.startNewRound();
        new AnimationTimer() {
            @Override
            public void handle(long l) {
                if (Game.getCurrentRound() == null) return;
//                if (Game.getCurrentRound().getGuesses().size() >= Game.getCurrentRound().getMaxGuesses()) {
//                    NotifUtil.showError("You lost! Better luck next time!");
//                    setButtonsDisabled(true);
//                    return;
//                }
                if (Game.getCurrentRound().lost() && !playAgain.isVisible()) {
                    Game.points -= (Game.getCurrentRound().getWord().length() / 2);
                    NotifUtil.showError("You lost! Better luck next time!");
                    setButtonsDisabled(true);
                }
                int timeLeft = Game.getCurrentRound().getTimeLeft();
                if (timeLeft <= 0) {
                    HelloController.this.timeLeft.setText("No Time Left!");
                    return;
                }
                HelloController.this.timeLeft.setText(String.format("Time Left: %s", timeLeft));
            }
        }.start();
    }


    @FXML
    private void clearAllTextFields() {
        letterBoxes.forEach(box -> box.forEach(group -> {
            Text textArea = (Text) group.getChildren().get(1);
            textArea.setText("-");
            textArea.setFill(Color.BLACK);
            ((Rectangle) group.getChildren().get(0)).setFill(Color.GRAY);
        }));
    }

    private void display() {
        pts.setText(String.format("Points: %s", Game.points));
        clearAllTextFields();
        AtomicInteger i = new AtomicInteger();
        String currWord = Game.getCurrentRound().getWord();
        Game.getCurrentRound().getGuesses().forEach(word -> {
            AtomicInteger curr = new AtomicInteger();
            String[] _word = word.split("");
            letterBoxes.get(i.getAndIncrement()).forEach(group -> {
                Text letterBox = (Text) group.getChildren().get(1);
                String chr = _word[curr.getAndIncrement()];
                letterBox.setText(chr);
                if (!currWord.contains(chr)) {
                    letterBox.setFill(Color.RED);
                    if (Game.difficulty == Difficulty.HARD) {
                        Game.points--;
                    }
                } else if (currWord.indexOf(chr) == word.indexOf(chr)) {
                    letterBox.setFill(Color.GREEN);
                    if (Game.difficulty == Difficulty.EASY) {
                        Game.points++;
                    }
                } else {
                    letterBox.setFill(Color.YELLOW);
                }
            });
        });

        roundHistory.getItems().clear();
        Game.roundHistory.forEach(round -> {
            if (round.equals(Game.getCurrentRound())) return;
            roundHistory.getItems().add(String.format(
                    "Correct: %s - Guess Count: %s - Guesses: %s - Won?: %s", round.getWord(), round.getGuessAmt(), round.getGuesses().stream().map(Object::toString).collect(Collectors.joining(", ")), round.won()
            ));
        });

    }

    @FXML
    private void runTryGuess() {
        String word = guessWord.getText();
        if (word.length() != 5) {
            NotifUtil.showError("Words must be 5 letters long!");
            return;
        }
        if (!Words.isValid(word)) {
            NotifUtil.showError(String.format("The word %s is not valid! Check the Word List tab to see if a word is valid!", word));
            return;
        }
        Game.getCurrentRound().addGuess(word);
        String currWord = Game.getCurrentRound().getWord();
        if (word.equals(currWord)) {
            Game.points += currWord.length();
            NotifUtil.showSuccess("You won! Good job!");
            setButtonsDisabled(true);
        }
        guessWord.clear();
        display();
    }

    public void runSearchQuery(KeyEvent keyEvent) {
        String search = ((TextField) keyEvent.getSource()).getText();
        validWordList.getItems().clear();
        if (search.length() == 5) {
            validWordList.getItems().addAll(Arrays.stream(Words.words).filter(word -> word.matches(search.replaceAll("-", "."))).toArray(String[]::new));
        } else {
            validWordList.getItems().addAll(Arrays.stream(Words.words).filter(word -> word.contains(search)).toArray(String[]::new));
        }
//        System.out.printf("Search: %s\n", search);
    }

    public void runGuessKeyTyped(KeyEvent keyEvent) {
        TextField textField = (TextField) keyEvent.getSource();
        String search = textField.getText();
        textField.setStyle(String.format("-fx-text-fill: %s;", (Words.isValid(search) || search.isEmpty()) ? "green" : "red"));
    }

    @FXML
    private void runSetDifficulty(MouseEvent mouseEvent) {
        String name = ((Button) mouseEvent.getSource()).getText();
        Game.difficulty = Difficulty.fromString(name);
        mainPane.getTabs().remove(mainPane.getTabs().get(0));
        mainPane.getTabs().forEach(tab -> tab.setDisable(false));
        mainPane.getSelectionModel().select(0);
        int rowCount = Game.difficulty.getRowCount();
        if (rowCount == 5) return;
        for (int i = 0; i < 5 - rowCount; i++) {
            letterRows.getChildren().remove(letterRows.getChildren().size() - 1);
        }

    }

    public void runKeyPressed(KeyEvent keyEvent) {
        if (!keyEvent.getCode().equals(KeyCode.ENTER)) return;
        runTryGuess();
    }

    public void runPlayAgain() {
        Game.startNewRound();
        setButtonsDisabled(false);
        display();
    }

    private void setButtonsDisabled(boolean isGameOver) {
//        Game.roundHistory.forEach(round -> System.out.print(round.getGuesses() + ","));
        playAgain.setDisable(!isGameOver);
        playAgain.setVisible(isGameOver);
        actionsPane.setDisable(isGameOver);
        actionsPane.setVisible(!isGameOver);
    }
}