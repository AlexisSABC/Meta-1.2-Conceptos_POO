package work.crud_system.Windows;

import work.crud_system.MainClasses.Builder;
import work.crud_system.MainClasses.Window;
import work.crud_system.Style.ButtonBase;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import work.crud_system.Items.Formatter;
import work.crud_system.Items.Person;
import work.crud_system.MainClasses.*;
import work.crud_system.Process.ReadData;
import work.crud_system.Style.LabelBase;

import java.sql.Connection;
import java.util.ArrayList;

public class ReaderWindow extends Window implements Builder {
    // Accion de Base de Datos
    private ReadData readAct;

    // Campo de texto global
    private TextArea dataArea;

    // Inicializar padre y ventana
    public ReaderWindow(Pane menuRoot, Connection link){
        super();
        readAct = new ReadData(link);
        dataArea = new TextArea();
        buildWindow(menuRoot);
    }

    // Generar toda la ventana
    public void buildWindow(Pane menuRoot){
        //Titulo
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getComponent();
        title.setText("Consultar");

        //Campo de texto
        dataArea.setEditable(false);
        dataArea.setLayoutX(50);
        dataArea.setLayoutY(100);
        dataArea.setPrefWidth(1100);
        dataArea.setPrefHeight(400);
        dataArea.setStyle("-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-font-family: 'Arial';");

        //Regresar
        Button returnBTN = new ButtonBase(400, 60, (1200 - 400) / 2, 520).getComponent();
        returnBTN.setText("Regresar");

        returnBTN.setOnAction(e -> {
            getRoot().setVisible(false);
            menuRoot.setVisible(true);
        });

        getRoot().getChildren().addAll(title, dataArea, returnBTN);

        getRoot().setPrefWidth(1200);
        getRoot().setPrefHeight(600);
        getRoot().setStyle("-fx-background-color: #bdbdbd;");
    }

    // Cargar y formatear datos
    public void loadData(){
        //Cargar y formatear datos
        ArrayList<Person> peopleData = readAct.loadData();
        dataArea.setText(Formatter.formatData(peopleData));
    }
}
