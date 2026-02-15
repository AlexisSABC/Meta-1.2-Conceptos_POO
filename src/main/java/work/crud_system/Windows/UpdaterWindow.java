package work.crud_system.Windows;

import work.crud_system.MainClasses.Builder;
import work.crud_system.MainClasses.Window;
import work.crud_system.Style.ButtonBase;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import work.crud_system.MainClasses.*;
import work.crud_system.Process.UpdateData;
import work.crud_system.Style.LabelBase;
import work.crud_system.Style.TextFieldBase;

import java.sql.Connection;
import java.util.ArrayList;

public class UpdaterWindow extends Window implements Builder {
    // Accion de Base de Datos
    private UpdateData updateAct;

    // Inicializar padre y ventana
    public UpdaterWindow(Pane menuRoot, Connection link){
        super();
        updateAct = new UpdateData(link);
        buildWindow(menuRoot);
    }

    // Generar toda la ventana
    public void buildWindow(Pane menuRoot){
        //Globales
        int x = 100;
        int y = 100;

        //Etiquetas
        Label title = new LabelBase(300, 60, (1200 - 300) / 2, 20).getComponent();
        title.setText("Modificar elemento");

        Label idLB = new LabelBase(180, 60, x, y).getComponent();
        idLB.setText("ID: ");
        idLB.setStyle("");

        Label nameLB = new LabelBase(180, 60, x, y + 60).getComponent();
        nameLB.setText("Nombre: ");
        nameLB.setStyle("");

        Label addressLB = new LabelBase(200, 60, x, y + 120).getComponent();
        addressLB.setText("N. de Direcciones:");
        addressLB.setStyle("");

        Label phoneAmountLB = new LabelBase(180, 60, x, y + 180).getComponent();
        phoneAmountLB.setText("N. de Telefonos: ");
        phoneAmountLB.setStyle("");

        //Campos de texto
        TextField idField = new TextFieldBase(180, 22, x + 120, y + 10).getComponent();
        idField.setPromptText("ID...");

        TextField nameField = new TextFieldBase(180, 22, x + 150, (y + 10) + 60).getComponent();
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
        Button acceptBTN = new ButtonBase(200, 60, (1200 - 440) / 2, 520).getComponent();
        acceptBTN.setText("Actualizar");
        acceptBTN.setDisable(true);

        Button returnBTN = new ButtonBase(200, 60, ((1200 - 440) / 2) + 220, 520).getComponent();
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
                getRoot().getChildren().remove(addressArray.get(i));
                getRoot().getChildren().remove(addressFieldArray.get(i));
            }
            addressArray.clear();
            addressFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 350, y + (i * 50)).getComponent();
                pLab.setText("Direccion " + (i + 1) + ": ");
                pLab.setStyle("");
                getRoot().getChildren().add(pLab);
                addressArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 510, (y + 12) + (i * 50)).getComponent();
                nField.setPromptText("Direccion...");
                getRoot().getChildren().add(nField);
                addressFieldArray.add(nField);
            }
        });

        phoneAmountBox.setOnAction(e -> {
            //Recuperar elemento
            int pAmount = phoneAmountBox.getValue();

            //Eliminar campos existentes
            for(int i = 0; i < phoneArray.size(); i++){
                getRoot().getChildren().remove(phoneArray.get(i));
                getRoot().getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();

            //Generar campos
            for(int i = 0; i < pAmount; i++){
                Label pLab = new LabelBase(180, 60, x + 700, y + (i * 50)).getComponent();
                pLab.setText("Telefono " + (i + 1) + ": ");
                pLab.setStyle("");
                getRoot().getChildren().add(pLab);
                phoneArray.add(pLab);

                TextField nField = new TextFieldBase(180, 22, x + 860, (y + 12) + (i * 50)).getComponent();
                nField.setPromptText("Numero...");
                getRoot().getChildren().add(nField);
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

            getRoot().setVisible(false);
            menuRoot.setVisible(true);

            //Reset de objetos
            idField.setText("");
            nameField.setText("");
            addressField.setValue(0);
            phoneAmountBox.setValue(0);

            for(int i = 0; i < addressArray.size(); i++){
                getRoot().getChildren().remove(addressArray.get(i));
                getRoot().getChildren().remove(addressFieldArray.get(i));
            }
            addressFieldArray.clear();
            addressArray.clear();

            for(int i = 0; i < phoneArray.size(); i++){
                getRoot().getChildren().remove(phoneArray.get(i));
                getRoot().getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        returnBTN.setOnAction(e -> {
            getRoot().setVisible(false);
            menuRoot.setVisible(true);

            //Reset de objetos
            idField.setText("");
            nameField.setText("");
            addressField.setValue(0);
            phoneAmountBox.setValue(0);

            for(int i = 0; i < addressArray.size(); i++){
                getRoot().getChildren().remove(addressArray.get(i));
                getRoot().getChildren().remove(addressFieldArray.get(i));
            }
            addressFieldArray.clear();
            addressArray.clear();

            for(int i = 0; i < phoneArray.size(); i++){
                getRoot().getChildren().remove(phoneArray.get(i));
                getRoot().getChildren().remove(phoneFieldArray.get(i));
            }
            phoneArray.clear();
            phoneFieldArray.clear();
        });

        getRoot().getChildren().addAll(title, idLB, nameLB, addressLB, phoneAmountLB);
        getRoot().getChildren().addAll(idField, nameField, addressField, phoneAmountBox);
        getRoot().getChildren().addAll(acceptBTN, returnBTN);

        getRoot().setPrefWidth(1200);
        getRoot().setPrefHeight(600);
        getRoot().setStyle("-fx-background-color: #bdbdbd;");
    }
}
