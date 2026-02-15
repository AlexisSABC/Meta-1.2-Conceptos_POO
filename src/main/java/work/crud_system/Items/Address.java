package work.crud_system.Items;

import work.crud_system.MainClasses.Item;

public class Address implements Item<Integer>{
    private int addressID;
    private String addressText;

    public Address(int addressID, String addressText){
        this.addressID = addressID;
        this.addressText = addressText;
    }

    //Getters
    public Integer getID(){
        return addressID;
    }

    public String getAddressText(){
        return addressText;
    }
}