package work.crud_system;

public class Address {
    private int addressID;
    private String addressText;

    public Address(int addressID, String addressText){
        this.addressID = addressID;
        this.addressText = addressText;
    }

    //Getters
    public int getAddressID(){
        return addressID;
    }

    public String getAddressText(){
        return addressText;
    }
}