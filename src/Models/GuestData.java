
package Models;

import java.util.ArrayList;
import java.time.LocalDate;

public class GuestData {

    // Stores guest records loaded from the file
    private static final ArrayList<Guest> guests = new ArrayList<>();

    // Load existing records when GuestData is first accessed
    static {
        guests.addAll(FileManager.loadGuests());
    }

    // Add a guest and save it to the file
    public static boolean addGuest(Guest guest) {

        if (FileManager.saveGuest(guest)) {
            guests.add(guest);
            return true;
        }

        return false;
    }

    // Get all guest records
    public static ArrayList<Guest> getGuests() {
        return guests;
    }

    // Get total guest entries for today
    public static int getTotalGuestsToday() {

        int total = 0;

        for (Guest guest : guests) {
            if (guest.getDate().equals(LocalDate.now())) {
                total++;
            }
        }

        return total;
    }
}
