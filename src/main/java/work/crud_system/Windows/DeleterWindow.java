package work.crud_system.Windows;

import work.crud_system.MainClasses.Builder;
import work.crud_system.MainClasses.Window;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import work.crud_system.MainClasses.*;
import work.crud_system.Process.DeleteData;
import work.crud_system.Style.ButtonBase;
import work.crud_system.Style.LabelBase;
import work.crud_system.Style.TextFieldBase;

import java.sql.Connection;

public class DeleterWindow extends Window implements Builder {
    // Accion de Base de Datos
    private DeleteData deleteAct;

    // Inicializar padre y ventana
    public DeleterWindow(Pane menuRoot, Connection link){
        super();
        deleteAct = new DeleteData(link);
        buildWindow(menuRoot);
    }

    // Generar toda la ventana
    public void buildWindow(Pane menuRoot){
        //Titulo
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getComponent();
        title.setText("Eliminar elemento");

        //Campo Nombre
        Label nameLB = new LabelBase(400, 60, (1200 - 400) / 2, 100).getComponent();
        nameLB.setText("ID de persona a eliminar:");

        TextField idField = new TextFieldBase(400, 40, (1200 - 400) / 2, 180).getComponent();
        idField.setPromptText("ID...");

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getComponent();
        acceptBTN.setText("Eliminar");
        acceptBTN.setDisable(true);

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getComponent();
        returnBTN.setText("Regresar");

        idField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        acceptBTN.setOnAction(e -> {
            //Eliminar
            deleteAct.deleteData(Integer.parseInt(idField.getText()));

            //Ocultar
            getRoot().setVisible(false);
            menuRoot.setVisible(true);
            idField.setText("");
        });

        returnBTN.setOnAction(e -> {
            getRoot().setVisible(false);
            menuRoot.setVisible(true);
            idField.setText("");
        });

        getRoot().getChildren().addAll(title, nameLB, idField);
        getRoot().getChildren().addAll(acceptBTN, returnBTN);

        getRoot().setPrefWidth(1200);
        getRoot().setPrefHeight(600);
        getRoot().setStyle("-fx-background-color: #bdbdbd;");
    }
}
