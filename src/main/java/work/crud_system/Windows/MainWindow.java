package work.crud_system.Windows;

import work.crud_system.Process.DataBaseLinker;
import work.crud_system.Style.ButtonBase;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import java.sql.Connection;

import work.crud_system.MainClasses.Builder;
import work.crud_system.MainClasses.Window;
import work.crud_system.Process.*;

public class MainWindow extends Window implements Builder{
    // Gui y conexion
    private Pane mainRoot;
    private Connection link;

    // Ventanas de acciones
    private CreaterWindow createrWindow;
    private ReaderWindow readerWindow;
    private UpdaterWindow updaterWindow;
    private DeleterWindow deleterWindow;

    //Inicializar
    public MainWindow(){
        //Inicializar conexion a Base de Datos
        link = new DataBaseLinker().getLink();

        //Ventanas de acciones
        createrWindow = new CreaterWindow(getRoot(), link);
        readerWindow = new ReaderWindow(getRoot(), link);
        updaterWindow = new UpdaterWindow(getRoot(), link);
        deleterWindow = new DeleterWindow(getRoot(), link);

        //Crear y asignar objetos
        mainRoot = new Pane();
        mainRoot.getChildren().addAll(getRoot(), createrWindow.getRoot(), readerWindow.getRoot(), updaterWindow.getRoot(), deleterWindow.getRoot());

        showWindow();
        buildWindow(mainRoot);
    }

    //Construir ventana principal
    public void buildWindow(Pane mainRoot){
        //X y Y global
        int x = (1200 - 450) / 2;
        int y = (600 - 240) / 2;

        //Botones del CRUD
        Button createBTN = new ButtonBase(200, 80, x ,y).getComponent();
        createBTN.setText("Agregar");

        Button readBTN = new ButtonBase(200, 80, x + 250, y).getComponent();
        readBTN.setText("Consultar");

        Button updateBTN = new ButtonBase(200, 80, x, y + 120).getComponent();
        updateBTN.setText("Actualizar");

        Button deleteBTN = new ButtonBase(200, 80, x + 250, y + 120).getComponent();
        deleteBTN.setText("Eliminar");

        getRoot().getChildren().addAll(createBTN, readBTN, updateBTN, deleteBTN);
        getRoot().setPrefWidth(1200);
        getRoot().setPrefHeight(600);
        getRoot().setStyle("-fx-background-color: #bdbdbd;");

        //Eventos de ventanas
        createBTN.setOnAction(e -> {
            hideWindow();
            createrWindow.showWindow();
        });

        readBTN.setOnAction(e -> {
            hideWindow();
            readerWindow.loadData();
            readerWindow.showWindow();
        });

        updateBTN.setOnAction(e -> {
            hideWindow();
            updaterWindow.showWindow();
        });

        deleteBTN.setOnAction(e -> {
            hideWindow();
            deleterWindow.showWindow();
        });
    }

    //Regresar contenedor principal
    public Pane getMainRoot(){
        return mainRoot;
    }
}