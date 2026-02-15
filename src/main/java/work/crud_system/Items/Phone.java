package work.crud_system.Items;

import work.crud_system.MainClasses.Item;

public class Phone implements Item<Integer>{
    private int id;
    private int personalID;
    private String number;

    //Construir
    public Phone(int id, int personalID, String number){
        this.id = id;
        this.personalID = personalID;
        this.number = number;
    }

    //Getters
    public Integer getID(){
        return id;
    }

    public int getPersonalID(){
        return personalID;
    }

    public String getNumber(){
        return number;
    }
}