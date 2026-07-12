import java.util.Scanner;

abstract class user {
    private String ID;
    private String name;
    private String email;

    public user(String ID, String name, String email) {
        this.ID = ID;
        this.name = name;
        this.email = email;
    }

    void displayprofile() {
        System.out.println(" ID : " + ID);
        System.out.println(" Name : " + name);
        System.out.println(" Email : " + email);
    }
}

class administrator extends user {
    private String EmpID;
    private String role;

    public administrator(String ID, String name, String email, String EmpID, String role) {
        super(ID, name, email);
        this.EmpID = EmpID;
        this.role = role;
    }

    public void addRooms(rooms Rooms) {
        System.out.println("Successfully added Room Number: " + Rooms.getRNumber());
    }
}

class Guest extends user {
    private int phonenumber;
    private String PassportOrNationalID;

    public Guest(String ID, String name, String email, int phonenumber, String PassportOrNationalID) {
        super(ID, name, email);
        this.phonenumber = phonenumber;
        this.PassportOrNationalID = PassportOrNationalID;
    }

    public void viewbookinghistory() {
        System.out.println("Checking local session history data");
    }
}

class payments {
    private String paymentID;
    private double amountPaid;
    private String paymentMethod;
    private boolean isSuccessfull;

    public payments(String paymentID, double amountPaid, String paymentMethod, boolean isSuccessfull) {
        this.paymentID = paymentID;
        this.amountPaid = amountPaid;
        this.paymentMethod = paymentMethod;
        this.isSuccessfull = isSuccessfull;
    }

    public boolean processpayments() {
        return this.isSuccessfull;
    }

    public void generaterecipt() {
        System.out.println("\n============= RECEIPT =============");
        System.out.println(" Transaction ID : " + paymentID);
        System.out.println(" Amount Paid    : $" + amountPaid);
        System.out.println(" Method         : " + paymentMethod);
        System.out.println(" Status         : SUCCESSFUL");
        System.out.println("===================================");
    }
}

class booking {
    private String bookingId;
    private String checkInDate;
    private int numberOfNights;
    private double totalAmount;

    public booking(String bookingId, int numberOfNights, String checkInDate, double totalAmount) {
        this.bookingId = bookingId;
        this.checkInDate = checkInDate;
        this.numberOfNights = numberOfNights;
        this.totalAmount = totalAmount;
    }

    public double calculateTotalAmount(double price) {
        this.totalAmount = price * this.numberOfNights;
        return this.totalAmount;
    }

    public String getBookingId() { return bookingId; }
    public String getCheckInDate() { return checkInDate; }
    public int getNumberOfNights() { return numberOfNights; }
    public double getTotalAmount() { return totalAmount; }

    public void confirmBooking() {
        System.out.println("System updated: Booking status set to [CONFIRMED].");
    }

    public void cancleBooking() {
        System.out.println();
    }
}

class rooms {
    private int Rnumber;
    private String Rtype;
    private double pricePerNight;
    private boolean isAvailable;

    public rooms(int Rnumber, String Rtype, double pricePerNight, boolean isAvailable) {
        this.Rnumber = Rnumber;
        this.Rtype = Rtype;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
    }

    public int getRNumber() { return Rnumber; }
    public boolean checkAvailability() { return this.isAvailable; }
    public void updateStatus(boolean status) { this.isAvailable = status; }
    public double getPricePerNight() { return pricePerNight; }
}

