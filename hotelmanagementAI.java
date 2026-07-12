import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// --- BASE USER CLASS ---
abstract class Users {
    private String id;
    private String name;
    private String email;

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void displayProfile() {
        System.out.println("\n--- PROFILE DETAILS ---");
        System.out.println("System ID : " + id);
        System.out.println("Name      : " + name);
        System.out.println("Email     : " + email);
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}

// --- ADMINISTRATOR CLASS ---
class Administrator extends Users {
    private String employeeId;
    private String role;

    public Administrator(String id, String name, String email, String employeeId, String role) {
        super(id, name, email);
        this.employeeId = employeeId;
        this.role = role;
    }

    public void addRoom(Room room, List<Room> globalRoomList) {
        globalRoomList.add(room);
        System.out.println("✔️ Admin [" + getName() + "] successfully added Room #" + room.getRoomNumber() + " to global inventory.");
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Role      : " + role);
    }
}

// --- GUEST CLASS ---
class Guests extends Users {
    private int phoneNumber;
    private String identificationDoc;
    private List<Booking> personalBookingHistory; // Track multiple bookings dynamically

    public Guest(String id, String name, String email, int phoneNumber, String identificationDoc) {
        super(id, name, email);
        this.phoneNumber = phoneNumber;
        this.identificationDoc = identificationDoc;
        this.personalBookingHistory = new ArrayList<>();
    }

    public void addBookingToHistory(Booking booking) {
        this.personalBookingHistory.add(booking);
    }

    public void viewBookingHistory() {
        System.out.println("\n--- FETCHING LIVE BOOKING HISTORY ---");
        if (personalBookingHistory.isEmpty()) {
            System.out.println("❌ Access Denied: No active or past transactions exist for this profile session.");
            return;
        }

        System.out.println("Found (" + personalBookingHistory.size() + ") recorded reservation(s):");
        System.out.println("----------------------------------------------------------------");
        for (Booking b : personalBookingHistory) {
            System.out.printf("Booking ID: %s | Check-In: %s | Nights: %d | Paid: $%.2f\n",
                    b.getBookingId(), b.getCheckInDate(), b.getNumberOfNights(), b.getTotalAmount());
        }
        System.out.println("----------------------------------------------------------------");
    }
}

// --- ROOM CLASS ---
class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomNumber, String roomType, double pricePerNight, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
    }

    public int getRoomNumber() { return roomNumber; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean checkAvailability() { return isAvailable; }
    public void updateStatus(boolean status) { this.isAvailable = status; }

    public Object getRoomType() {
    }
}

// --- BOOKING CLASS ---
class Booking {
    private String bookingId;
    private String checkInDate;
    private int numberOfNights;
    private double totalAmount;

    public Booking(String bookingId, int numberOfNights, String checkInDate) {
        this.bookingId = bookingId;
        this.numberOfNights = numberOfNights;
        this.checkInDate = checkInDate;
    }

    public double calculateTotalAmount(double pricePerNight) {
        this.totalAmount = pricePerNight * this.numberOfNights;
        return this.totalAmount;
    }

    public void confirmBooking() {
        System.out.println("✔️ System state transition: Booking status securely marked as [CONFIRMED].");
    }

    public String getBookingId() { return bookingId; }
    public String getCheckInDate() { return checkInDate; }
    public int getNumberOfNights() { return numberOfNights; }
    public double getTotalAmount() { return totalAmount; }
}

// --- PAYMENTS CLASS ---
class Payments {
    private String paymentId;
    private double amountPaid;
    private String paymentMethod;
    private boolean isSuccessful;

    public Payments(String paymentId, double amountPaid, String paymentMethod, boolean isSuccessful) {
        this.paymentId = paymentId;
        this.amountPaid = amountPaid;
        this.paymentMethod = paymentMethod;
        this.isSuccessful = isSuccessful;
    }

    public boolean processPayments() {
        return this.isSuccessful;
    }

    public void generateReceipt() {
        System.out.println("\n================= SYSTEM RECEIPT =================");
        System.out.println(" Transaction Hash : " + paymentId);
        System.out.println(" Net Settlement   : $" + amountPaid);
        System.out.println(" Gateway Channel  : " + paymentMethod);
        System.out.println(" Ledger Status    : SUCCESSFUL");
        System.out.println("==================================================");
    }
}

// --- RUNNABLE MAIN APPLICATION ---
public class main {
    // Simulated Shared Database Engine
    private static List<Room> hotelInventory = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Seeding initial inventory sample data
        hotelInventory.add(new Room(101, "Standard Solo", 85.0, true));
        hotelInventory.add(new Room(202, "Ocean Executive", 250.0, true));

