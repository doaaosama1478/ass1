/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculater.history;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author hp
 */
public class CalculaterHistory extends Application {
    TextField txt1 = new TextField();
    TextField txt2 = new TextField();

    Label result = new Label("Result:");

    Label historylabel = new Label();

    ArrayList<String> history = new ArrayList<>();

    @Override
    public void start(Stage stage) {
         // Labels
        Label l1 = new Label("Number 1:");
        Label l2 = new Label("Number 2:");

        // Buttons
        Button plus = new Button("+");
        Button minus = new Button("-");
        Button multiply = new Button("*");
        Button divide = new Button("/");

        Button clear = new Button("Clear");
        Button historyBtn = new Button("History");

        // Button sizes
        plus.setPrefWidth(60);
        minus.setPrefWidth(60);
        multiply.setPrefWidth(60);
        divide.setPrefWidth(60);

        clear.setPrefWidth(100);
        historyBtn.setPrefWidth(100);
        

        // Top section
        GridPane topPane = new GridPane();

        topPane.setHgap(10);
        topPane.setVgap(10);

        topPane.add(l1, 0, 0);
        topPane.add(txt1, 1, 0);

        topPane.add(l2, 0, 1);
        topPane.add(txt2, 1, 1);

        topPane.setAlignment(Pos.CENTER);
        
        // Operations buttons
        HBox operations = new HBox(10);

        operations.getChildren().addAll(
                plus,
                minus,
                multiply,
                divide
        );

        operations.setAlignment(Pos.CENTER);

        // Bottom buttons
        HBox bottomButtons = new HBox(10);

        bottomButtons.getChildren().addAll(
                clear,
                historyBtn
        );

        bottomButtons.setAlignment(Pos.CENTER);
        
        // Center layout
        VBox centerPane = new VBox(15);

        centerPane.getChildren().addAll(
                operations,
                result,
                bottomButtons,
                historylabel
        );

        centerPane.setAlignment(Pos.CENTER);

        // BorderPane
        BorderPane root = new BorderPane();

        root.setTop(topPane);
        root.setCenter(centerPane);

        BorderPane.setMargin(topPane, new Insets(20));
        BorderPane.setMargin(centerPane, new Insets(10));
        
        // Actions
        plus.setOnAction(e -> calculate("+"));

        minus.setOnAction(e -> calculate("-"));

        multiply.setOnAction(e -> calculate("*"));

        divide.setOnAction(e -> calculate("/"));

        clear.setOnAction(e -> {

            txt1.clear();
            txt2.clear();

            result.setText("Result:");
        });
        try {

        PrintWriter clearFile = new PrintWriter("history.txt");

          clearFile.close();

        } catch(Exception e){
    
        }
         
        historyBtn.setOnAction(e -> {

            try {

        BufferedReader reader = new BufferedReader(
                new FileReader("history.txt")
        );

        String line;

        String allHistory = "";

          while((line = reader.readLine()) != null){

            allHistory += line + "\n";
        }

          historylabel.setText(allHistory);

          reader.close();

         } catch(IOException ex){

          historylabel.setText("No History Found");
         }
        });
        
        Scene scene = new Scene(root, 400, 450);

        stage.setTitle("JavaFX Calculator With History");

        stage.setScene(scene);

        stage.show();
    }
    // Calculate method
    public void calculate(String op){

        try{

            double n1 = Double.parseDouble(txt1.getText());
            double n2 = Double.parseDouble(txt2.getText());

            double res = 0;

            switch(op){

                case "+":
                    res = n1 + n2;
                    break;

                case "-":
                    res = n1 - n2;
                    break;

                case "*":
                    res = n1 * n2;
                    break;

                case "/":

                    if(n2 == 0){

                        result.setText("Result: Cannot divide by zero");

                        return;
                    }

                    res = n1 / n2;
                    break;
            }

            result.setText("Result: " + res);
            try {

         FileWriter writer = new FileWriter("history.txt", true);

             writer.write(n1 + " " + op + " " + n2 + " = " + res + "\n");

                 writer.close();

            } catch(IOException e){

    result.setText("Error saving history");
}

        }catch(Exception e){

            result.setText("Result: Invalid Input");
        }
    }
    public static void main(String[] args) {

        launch(args);
    }



         
    }

 