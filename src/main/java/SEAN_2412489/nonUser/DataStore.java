package SEAN_2412489.nonUser;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class DataStore {
    public static final String DATA_DIR = "data";
    public static final String USERS_FILE = DATA_DIR + "/users.dat";
    public static final String FERRIES_FILE = DATA_DIR + "/ferries.dat";
    public static final String COMPONENTS_FILE = DATA_DIR + "/components.dat";
    public static final String HISTORY_FILE = DATA_DIR + "/maintenance_history.dat";
    public static final String PARTS_FILE = DATA_DIR + "/spare_parts.dat";
    public static final String JOBS_FILE = DATA_DIR + "/scheduled_jobs.dat";
    public static final String TRIPS_FILE = DATA_DIR + "/ferry_trips.dat";
    public static final String BOOKINGS_FILE = DATA_DIR + "/driver_bookings.dat";
    public static final String FUEL_LOG_TXT = DATA_DIR + "/fuel_oil_logs.txt";
    public static final String STATUS_LOG_TXT = DATA_DIR + "/status_changes.txt";
    public static final String ESTIMATES_TXT = DATA_DIR + "/repair_estimates.txt";
    public static final String SIGNOUT_LOG_TXT = DATA_DIR + "/signout_logs.txt";
    public static final String TERMINAL_PASS_TXT = DATA_DIR + "/terminal_passes.txt";

    // Session state
    public static String currentUserId = "2412489";
    public static String currentDriverName = "Md. Sanjid Hasan Sean";
    public static String currentUserRole = "Head of Maintenance";
    public static String sessionToken = null;
    public static boolean sessionActive = false;

    public static void clearSession() {
        sessionActive = false;
        sessionToken = null;
        currentUserId = null;
        currentDriverName = null;
        currentUserRole = null;
        prefillDepGhat = null;
        prefillDestGhat = null;
        prefillCategory = null;
        prefillFerryId = null;
    }

    // Cross-screen prefill state for Vehicle Driver
    public static String prefillDepGhat = null;
    public static String prefillDestGhat = null;
    public static String prefillCategory = null;
    public static String prefillFerryId = null;
    public static Runnable openBookSlotCallback = null;

    static {
        ensureSeeded();
    }

    public static void ensureSeeded() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        if (!new File(USERS_FILE).exists()) {
            List<UserAccount> users = new ArrayList<>();
            users.add(new UserAccount("2412489", "Md. Sanjid Hasan Sean", "Sean@1234", "Head of Maintenance", true));
            users.add(new UserAccount("1001", "Md. Sanjid Hasan Sean", "Driver@123", "Vehicle Driver", true));
            users.add(new UserAccount("9999", "Inactive Test User", "Locked@123", "Vehicle Driver", false));
            saveList(USERS_FILE, users);
        }
        if (!new File(FERRIES_FILE).exists()) {
            List<FerryRecord> ferries = new ArrayList<>();
            ferries.add(new FerryRecord("FRY-101", "MV Padma Queen", "Ro-Ro Ferry", "Active", "None",
                    5000, 78, 85, LocalDate.now().plusMonths(8), LocalDate.of(2019, 4, 15),
                    "2026-01-10: Active (Annual Inspection Passed)", "2026-02-12: Routine engine tune-up (BDT 25,000)"));
            ferries.add(new FerryRecord("FRY-102", "MV Meghna Express", "Utility Ferry", "Active", "None",
                    4200, 62, 74, LocalDate.now().plusMonths(5), LocalDate.of(2020, 7, 22),
                    "2026-03-01: Active", "2026-04-05: Hydraulic ramp seal replaced (BDT 18,500)"));
            ferries.add(new FerryRecord("FRY-103", "MV Jamuna Pride", "Ro-Ro Ferry", "Under Maintenance", "Critical: Port Engine Oil Leak",
                    5500, 45, 30, LocalDate.now().plusMonths(3), LocalDate.of(2018, 11, 2),
                    "2026-05-14: Active -> Under Maintenance (Engine leak)", "2026-05-14: Engine overhaul ongoing"));
            ferries.add(new FerryRecord("FRY-104", "MV Surma Star", "K-Type Ferry", "Out of Service", "Expired Certificate",
                    3800, 18, 22, LocalDate.now().minusDays(15), LocalDate.of(2012, 2, 10),
                    "2025-12-01: Out of Service (Certificate Expired)", "2025-11-20: Hull welding & rudder check"));
            saveList(FERRIES_FILE, ferries);
        }

        if (!new File(COMPONENTS_FILE).exists()) {
            List<ComponentRecord> comps = new ArrayList<>();
            comps.add(new ComponentRecord("CMP-01", "Main Diesel Engine", "FRY-101", LocalDate.of(2021, 1, 10),
                    4200, 10000, "Good", LocalDate.now().minusMonths(2), null, "Running smoothly"));
            comps.add(new ComponentRecord("CMP-02", "Hydraulic Loading Ramp", "FRY-101", LocalDate.of(2020, 6, 15),
                    9200, 10000, "Replace Soon", LocalDate.now().minusMonths(1), null, "Approaching life limit"));
            comps.add(new ComponentRecord("CMP-03", "Port Propeller Shaft", "FRY-102", LocalDate.of(2021, 9, 1),
                    3100, 8000, "Good", LocalDate.now().minusWeeks(3), null, "Aligned and balanced"));
            comps.add(new ComponentRecord("CMP-04", "Steering Rudder Gear", "FRY-103", LocalDate.of(2019, 3, 20),
                    6800, 7500, "Worn", LocalDate.now().minusMonths(4), null, "Needs bearing inspection"));
            saveList(COMPONENTS_FILE, comps);
        }

        if (!new File(HISTORY_FILE).exists()) {
            List<MaintenanceHistoryRecord> hist = new ArrayList<>();
            hist.add(new MaintenanceHistoryRecord("MNT-201", "FRY-101", "Main Diesel Engine", "Scheduled",
                    LocalDate.now().minusDays(45), 25000, "Completed",
                    "Changed oil filters and checked injectors.", "FLT-01 x2", 6.0, "Passed test run"));
            hist.add(new MaintenanceHistoryRecord("MNT-202", "FRY-102", "Hydraulic Loading Ramp", "Repair",
                    LocalDate.now().minusDays(20), 18500, "Completed",
                    "Replaced hydraulic cylinder seal.", "SEAL-04 x4", 4.5, "No leaks"));
            hist.add(new MaintenanceHistoryRecord("MNT-203", "FRY-103", "Port Propeller Shaft", "Inspection",
                    LocalDate.now().minusDays(5), 8000, "In Progress",
                    "Ultrasonic shaft inspection for vibration.", "None", 3.0, "Pending report"));
            saveList(HISTORY_FILE, hist);
        }

        if (!new File(PARTS_FILE).exists()) {
            List<SparePartRecord> parts = new ArrayList<>();
            parts.add(new SparePartRecord("FLT-01", "Marine Oil Filter", "Main Diesel Engine", 18, 5, 1200, "Dhaka Marine Supply"));
            parts.add(new SparePartRecord("SEAL-04", "Hydraulic Ramp Seal", "Hydraulic Loading Ramp", 3, 5, 2500, "Padma Hydraulics"));
            parts.add(new SparePartRecord("BRG-09", "Propeller Shaft Bearing", "Port Propeller Shaft", 8, 4, 4500, "Bengal Marine Parts"));
            parts.add(new SparePartRecord("BELT-12", "Alternator V-Belt", "All Ferries", 2, 6, 850, "Chittagong Engineering"));
            saveList(PARTS_FILE, parts);
        }

        if (!new File(JOBS_FILE).exists()) {
            List<ScheduledJobRecord> jobs = new ArrayList<>();
            jobs.add(new ScheduledJobRecord("JOB-301", "FRY-103", "Repair",
                    LocalDateTime.now().plusDays(2).withHour(9).withMinute(0).withSecond(0).withNano(0),
                    5.0, "Team Alpha", "Fix port engine oil leak", "Scheduled", "SEAL-04"));
            saveList(JOBS_FILE, jobs);
        }

        if (!new File(TRIPS_FILE).exists()) {
            List<FerryTripSlot> trips = new ArrayList<>();
            LocalDate today = LocalDate.now();
            trips.add(new FerryTripSlot("TRP-501", "FRY-101", "MV Padma Queen", "Paturia", "Daulatdia",
                    today, "10:30", 8, 3, 2, 5, 15, 800, 1500, 2200, false));
            trips.add(new FerryTripSlot("TRP-502", "FRY-102", "MV Meghna Express", "Paturia", "Daulatdia",
                    today, "14:00", 12, 4, 4, 2, 10, 800, 1500, 2200, false));
            trips.add(new FerryTripSlot("TRP-503", "FRY-101", "MV Padma Queen", "Paturia", "Daulatdia",
                    today.plusDays(1), "09:00", 10, 4, 3, 1, 5, 800, 1500, 2200, false));
            trips.add(new FerryTripSlot("TRP-504", "FRY-102", "MV Meghna Express", "Aricha", "Kazirhat",
                    today, "16:30", 0, 0, 1, 9, 40, 750, 1400, 2000, false));
            trips.add(new FerryTripSlot("TRP-505", "FRY-101", "MV Padma Queen", "Mawa", "Majhikandi",
                    today.plusDays(2), "11:00", 15, 5, 5, 0, 0, 900, 1650, 2400, false));
            saveList(TRIPS_FILE, trips);
        }

        if (!new File(BOOKINGS_FILE).exists()) {
            List<DriverBookingRecord> bookings = new ArrayList<>();
            DriverBookingRecord b1 = new DriverBookingRecord("BKG-701", "1001", "Paturia", "Daulatdia",
                    LocalDate.now(), "FRY-101", "MV Padma Queen", "22:30", "Truck", "DHAKA-METRO-T-11-2345",
                    2530.0, true, "Confirmed", "Normal");
            b1.setDeck("Main Vehicle Deck");
            b1.setLane("Lane B");
            b1.setSlotNumber("B-04");
            b1.setPassId("PASS-701");
            bookings.add(b1);

            DriverBookingRecord b2 = new DriverBookingRecord("BKG-702", "1001", "Aricha", "Kazirhat",
                    LocalDate.now().plusDays(1), "FRY-102", "MV Meghna Express", "16:30", "Car", "DHAKA-METRO-GA-22-9988",
                    862.5, true, "Confirmed", "Normal");
            bookings.add(b2);

            DriverBookingRecord b3 = new DriverBookingRecord("BKG-703", "1001", "Paturia", "Daulatdia",
                    LocalDate.now().minusDays(10), "FRY-101", "MV Padma Queen", "09:00", "Bus", "DHAKA-METRO-BA-14-5501",
                    1725.0, true, "Completed", "Normal");
            bookings.add(b3);

            DriverBookingRecord b4 = new DriverBookingRecord("BKG-704", "1001", "Mawa", "Majhikandi",
                    LocalDate.now().minusDays(3), "FRY-102", "MV Meghna Express", "12:00", "Car", "DHAKA-METRO-GA-22-9988",
                    1035.0, true, "Cancelled", "Normal");
            bookings.add(b4);

            saveList(BOOKINGS_FILE, bookings);
        }

        if (!new File(FUEL_LOG_TXT).exists()) {
            appendTextLine(FUEL_LOG_TXT, "LOG-1001 | FRY-101 | Fuel | " + LocalDate.now().minusDays(2) + " | 500.0 | 78.0");
            appendTextLine(FUEL_LOG_TXT, "LOG-1002 | FRY-102 | Lubricant Oil | " + LocalDate.now().minusDays(1) + " | 80.0 | 74.0");
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> loadList(String filePath) {
        File f = new File(filePath);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static <T> void saveList(String filePath, List<T> list) {
        File f = new File(filePath);
        if (f.getParentFile() != null) f.getParentFile().mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
            oos.writeObject(new ArrayList<>(list));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void appendTextLine(String filePath, String line) {
        File f = new File(filePath);
        if (f.getParentFile() != null) f.getParentFile().mkdirs();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> readTextLines(String filePath) {
        List<String> lines = new ArrayList<>();
        File f = new File(filePath);
        if (!f.exists()) return lines;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }
}
