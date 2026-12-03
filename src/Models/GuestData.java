package Models;

import java.util.ArrayList;

public class GuestData {

    // stores all guest records
    private static final ArrayList<Guest> guests = new ArrayList<>();

    // add a guest
    public static void addGuest(Guest guest) {
        guests.add(guest);
    }

    // get all guest records
    public static ArrayList<Guest> getGuests() {
        return guests;
    }
}