        System.out.println("Select Portal Gateway: \n1. Administrative Console \n2. Customer/Guest FrontEnd");
        System.out.print("Input Selection: ");
        int portalChoice = scanner.nextInt();
        scanner.nextLine();

        if (portalChoice == 1) {
            System.out.println("\n--- Initialize Admin Entity ---");
            System.out.print("Name: "); String name = scanner.nextLine();
            System.out.print("Email: "); String email = scanner.nextLine();
            System.out.print("Employee ID: "); String empId = scanner.nextLine();
            System.out.print("System Assignment Role: "); String role = scanner.nextLine();

            Administrator admin = new Administrator("ADM-" + UUID.randomUUID().toString().substring(0, 5), name, email, empId, role);
            admin.displayProfile();

            System.out.println("\nActions: \n1. Provision New Room Asset \n2. View Active Pipelines");
            int action = scanner.nextInt();
            if (action == 1) {
                System.out.print("Room Number: "); int rNum = scanner.nextInt(); scanner.nextLine();
                System.out.print("Tier Type: "); String rType = scanner.nextLine();
                System.out.print("Nightly Premium Rate: "); double rPrice = scanner.nextDouble();

                admin.addRoom(new Room(rNum, rType, rPrice, true), hotelInventory);
            }
        }
        else if (portalChoice == 2) {
            System.out.println("\n--- Initialize Guest Registration ---");
            System.out.print("Legal Name: "); String gName = scanner.nextLine();
            System.out.print("Contact Email: "); String gEmail = scanner.nextLine();
            System.out.print("Phone Extension: "); int gPhone = scanner.nextInt(); scanner.nextLine();
            System.out.print("Passport / National ID Token: "); String gIdDoc = scanner.nextLine();

            Guest guest = new Guest("GST-" + Math.abs(gIdDoc.hashCode()), gName, gEmail, gPhone, gIdDoc);
            guest.displayprofile();

            while (true) {
                System.out.println("\nControl Panel: \n1. Request Room Reservation \n2. Audit My Booking History \n3. Terminate Session");
                System.out.print("Selection: ");
                int loopChoice = scanner.nextInt();
                scanner.nextLine();

                if (loopChoice == 1) {
                    System.out.println("\n--- Active Room Inventory Listings ---");
                    for (Room r : hotelInventory) {
                        System.out.printf("Room #%d | Type: %s | Cost/Night: $%.2f | Status: %s\n",
                                r.getRoomNumber(), r.getRoomType(), r.getPricePerNight(),
                                r.checkAvailability() ? "AVAILABLE" : "OCCUPIED");
                    }

                    System.out.print("\nSelect Room Number Target: ");
                    int roomQuery = scanner.nextInt();
                    scanner.nextLine();

                    Room selectedRoom = null;
                    for (Room r : hotelInventory) {
                        if (r.getRoomNumber() == roomQuery) {
                            selectedRoom = r;
                            break;
                        }
                    }

                    if (selectedRoom != null && selectedRoom.checkAvailability()) {
                        System.out.print("Target Check-In Date (YYYY-MM-DD): "); String checkIn = scanner.nextLine();
                        System.out.print("Total Duration (Nights): "); int nights = scanner.nextInt(); scanner.nextLine();

                        String generatedBId = "BK-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
                        Booking newBooking = new Booking(generatedBId, nights, checkIn);
                        double totalCost = newBooking.calculateTotalAmount(selectedRoom.getPricePerNight());

                        System.out.println("\nGross Invoice Ledger Calculated: $" + totalCost);
                        System.out.print("Preferred Settlement Processing Gateway (e.g. Visa, Cash): ");
                        String method = scanner.nextLine();

                        Payments processor = new Payments("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(), totalCost, method, true);

                        if (processor.processPayments()) {
                            processor.generateReceipt();
                            newBooking.confirmBooking();
                            selectedRoom.updateStatus(false);

                            // Associate booking data structure reference tracking to Guest Entity safely
                            guest.addBookingToHistory(newBooking);
                            System.out.println("🎉 System Reservation finalized successfully.");
                        }
                    } else {
                        System.out.println("❌ Transaction Terminated: Room reference lookup failed or asset is flagged occupied.");
                    }
                }
                else if (loopChoice == 2) {
                    // Business rule handled cleaner inside the object method itself
                    guest.viewbookinghistory();
                }
                else if (loopChoice == 3) {
                    System.out.println("Flushing session runtime data. Goodbye.");
                    break;
                }
            }
        }
        scanner.close();
    }
}