import java.util.ArrayList;



public class AddressBook {


    private ArrayList<BuddyInfo> buddies = new ArrayList<>();

    public void addBuddy(BuddyInfo buddy) {
        if (buddy != null) {
            buddies.add(buddy);
            System.out.println("Adding buddy: " + buddy.getName());
        }
    }

    public int getSize() { return buddies.size(); }

    public static void main(String[] args) {
        AddressBook addressBook = new AddressBook();

        BuddyInfo buddy = new BuddyInfo("Tom", "Carleton", "6131234567");

        addressBook.addBuddy(buddy);
        System.out.println("Buddy added!");

        System.out.println("Test branch1");
    }
}

class BuddyInfo {
    private String name, address, phoneNumber;
    public BuddyInfo(String name, String address, String phoneNumber) {
        this.name = name; this.address = address; this.phoneNumber = phoneNumber;
    }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
}