class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        booking activeBooking = null;

        System.out.println("Are you: \n1. Admin \n2. Guest");
        System.out.print("Enter your choice: ");
        int position = scanner.nextInt();
        scanner.nextLine();

        switch (position) {
            case 1:
                System.out.println("\n--- Administrator Portal ---");
                System.out.print("Enter Admin Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Email: ");
                String email = scanner.nextLine();
                System.out.print("Enter Employee ID: ");
                String empID = scanner.nextLine();
                System.out.print("Enter Role (e.g., Manager, Staff): ");
                String role = scanner.nextLine();

                String systemID = "SYS_" + empID;
                administrator admin = new administrator(systemID, name, email, empID, role);

                System.out.println("\nAdministrator profile loaded successfully!");
                admin.displayprofile();

                System.out.println("Select an action: \n1. Add a Room \n2. Create a Booking");
                int adminChoice = scanner.nextInt();

                if (adminChoice == 1) {
                    rooms newRoom = new rooms(101, "Deluxe", 15000, true);
                    admin.addRooms(newRoom);
                } else if (adminChoice == 2) {
                    System.out.println("Initiating booking creation flow...");
                }
                break;

            case 2:
                System.out.println("\n--- Guest Portal ---");
                System.out.print("Enter Your Name: ");
                String guestName = scanner.nextLine();
                System.out.print("Enter Email: ");
                String guestEmail = scanner.nextLine();
                System.out.print("Enter Phone Number: ");
                int phoneNumber = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter Passport or National ID: ");
                String identityID = scanner.nextLine();

                String guestSystemID = "GST_" + identityID.hashCode();
                Guest guest = new Guest(guestSystemID, guestName, guestEmail, phoneNumber, identityID);

                System.out.println("\nGuest profile loaded successfully!");
                guest.displayprofile();

                while (true) {
                    System.out.println("\nSelect an action: \n1. Book a Room \n2. View Booking History \n3. Exit");
                    int guestChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (guestChoice == 1) {
                        System.out.println("\n--- Setup the Room to Book ---");
                        System.out.print("Enter Desired Room Number: ");
                        int rmNum = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Room Type: ");
                        String rmType = scanner.nextLine();
                        System.out.print("Enter Room Price Per Night: ");
                        double rmPrice = scanner.nextDouble();
                        scanner.nextLine();

                        rooms targetRoom = new rooms(rmNum, rmType, rmPrice, true);

                        if (targetRoom.checkAvailability()) {
                            System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                            String checkIn = scanner.nextLine();
                            System.out.print("Enter Number of Nights: ");
                            int nights = scanner.nextInt();
                            scanner.nextLine();

                            String bId = "BK-" + (int) (Math.random() * 9000 + 1000);
                            activeBooking = new booking(bId, nights, checkIn, 0.0);
                            double totalDue = activeBooking.calculateTotalAmount(targetRoom.getPricePerNight());

                            System.out.println("\n=================================");
                            System.out.println("Total Amount Calculated: $" + totalDue);
                            System.out.println("=================================");

                            System.out.println("\n--- Checkout & Payment ---");
                            System.out.print("Enter Payment Method (e.g., Credit Card, PayPal, Cash): ");
                            String payMethod = scanner.nextLine();

                            String payId = "PAY-" + (int) (Math.random() * 90000 + 10000);

                            payments pay = new payments(payId, totalDue, payMethod, true);
                            if (pay.processpayments()) {
                                pay.generaterecipt();
                                activeBooking.confirmBooking();
                                targetRoom.updateStatus(false);
                                System.out.println("🎉 Room " + rmNum + " successfully booked!");
                            } else {
                                System.out.println("❌ Payment transaction failed.");
                                activeBooking = null;
                            }
                        } else {
                            System.out.println("❌ Selected room is unavailable.");
                        }
                    } else if (guestChoice == 2) {
                        if (activeBooking == null) {
                            System.out.println("\n❌ Access Denied: You have no active bookings to look up! Go back and select Option 1 first.");
                        } else {
                            guest.viewbookinghistory();
                            System.out.println("----------------------------------------");
                            System.out.println("Booking ID: " + activeBooking.getBookingId());
                            System.out.println("Check-In Date: " + activeBooking.getCheckInDate());
                            System.out.println("Nights: " + activeBooking.getNumberOfNights());
                            System.out.println("Total Paid: $" + activeBooking.getTotalAmount());
                            System.out.println("----------------------------------------");
                        }
                    } else if (guestChoice == 3) {
                        System.out.println("Exiting Guest session.");
                        break;
                    }
                }
                break;
        }
        scanner.close();
    }
}