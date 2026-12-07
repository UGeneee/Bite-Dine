package Models;

import java.io.File;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileManager {

    private static final Path ACCOUNT_PATH = Paths.get(
            System.getProperty("user.dir"), "src", "Data", "Accounts.txt"
    );

    private static final Path GUEST_PATH = Paths.get(
            System.getProperty("user.dir"), "src", "Data", "Guests.txt"
    );

    private static final File file = ACCOUNT_PATH.toFile();

    public static File getAccountsFile() {
        return ACCOUNT_PATH.toFile();
    }

    public static boolean unlockFile() {
        return file.setWritable(true);
    }

    public static void lockFile() {
        if (file.exists()) {
            file.setReadOnly();
        }
    }

    public static void hideFile() {
        try {
            Files.setAttribute(ACCOUNT_PATH, "dos:hidden", true);
        } catch (IOException e) {
            System.out.println("Error: hideFile() in FileManager");
        }
    }

    public static void showFile() {
        try {
            Files.setAttribute(ACCOUNT_PATH, "dos:hidden", false);
        } catch (IOException e) {
            System.out.println("Error: showFile() in FileManager");
        }
    }

    public static void protectAccountsFile() {
        if (file.exists()) {
            file.setWritable(true);
            file.setReadOnly();

            try {
                Files.setAttribute(
                        ACCOUNT_PATH,
                        "dos:hidden",
                        true
                );
            } catch (IOException e) {
                System.out.println("Error: protectAccountFile() in FileManager");
            }
        }
    }

    public static File getGuestsFile() {
        return GUEST_PATH.toFile();
    }

    // Save one guest record
    public static boolean saveGuest(Guest guest) {

        try {
            Files.createDirectories(GUEST_PATH.getParent());
            
            GUEST_PATH.toFile().setWritable(true);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    GUEST_PATH,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            )) {

                writer.write(
                        guest.getName() + ","
                        + guest.getContactNo() + ","
                        + guest.getPartySize() + ","
                        + guest.getArrivalTime() + ","
                        + guest.getStatus() + ","
                        + guest.getDate()
                );

                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error saving guest: " + e.getMessage());
            return false;
        } finally {
            protectGuestsFile();
        }
    }

    public static void protectGuestsFile() {
        if (Files.exists(GUEST_PATH)) {
            File guestFile = GUEST_PATH.toFile();

            guestFile.setReadOnly();

            try {
                Files.setAttribute(GUEST_PATH, "dos:hidden", true);
            } catch (IOException e) {
                System.out.println("Error hiding Guests.txt: " + e.getMessage());
            }
        }
    }

    // Load all guest records
    public static ArrayList<Guest> loadGuests() {

        ArrayList<Guest> loadedGuests = new ArrayList<>();

        if (!Files.exists(GUEST_PATH)) {
            return loadedGuests;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                GUEST_PATH,
                StandardCharsets.UTF_8
        )) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 6) {
                    continue;
                }

                try {
                    Guest guest = new Guest(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3],
                            data[4],
                            LocalDate.parse(data[5])
                    );

                    loadedGuests.add(guest);

                } catch (Exception e) {
                    System.out.println("Skipping invalid guest record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading guests: " + e.getMessage());
        }

        return loadedGuests;
    }
}
