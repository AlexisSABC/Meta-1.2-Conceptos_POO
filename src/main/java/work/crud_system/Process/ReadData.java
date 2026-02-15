package work.crud_system.Process;

import work.crud_system.Items.Address;
import work.crud_system.Items.Person;
import work.crud_system.Items.Phone;

import java.sql.*;
import java.util.ArrayList;

public class ReadData {
    //Datos deconexion
    private Connection link;
    private ArrayList<Person> people;

    //Inicializar con coneccion
    public ReadData(Connection link){
        this.link = link;
        people = new ArrayList<>();
    }

    //Cargar datos de Base Telefonos
    private ArrayList<Phone> loadPhoneData(){
        ArrayList<Phone> phones = new ArrayList<>();

        String command = "SELECT * FROM Telefonos";
        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(command)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                int personalID = recovered.getInt("personalID");
                String number = recovered.getString("telefono");

                phones.add(new Phone(id, personalID, number));
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de Telefonos: " + e);
        }

        return phones;
    }

    //Cargar datos de Base Direcciones
    private ArrayList<Address> loadAddressesData(){
        ArrayList<Address> addresses = new ArrayList<>();

        String command = "SELECT * FROM Direcciones";
        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(command)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                String address = recovered.getString("direccion");
                addresses.add(new Address(id, address));
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de Direcciones: " + e);
        }

        return addresses;
    }

    //Cargar datos de Base Personas
    public ArrayList<Person> loadData(){
        //Telefonos y Direcciones
        ArrayList<Phone> phones = loadPhoneData();
        ArrayList<Address> addresses = loadAddressesData();
        people.clear();

        //Recuperar personas
        String command = "SELECT * FROM Personas";
        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(command)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                String name = recovered.getString("nombre");
                people.add(new Person(id, name));
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de Personas: " + e);
        }

        //Agregar telefonos a personas
        int personID = 0;
        for (Person person : people) {
            personID = person.getID();

            //Buscar telefonos
            for(int y = 0; y < phones.size(); y++) {
                if (phones.get(y).getPersonalID() == personID) {
                    person.addPhone(phones.get(y).getNumber());
                }
            }
        }

        //Agregar direcciones a personas
        String commandII = "SELECT * FROM RelacionDirecciones";
        try(Statement state = link.createStatement(); ResultSet recovered = state.executeQuery(commandII)){
            while(recovered.next()){
                int id = recovered.getInt("id");
                int personalID = recovered.getInt("personalID");
                int direccionID = recovered.getInt("direccionID");

                //Recorrer personas
                for(Person person: people){
                    if(person.getID() == personalID){
                        //Recorrer direcciones
                        for(Address address: addresses){
                            if(address.getID() == direccionID){
                                person.addAdresss(address.getAddressText());
                            }
                        }
                    }
                }
            }

        }catch(SQLException e){
            System.err.println("Error al cargar de RelacionDirecciones: " + e);
        }

        return people;
    }
}