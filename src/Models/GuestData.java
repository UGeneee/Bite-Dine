package Models;

import java.util.ArrayList;
import java.time.LocalDate;

public class GuestData {

    // stores all guest records
    private static final ArrayList<Guest> guests = new ArrayList<>();

    // stores today's date and total guest entries
    private static LocalDate currentDate = LocalDate.now();
    private static int totalGuestsToday = 0;

    // checks if the date has changed
    private static void checkDate() {
        if (!currentDate.equals(LocalDate.now())) {
            currentDate = LocalDate.now();
            totalGuestsToday = 0;
        }
    }

    // add a guest
    public static void addGuest(Guest guest) {
        checkDate();

        guests.add(guest);
        totalGuestsToday++;
    }

    // get all guest records
    public static ArrayList<Guest> getGuests() {
        return guests;
    }

    // get total guests added today
    public static int getTotalGuestsToday() {
        checkDate();
        return totalGuestsToday;
    }
}