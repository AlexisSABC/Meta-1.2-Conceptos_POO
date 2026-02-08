package work.crud_system;

import java.util.ArrayList;

public class Person {
    private int id;
    private String name;
    private ArrayList<String> addresses;
    private ArrayList<String> phones;

    //Construir
    public Person(int id, String name){
        this.id = id;
        this.name = name;

        addresses = new ArrayList<>();
        phones = new ArrayList<>();
    }

    //Setter
    public void addPhone(String phone){
        phones.add(phone);
    }

    public void addAdresss(String address){
        addresses.add(address);
    }

    //Getters
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public ArrayList<String> getAddress(){
        return addresses;
    }

    public ArrayList<String> getPhones(){
        return phones;
    }
}