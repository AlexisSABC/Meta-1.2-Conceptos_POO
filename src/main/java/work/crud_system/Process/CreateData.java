package work.crud_system.Process;

import work.crud_system.Items.Address;

import java.sql.*;
import java.util.ArrayList;

public class CreateData {
    //Datos de conexion
    private Connection link;

    //Inicializar con coneccion
    public CreateData(Connection link){
        this.link = link;
    }

    //Agregar datos
    public void addData(String name, ArrayList<String> addresses, ArrayList<String> phones){
        //ID de persona guardada
        int personID = -1;

        //Agregar en Personas
        String sqlInsert1 = "INSERT INTO Personas (nombre) VALUES (?)";
        try(PreparedStatement sts = link.prepareStatement(sqlInsert1, Statement.RETURN_GENERATED_KEYS)){
            sts.setString(1, name);
            sts.executeUpdate();

            ResultSet idGen = sts.getGeneratedKeys();
            if(idGen.next()){
                int generated = idGen.getInt(1);
                personID = generated;
            }

        }catch(Exception ex){
            System.err.println("Error al insertar en Personas: " + ex);
        }

        //Agregar en Telefonos
        String sqlInsert2 = "INSERT INTO Telefonos (personalID, telefono) VALUES (?, ?)";
        try(PreparedStatement sts = link.prepareStatement(sqlInsert2)){
            for(int i = 0; i < phones.size(); i++){
                sts.setInt(1, personID);
                sts.setString(2, phones.get(i));
                sts.executeUpdate();
            }

        }catch(Exception ex){
            System.err.println("Error al insertar en Telefonos: " + ex);
        }

        //Recuperar en Direcciones
        ArrayList<Address> recoveredAddresses = new ArrayList<>();
        String sqlRecover = "SELECT * FROM Direcciones";

        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(sqlRecover)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                String addressText = recovered.getString("direccion");
                recoveredAddresses.add(new Address(id, addressText));
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de Direcciones: " + e);
        }

        //Asignar y/o agregar Direcciones
        String sqlInsert3 = "INSERT INTO Direcciones (direccion) VALUES (?)";
        String sqlInsert4 = "INSERT INTO RelacionDirecciones (personalID, direccionID) VALUES (?, ?)";

        int regAddressAmount = recoveredAddresses.size();
        int countedRegAdresses = 0;
        int addressIDGenerated = 0;

        for(String textAddress: addresses){
            countedRegAdresses = 0;

            for(Address recovAdress: recoveredAddresses){
                //Agregar relacion
                if(recovAdress.getAddressText().equals(textAddress)){
                    try(PreparedStatement sts = link.prepareStatement(sqlInsert4)){
                        sts.setInt(1, personID);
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
                    sts.setInt(1, personID);
                    sts.setInt(2, addressIDGenerated);
                    sts.executeUpdate();

                }catch(Exception ex){
                    System.err.println("Error al insertar en Relacion de Direcciones: " + ex);
                }
            }
        }
    }
}