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
            System.getProperty("user.dir"), "src", "Data", "Accounts.txt");

    private static final Path GUEST_PATH = Paths.get(
            System.getProperty("user.dir"), "src", "Data", "Guests.txt");

    private static final Path TABLE_PATH = Paths.get(
            System.getProperty("user.dir"), "src", "Data", "Tables.txt");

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
                        true);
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
                    StandardOpenOption.APPEND)) {

                writer.write(
                        guest.getName() + ","
                                + guest.getContactNo() + ","
                                + guest.getPartySize() + ","
                                + guest.getArrivalTime() + ","
                                + guest.getStatus() + ","
                                + guest.getDate());

                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error: saveGuest() in FileManager");
            return false;
        } finally {
            protectGuestsFile();
        }
    }

    // Update an existing guest's status
    public static boolean updateGuestStatus(Guest guest, String newStatus) {

        try {
            if (!Files.exists(GUEST_PATH)) {
                return false;
            }

            ArrayList<String> records = new ArrayList<>(
                    Files.readAllLines(GUEST_PATH, StandardCharsets.UTF_8));

            boolean found = false;

            for (int i = 0; i < records.size(); i++) {

                String[] data = records.get(i).split(",", -1);

                if (data.length == 6
                        && data[0].equals(guest.getName())
                        && data[1].equals(guest.getContactNo())
                        && data[2].equals(String.valueOf(guest.getPartySize()))
                        && data[3].equals(guest.getArrivalTime())
                        && data[5].equals(guest.getDate().toString())) {

                    data[4] = newStatus;

                    records.set(i, String.join(",", data));

                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }

            GUEST_PATH.toFile().setWritable(true);

            Files.write(
                    GUEST_PATH,
                    records,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE);

            guest.setStatus(newStatus);

            return true;

        } catch (IOException e) {
            System.out.println("Error: updateGuestStatus() in FileManager");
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
                System.out.println("Error: protectGuestsFile() in FileManager");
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
                StandardCharsets.UTF_8)) {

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
                            LocalDate.parse(data[5]));

                    loadedGuests.add(guest);

                } catch (Exception e) {
                    System.out.println("Skipping invalid guest record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error: ArrayList guestList() in FileManager");
        }

        return loadedGuests;
    }

    // Save all table records
    public static boolean saveTables(ArrayList<String> records) {
        try {
            Files.createDirectories(TABLE_PATH.getParent());

            TABLE_PATH.toFile().setWritable(true);

            Files.write(
                    TABLE_PATH,
                    records,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE);

            return true;

        } catch (IOException e) {
            System.out.println("Error: saveTables() in FileManager");
            return false;

        } finally {
            protectTablesFile();
        }
    }

    // Load all table records
    public static ArrayList<String> loadTables() {
        ArrayList<String> records = new ArrayList<>();

        if (!Files.exists(TABLE_PATH)) {
            return records;
        }

        try {
            records.addAll(Files.readAllLines(
                    TABLE_PATH,
                    StandardCharsets.UTF_8));

        } catch (IOException e) {
            System.out.println("Error: ArrayList loadTables() in FileManager");
        }

        return records;
    }

    // Protect Tables.txt
    public static void protectTablesFile() {
        if (Files.exists(TABLE_PATH)) {
            File tableFile = TABLE_PATH.toFile();

            tableFile.setReadOnly();

            try {
                Files.setAttribute(TABLE_PATH, "dos:hidden", true);
            } catch (IOException e) {
                System.out.println("Error: protectTablesFile() in FileManager");
            }
        }
    }

}
