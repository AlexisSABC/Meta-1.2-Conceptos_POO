package work.crud_system;

import javafx.scene.control.*;
import javafx.scene.layout.Pane;

import java.sql.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class DataBaseWindow {
    //Ventana principal
    private Pane root;

    //Diversas ventanas
    private Pane menuWindow;
    private Pane createWindow;
    private Pane readWindow;
    private Pane updateWindow;
    private Pane deleteWindow;

    //Datos de conexion a Base de Datos
    private static final String URL = "jdbc:mariadb://localhost:3306/userBook";
    private static final String USER = "userBookII";
    private static final String PASSWORD = "passAB2";
    private Connection link;

    //Acciones de Base de Datos
    private CreateData createAct;
    private ReadData readAct;
    private UpdateData updateAct;
    private DeleteData deleteAct;
    private TextArea dataArea;

    //Inicializar
    public DataBaseWindow(){
        //Inicializar conexion a Base de Datos
        try{
            Class.forName("org.mariadb.jdbc.Driver");
            link = DriverManager.getConnection(URL, USER, PASSWORD);

        }catch(Exception e){
            System.err.println("DataBase error: " + e);
        }

        //Objetos de acciones
        createAct = new CreateData(link);
        readAct = new ReadData(link);
        updateAct = new UpdateData(link);
        deleteAct = new DeleteData(link);

        //Crear objetos
        root = new Pane();
        dataArea = new TextArea();
        menuWindow = new Pane();
        createWindow = new Pane();
        readWindow = new Pane();
        updateWindow = new Pane();
        deleteWindow = new Pane();

        //Agregar a Pane root
        root.getChildren().addAll(menuWindow, createWindow, readWindow, updateWindow, deleteWindow);

        //Visibilidad de ventanas
        menuWindow.setVisible(true);
        createWindow.setVisible(false);
        readWindow.setVisible(false);
        updateWindow.setVisible(false);
        deleteWindow.setVisible(false);

        //Crear menus
        buildMainWindow();
        buildCreateWindow();
        buildReadWindow();
        buildUpdateWindow();
        buildDeleteWindow();
    }

    //Construir ventana principal
    private void buildMainWindow(){
        //X y Y global
        int x = (1200 - 450) / 2;
        int y = (600 - 240) / 2;

        //Botones del CRUD
        Button createBTN = new ButtonBase(200, 80, x ,y).getButton();
        createBTN.setText("Agregar");

        Button readBTN = new ButtonBase(200, 80, x + 250, y).getButton();
        readBTN.setText("Consultar");

        Button updateBTN = new ButtonBase(200, 80, x, y + 120).getButton();
        updateBTN.setText("Actualizar");

        Button deleteBTN = new ButtonBase(200, 80, x + 250, y + 120).getButton();
        deleteBTN.setText("Eliminar");

        menuWindow.getChildren().addAll(createBTN, readBTN, updateBTN, deleteBTN);
        menuWindow.setPrefWidth(1200);
        menuWindow.setPrefHeight(600);
        menuWindow.setStyle("-fx-background-color: #bdbdbd;");

        //Eventos de ventanas
        createBTN.setOnAction(e -> {
            menuWindow.setVisible(false);
            createWindow.setVisible(true);
        });

        readBTN.setOnAction(e -> {
            //Cargar y formatear datos
            ArrayList<Person> peopleData = readAct.loadData();
            dataArea.setText(Formatter.formatData(peopleData));

            //Ocultar
            menuWindow.setVisible(false);
            readWindow.setVisible(true);
        });

        updateBTN.setOnAction(e -> {
            menuWindow.setVisible(false);
            updateWindow.setVisible(true);
        });

        deleteBTN.setOnAction(e -> {
            menuWindow.setVisible(false);
            deleteWindow.setVisible(true);
        });
    }

    //Construir ventana CREATE
    private void buildCreateWindow(){
        //Globales
        int x = 100;
        int y = 100;

        //Etiquetas
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Agregar elemento");

        Label nameLB = new LabelBase(180, 60, x, y).getLabel();
        nameLB.setText("Nombre: ");
        nameLB.setStyle("");

        Label addressLB = new LabelBase(200, 60, x, y + 60).getLabel();
        addressLB.setText("N. de Direcciones:");
        addressLB.setStyle("");

        Label phoneAmountLB = new LabelBase(180, 60, x, y + 120).getLabel();
        phoneAmountLB.setText("N. de Telefonos: ");
        phoneAmountLB.setStyle("");

        //Dinamicos
        TextField nameField = new TextFieldBase(180, 22, x + 150, y + 10).getField();
        nameField.setPromptText("Nombre...");

        ComboBox<Integer> addressField = new ComboBox<>();
        addressField.setPrefWidth(100);
        addressField.setPrefHeight(30);
        addressField.setLayoutX(x + 200);
        addressField.setLayoutY((y + 10) + 65);
        addressField.getItems().addAll(
                0,
                1,
                2,
                3,
                4,
                5
        );
        addressField.setValue(0);

        ComboBox<Integer> phoneAmountBox = new ComboBox<>();
        phoneAmountBox.setPrefWidth(100);
        phoneAmountBox.setPrefHeight(30);
        phoneAmountBox.setLayoutX(x + 180);
        phoneAmountBox.setLayoutY((y + 10) + 125);
        phoneAmountBox.getItems().addAll(
                0,
                1,
                2,
                3,
                4,
                5
        );
        phoneAmountBox.setValue(0);

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getButton();
        acceptBTN.setText("Guardar");

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getButton();
        returnBTN.setText("Regresar");

        //Eventos
        acceptBTN.setDisable(true);
        ArrayList<Label> addressArray = new ArrayList<>();
        ArrayList<TextField> addressFieldArray = new ArrayList<>();

        ArrayList<Label> phoneArray = new ArrayList<>();
        ArrayList<TextField> phoneFieldArray = new ArrayList<>();

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(nameField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        addressField.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = addressField.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < addressArray.size(); i++){
                createWindow.getChildren().remove(addressArray.get(i));
                createWindow.getChildren().remove(addressFieldArray.get(i));
            }
            addressArray.clear();
            addressFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 350, y + (i * 50)).getLabel();
                pLab.setText("Direccion " + (i + 1) + ": ");
                pLab.setStyle("");
                createWindow.getChildren().add(pLab);
                addressArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 510, (y + 12) + (i * 50)).getField();
                nField.setPromptText("Direccion...");
                createWindow.getChildren().add(nField);
                addressFieldArray.add(nField);
            }
        });

        phoneAmountBox.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = phoneAmountBox.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 700, y + (i * 50)).getLabel();
                pLab.setText("Telefono " + (i + 1) + ": ");
                pLab.setStyle("");
                createWindow.getChildren().add(pLab);
                phoneArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 860, (y + 12) + (i * 50)).getField();
                nField.setPromptText("Numero...");
                createWindow.getChildren().add(nField);
                phoneFieldArray.add(nField);
            }
        });

        acceptBTN.setOnAction(e -> {
            //Guardar en Base de Datos
            ArrayList<String> addresses = new ArrayList<>();
            ArrayList<String> phones = new ArrayList<>();

            for(TextField field: addressFieldArray){
                addresses.add(field.getText());
            }

            for(TextField field: phoneFieldArray){
                phones.add(field.getText());
            }

            createAct.addData(nameField.getText(), addresses, phones);

            //Reset de objetos
            createWindow.setVisible(false);
            menuWindow.setVisible(true);
            nameField.setText("");
            addressField.setValue(0);
            phoneAmountBox.setValue(0);

            for(int i = 0; i < addressArray.size(); i++){
                createWindow.getChildren().remove(addressArray.get(i));
                createWindow.getChildren().remove(addressFieldArray.get(i));
            }
            addressArray.clear();
            addressFieldArray.clear();

            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        returnBTN.setOnAction(e -> {
            createWindow.setVisible(false);
            menuWindow.setVisible(true);
            nameField.setText("");
            addressField.setValue(0);
            phoneAmountBox.setValue(0);

            for(int i = 0; i < addressArray.size(); i++){
                createWindow.getChildren().remove(addressArray.get(i));
                createWindow.getChildren().remove(addressFieldArray.get(i));
            }
            addressFieldArray.clear();
            addressArray.clear();

            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        createWindow.getChildren().addAll(title, nameLB, addressLB, phoneAmountLB);
        createWindow.getChildren().addAll(nameField, addressField, phoneAmountBox);
        createWindow.getChildren().addAll(acceptBTN, returnBTN);

        createWindow.setPrefWidth(1200);
        createWindow.setPrefHeight(600);
        createWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Construir ventana READ
    private void buildReadWindow(){
        //Titulo
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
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
        Button returnBTN = new ButtonBase(400, 60, (1200 - 400) / 2, 520).getButton();
        returnBTN.setText("Regresar");

        returnBTN.setOnAction(e -> {
            readWindow.setVisible(false);
            menuWindow.setVisible(true);
        });

        readWindow.getChildren().addAll(title, dataArea, returnBTN);

        readWindow.setPrefWidth(1200);
        readWindow.setPrefHeight(600);
        readWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Construir ventana UPDATE
    private void buildUpdateWindow(){
        //Globales
        int x = 100;
        int y = 100;

        //Etiquetas
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Modificar elemento");

        Label idLB = new LabelBase(180, 60, x, y).getLabel();
        idLB.setText("ID: ");
        idLB.setStyle("");

        Label nameLB = new LabelBase(180, 60, x, y + 60).getLabel();
        nameLB.setText("Nombre: ");
        nameLB.setStyle("");

        Label addressLB = new LabelBase(200, 60, x, y + 120).getLabel();
        addressLB.setText("N. de Direcciones:");
        addressLB.setStyle("");

        Label phoneAmountLB = new LabelBase(180, 60, x, y + 180).getLabel();
        phoneAmountLB.setText("N. de Telefonos: ");
        phoneAmountLB.setStyle("");

        //Campos de texto
        TextField idField = new TextFieldBase(180, 22, x + 120, y + 10).getField();
        idField.setPromptText("ID...");

        TextField nameField = new TextFieldBase(180, 22, x + 150, (y + 10) + 60).getField();
        nameField.setPromptText("Nombre...");

        ComboBox<Integer> addressField = new ComboBox<>();
        addressField.setPrefWidth(100);
        addressField.setPrefHeight(30);
        addressField.setLayoutX(x + 200);
        addressField.setLayoutY((y + 10) + 120);
        addressField.getItems().addAll(
                0,
                1,
                2,
                3,
                4,
                5
        );
        addressField.setValue(0);

        ComboBox<Integer> phoneAmountBox = new ComboBox<>();
        phoneAmountBox.setPrefWidth(100);
        phoneAmountBox.setPrefHeight(30);
        phoneAmountBox.setLayoutX(x + 180);
        phoneAmountBox.setLayoutY((y + 10) + 185);
        phoneAmountBox.getItems().addAll(
                0,
                1,
                2,
                3,
                4,
                5
        );
        phoneAmountBox.setValue(0);

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getButton();
        acceptBTN.setText("Actualizar");
        acceptBTN.setDisable(true);

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getButton();
        returnBTN.setText("Regresar");

        //Eventos
        ArrayList<Label> addressArray = new ArrayList<>();
        ArrayList<TextField> addressFieldArray = new ArrayList<>();

        ArrayList<Label> phoneArray = new ArrayList<>();
        ArrayList<TextField> phoneFieldArray = new ArrayList<>();

        idField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty() || nameField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(idField.getText().isEmpty() || nameField.getText().isEmpty()){
                acceptBTN.setDisable(true);
            }else{
                acceptBTN.setDisable(false);
            }
        });

        addressField.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = addressField.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < addressArray.size(); i++){
                updateWindow.getChildren().remove(addressArray.get(i));
                updateWindow.getChildren().remove(addressFieldArray.get(i));
            }
            addressArray.clear();
            addressFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 350, y + (i * 50)).getLabel();
                pLab.setText("Direccion " + (i + 1) + ": ");
                pLab.setStyle("");
                updateWindow.getChildren().add(pLab);
                addressArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 510, (y + 12) + (i * 50)).getField();
                nField.setPromptText("Direccion...");
                updateWindow.getChildren().add(nField);
                addressFieldArray.add(nField);
            }
        });

        phoneAmountBox.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = phoneAmountBox.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < phoneArray.size(); i++){
                updateWindow.getChildren().remove(phoneArray.get(i));
                updateWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 700, y + (i * 50)).getLabel();
                pLab.setText("Telefono " + (i + 1) + ": ");
                pLab.setStyle("");
                updateWindow.getChildren().add(pLab);
                phoneArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 860, (y + 12) + (i * 50)).getField();
                nField.setPromptText("Numero...");
                updateWindow.getChildren().add(nField);
                phoneFieldArray.add(nField);
            }
        });

        acceptBTN.setOnAction(e -> {
            //Guardar en Base de Datos
            ArrayList<String> addresses = new ArrayList<>();
            ArrayList<String> phones = new ArrayList<>();

            for(TextField field: addressFieldArray){
                addresses.add(field.getText());
            }

            for(TextField field: phoneFieldArray){
                phones.add(field.getText());
            }

            updateAct.updateData(Integer.parseInt(idField.getText()), nameField.getText(), addresses, phones);

            updateWindow.setVisible(false);
            menuWindow.setVisible(true);

            //Reset de objetos
            idField.setText("");
            nameField.setText("");
            addressField.setValue(0);
            phoneAmountBox.setValue(0);

            for(int i = 0; i < addressArray.size(); i++){
                createWindow.getChildren().remove(addressArray.get(i));
                createWindow.getChildren().remove(addressFieldArray.get(i));
            }
            addressFieldArray.clear();
            addressArray.clear();

            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        returnBTN.setOnAction(e -> {
            updateWindow.setVisible(false);
            menuWindow.setVisible(true);

            //Reset de objetos
            idField.setText("");
            nameField.setText("");
            addressField.setValue(0);
            phoneAmountBox.setValue(0);

            for(int i = 0; i < addressArray.size(); i++){
                createWindow.getChildren().remove(addressArray.get(i));
                createWindow.getChildren().remove(addressFieldArray.get(i));
            }
            addressFieldArray.clear();
            addressArray.clear();

            for(int i = 0; i < phoneArray.size(); i++){
                createWindow.getChildren().remove(phoneArray.get(i));
                createWindow.getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        updateWindow.getChildren().addAll(title, idLB, nameLB, addressLB, phoneAmountLB);
        updateWindow.getChildren().addAll(idField, nameField, addressField, phoneAmountBox);
        updateWindow.getChildren().addAll(acceptBTN, returnBTN);

        updateWindow.setPrefWidth(1200);
        updateWindow.setPrefHeight(600);
        updateWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Construir ventana DELETE
    private void buildDeleteWindow(){
        //Titulo
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getLabel();
        title.setText("Eliminar elemento");

        //Campo Nombre
        Label nameLB = new LabelBase(400, 60, (1200 - 400) / 2, 100).getLabel();
        nameLB.setText("ID de persona a eliminar:");

        TextField idField = new TextFieldBase(400, 40, (1200 - 400) / 2, 180).getField();
        idField.setPromptText("ID...");

        //Guardar y cancelar
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getButton();
        acceptBTN.setText("Eliminar");
        acceptBTN.setDisable(true);

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getButton();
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
            deleteWindow.setVisible(false);
            menuWindow.setVisible(true);
            idField.setText("");
        });

        returnBTN.setOnAction(e -> {
            deleteWindow.setVisible(false);
            menuWindow.setVisible(true);
            idField.setText("");
        });

        deleteWindow.getChildren().addAll(title, nameLB, idField);
        deleteWindow.getChildren().addAll(acceptBTN, returnBTN);

        deleteWindow.setPrefWidth(1200);
        deleteWindow.setPrefHeight(600);
        deleteWindow.setStyle("-fx-background-color: #bdbdbd;");
    }

    //Regresar Pane
    public Pane getRoot(){
        return root;
    }
}