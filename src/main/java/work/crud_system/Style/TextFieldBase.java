package work.crud_system.Style;

import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import work.crud_system.MainClasses.ComponentGetter;

public class TextFieldBase implements ComponentGetter<TextField>{
    //Objeto Button
    private TextField baseField;

    //Construir botones al crear la clase
    public TextFieldBase(int sizeX, int sizeY, int x, int y){
        buildButton(sizeX, sizeY, x, y);
    }

    //Construir Button
    private void buildButton(int sizeX, int sizeY, int x, int y){
        baseField = new TextField();
        baseField.setPrefHeight(sizeY);
        baseField.setPrefWidth(sizeX);
        baseField.setVisible(true);
        baseField.setLayoutX(x);
        baseField.setLayoutY(y);
        baseField.setFont(Font.font("Arial", FontWeight.BOLD, 22));
    }

    //Regresar Button
    public TextField getComponent(){
        return baseField;
    }
}