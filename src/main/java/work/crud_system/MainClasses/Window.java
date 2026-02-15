package work.crud_system.MainClasses;

import javafx.scene.layout.Pane;

public class Window {
    // Contenedor
    private Pane root;

    // Inicializar contenedor
    public Window(){
        root = new Pane();
        root.setVisible(false);
    }

    // Mostrar contenedor
    public void showWindow(){
        root.setVisible(true);
    }

    // Ocultar contenedor
    public void hideWindow(){
        root.setVisible(false);
    }

    // Devolver contenedor
    public Pane getRoot(){
        return root;
    }
}