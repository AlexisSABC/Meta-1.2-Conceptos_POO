package work.crud_system.Process;

import work.crud_system.Items.Address;

import java.sql.*;
import java.util.ArrayList;

public class UpdateData {
    //Datos deconexion
    private Connection link;

    //Inicializar con coneccion
    public UpdateData(Connection link){
        this.link = link;
    }

    //Actualizar Datos
    public void updateData(int id, String name, ArrayList<String> addresses, ArrayList<String> phones){
        //Eliminar telefonos antiguos del ID
        String deleteCommand = "DELETE FROM Telefonos WHERE personalID = ?";
        int existID = -1;

        try (PreparedStatement pstmt = link.prepareStatement(deleteCommand)) {
            pstmt.setInt(1, id);
            existID = pstmt.executeUpdate();

        } catch (SQLException ex) {
            System.err.println("Error al eliminar: " + ex);
        }

        if(existID != 0){
            //Actualizar Base de Datos Personas
            String sqlUpdater = "UPDATE Personas SET nombre = ? WHERE id = ?";

            try (PreparedStatement pstmt = link.prepareStatement(sqlUpdater)) {
                pstmt.setString(1, name);
                pstmt.setInt(2, id);
                pstmt.executeUpdate();

            } catch (SQLException ex) {
                System.err.println("Error al actualizar en Personas: " + ex);
            }

            //Actualizar Base de Datos Telefonos
            String sqlInsert = "INSERT INTO Telefonos (personalID, telefono) VALUES (?, ?)";
            try(PreparedStatement sts = link.prepareStatement(sqlInsert)){
                for(int i = 0; i < phones.size(); i++){
                    sts.setInt(1, id);
                    sts.setString(2, phones.get(i));
                    sts.executeUpdate();
                }

            }catch(Exception ex){
                System.err.println("Error al insertar en Telefonos: " + ex);
            }

            //Eliminar Relaciones de id
            String deleteCommandII = "DELETE FROM RelacionDirecciones WHERE personalID = ?";
            try (PreparedStatement pstmt = link.prepareStatement(deleteCommandII)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();

            } catch (SQLException ex) {
                System.err.println("Error al eliminar en RelacionDirecciones: " + ex);
            }

            //Recuperar Direcciones
            ArrayList<Address> recoveredAddresses = new ArrayList<>();
            String sqlRecover = "SELECT * FROM Direcciones";

            try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(sqlRecover)){
                while(recovered.next()){
                    int idAddress = recovered.getInt("id");
                    String addressText = recovered.getString("direccion");
                    recoveredAddresses.add(new Address(idAddress, addressText));
                }

            }catch(SQLException e){
                System.err.println("Error al cargar de Direcciones: " + e);
            }

            //Asignar y/o agregar direcciones
            String sqlInsert3 = "INSERT INTO Direcciones (direccion) VALUES (?)";
            String sqlInsert4 = "INSERT INTO RelacionDirecciones (personalID, direccionID) VALUES (?, ?)";

            int regAddressAmount = 0;
            for(Address recovAdress: recoveredAddresses){
                regAddressAmount++;
            }

            int countedRegAdresses = 0;
            int addressIDGenerated = 0;
            for(String textAddress: addresses){
                countedRegAdresses = 0;

                for(Address recovAdress: recoveredAddresses){
                    //Agregar relacion
                    if(recovAdress.getAddressText().equals(textAddress)){
                        try(PreparedStatement sts = link.prepareStatement(sqlInsert4)){
                            sts.setInt(1, id);
                            sts.setInt(2, recovAdress.getID());
                            sts.executeUpdate();

                        }catch(Exception ex){
                            System.err.println("Error al insertar en Relacion de Direcciones: " + ex);
                        }
                        break;
                    }else{
                        countedRegAdresses++;
                    }
                }

                //Agregar direccion y relacion
                if(countedRegAdresses == regAddressAmount){
                    //Agregar direccion
                    try(PreparedStatement sts = link.prepareStatement(sqlInsert3, Statement.RETURN_GENERATED_KEYS)){
                        sts.setString(1, textAddress);
                        sts.executeUpdate();

                        ResultSet idGen = sts.getGeneratedKeys();
                        if(idGen.next()){
                            addressIDGenerated = idGen.getInt(1);
                        }

                    }catch(Exception ex){
                        System.err.println("Error al insertar en Direcciones: " + ex);
                    }

                    //Agregar relacion
                    try(PreparedStatement sts = link.prepareStatement(sqlInsert4)){
                        sts.setInt(1, id);
                        sts.setInt(2, addressIDGenerated);
                        sts.executeUpdate();

                    }catch(Exception ex){
                        System.err.println("Error al insertar en Relacion de Direcciones: " + ex);
                    }
                }
            }
        }
    }
}