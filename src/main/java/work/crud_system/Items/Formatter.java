package work.crud_system.Items;

import work.crud_system.MainClasses.Tool;
import java.util.ArrayList;

public class Formatter implements Tool{
    public static String formatData(ArrayList<Person> rawData){
        String data = "";
        ArrayList<String> phones = new ArrayList<>();
        ArrayList<String> addresses = new ArrayList<>();

        for(Person person: rawData){
            data += "+) ID: " + person.getID() + ". \n";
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