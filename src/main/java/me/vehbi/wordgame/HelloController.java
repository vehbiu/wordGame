package me.vehbi.wordgame;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class HelloController {
    public Pane letterRows;
    private final ArrayList<ArrayList<Group>> letterBoxes = new ArrayList<>();
    public TextField guessWord;

    @FXML
    private void initialize() {
        AtomicInteger row = new AtomicInteger();
        letterRows.getChildren().forEach(pane -> {
            Pane item = (Pane) pane;
            AtomicInteger col = new AtomicInteger();
            System.out.println("Row: " + row.getAndIncrement());

            letterBoxes.add(new ArrayList<>() {{
                item.getChildren().forEach(charBox -> {
                    add((Group) charBox);
                });
            }});
            item.getChildren().forEach(charBox -> {
                System.out.println(charBox);
                System.out.println("Col: " + col.getAndIncrement());
                Group charGroup = (Group) charBox;
                Text textArea = (Text) charGroup.getChildren().get(1);
                String randomChar = String.valueOf((char) (Math.random() * 26 + 'a'));
                textArea.setText(randomChar);
            });
        });
        System.out.println(letterBoxes);
    }

    public void runTryGuess(MouseEvent mouseEvent) {
        String word = guessWord.getText();
        if (word.length() != 5) return;
        AtomicInteger curr = new AtomicInteger();
        letterBoxes.get(0).forEach(group -> {
            Text letterBox = (Text) ((Group)group).getChildren().get(1);
            letterBox.setText(word.split("")[curr.get()]);
            curr.getAndIncrement();

        });
    }
}