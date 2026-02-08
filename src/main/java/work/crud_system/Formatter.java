package work.crud_system;

import java.util.ArrayList;

public class Formatter {
    public static String formatData(ArrayList<Person> rawData){
        String data = "";
        ArrayList<String> phones = new ArrayList<>();
        ArrayList<String> addresses = new ArrayList<>();

        for(Person person: rawData){
            data += "+) ID: " + person.getId() + ". \n";
            data += "\t -) Nombre: " + person.getName() + ". \n";

            data += "\t -) Dirección(es): " + "\n";
            addresses = person.getAddress();
            for(String address: addresses){
                data += "\t\t" + address + "\n";
            }

            data += "\t -) Telefono(s): \n";
            phones = person.getPhones();
            for(String phone: phones){
                data += "\t\t" + phone + "\n";
            }

            data += "\n";
        }

        return data;
    }
}