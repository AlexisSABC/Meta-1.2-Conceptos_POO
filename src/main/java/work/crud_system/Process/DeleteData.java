package work.crud_system.Process;

import java.sql.*;

public class DeleteData {
    //Datos deconexion
    private Connection link;

    //Inicializar con coneccion
    public DeleteData(Connection link){
        this.link = link;
    }

    //Borrar Datos
    public void deleteData(int id){
        //Eliminar Personas
        String deleteCommand = "DELETE FROM Personas WHERE id = ?";
        try (PreparedStatement pstmt = link.prepareStatement(deleteCommand)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException ex) {
            System.err.println("Error al eliminar: " + ex);
        }

        //Eliminar en Telefonos
        String deleteCommandII = "DELETE FROM Telefonos WHERE personalID = ?";
        try (PreparedStatement pstmt = link.prepareStatement(deleteCommandII)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException ex) {
            System.err.println("Error al eliminar: " + ex);
        }

        //Eliminar en Direcciones
        String deleteCommandIII = "DELETE FROM RelacionDirecciones WHERE personalID = ?";
        try (PreparedStatement pstmt = link.prepareStatement(deleteCommandIII)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException ex) {
            System.err.println("Error al eliminar: " + ex);
        }
    }
}