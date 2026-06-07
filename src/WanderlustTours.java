import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Test {
    public static void main(String[] args) {
        MiniProject obj = new MiniProject();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the WanderLust Tours!!!");
        System.out.println("We take immense pride in presenting you with a diverse collection of meticulously crafted tours,");
        System.out.println("each offering a unique perspective on some of the most captivating destinations across India.");
        System.out.println();
        System.out.println("1. Login as Customer");
        System.out.println();
        System.out.println("2. Login as Admin");
        System.out.println();
        System.out.println("3. Exit System");
        System.out.println();
        System.out.print("Please enter your choice: ");
        choice = scanner.nextInt();
        System.out.println();

        switch (choice) {
            case 1:
                System.out.println("Logging in as Customer...");
                obj.speciality_tours();
                obj.itinerary_details();
                obj.short_details_each_package();
                obj.search_or_sort();
                obj.calc_price();
                obj.Date();
                obj.user_details();
                obj.disp_bill();
                break;
            case 2:
                obj.login_as_admin();
                break;
            case 3:
                System.out.println("Exiting system...");
                return;
            default:
                System.out.println("Invalid choice. Please enter a valid option.");
                break;
        }
    }
}

class MiniProject {

    // ---------------------------------------------------------------
    // Data Structures — LinkedHashMap preserves insertion order
    // ---------------------------------------------------------------
    static LinkedHashMap<String, String> specialtyTours = new LinkedHashMap<>();
    static LinkedHashMap<String, LinkedHashMap<String, String>> tourDetails = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2100 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2101 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2102 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2103 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2104 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2105 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2106 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2107 = new LinkedHashMap<>();
    static LinkedHashMap<String, String> tourInfo2108 = new LinkedHashMap<>();
    static LinkedHashMap<String, Integer> tourPrices    = new LinkedHashMap<>();
    static LinkedHashMap<String, String> itineraryDetails = new LinkedHashMap<>();

    static String name;
    static String EmailId;
    static int age;
    static double totalPrice = 0.0;
    static String tourId;
    static String sd1;
    static String sd2;

    // ---------------------------------------------------------------
    // Display specialty tour categories
    // ---------------------------------------------------------------
    public static void speciality_tours() {
        specialtyTours.put("Chota Break",          "Enjoy short and refreshing breaks at scenic destinations.");
        specialtyTours.put("Youth special :Adventure", "Explore thrilling adventures in exotic locations.");
        specialtyTours.put("Spritual tours",        "Embark on spiritual journeys to sacred sites.");
        specialtyTours.put("Honeymoon Special",     "Indulge in opulent experiences with lavish accommodations and services.");

        System.out.println("Specialty Tours:");
        for (Map.Entry<String, String> entry : specialtyTours.entrySet()) {
            System.out.println("Tour Name: " + entry.getKey());
            System.out.println("Description: " + entry.getValue());
            System.out.println();
        }
    }

    // ---------------------------------------------------------------
    // Populate tour packages and prices
    // ---------------------------------------------------------------
    public static void short_details_each_package() {
        tourInfo2100.put("Tour Name", "MAGICAL MANALI");
        tourInfo2100.put("Cities to Visit", "Manali, Khanul, Prini, Delhi");
        tourInfo2100.put("Number of Days", "6");
        tourInfo2100.put("Specialization", "Chota Break");
        tourDetails.put("2100", tourInfo2100);

        tourInfo2101.put("Tour Name", "UNPARALLELED KERALA");
        tourInfo2101.put("Cities to Visit", "Kochi, Munnar, Kumarakor");
        tourInfo2101.put("Number of Days", "4");
        tourInfo2101.put("Specialization", "Chota Break");
        tourDetails.put("2101", tourInfo2101);

        tourInfo2102.put("Tour Name", "HISTORICAL MAHARASHTRA");
        tourInfo2102.put("Cities to Visit", "Mumbai, Nashik, Aurangabad");
        tourInfo2102.put("Number of Days", "4");
        tourInfo2102.put("Specialization", "Chota Break");
        tourDetails.put("2102", tourInfo2102);

        tourInfo2103.put("Tour Name", "AMAZING GOA");
        tourInfo2103.put("Cities to Visit", "Panji, Candolim, Goa Velha");
        tourInfo2103.put("Number of Days", "3");
        tourInfo2103.put("Specialization", "Youth Special-Adventure");
        tourDetails.put("2103", tourInfo2103);

        tourInfo2104.put("Tour Name", "OFFBEAT ANDAMAN");
        tourInfo2104.put("Cities to Visit", "Port Blair, Mayabundar");
        tourInfo2104.put("Number of Days", "8");
        tourInfo2104.put("Specialization", "Youth Special-Adventure");
        tourDetails.put("2104", tourInfo2104);

        tourInfo2105.put("Tour Name", "MESMERIZING KEDARNATH");
        tourInfo2105.put("Cities to Visit", "Kedarnath, Badrinath");
        tourInfo2105.put("Number of Days", "5");
        tourInfo2105.put("Specialization", "Spiritual Tours");
        tourDetails.put("2105", tourInfo2105);

        tourInfo2106.put("Tour Name", "DIVINE ODYSSEY: ORISSA'S SPIRITUAL ESSENCE");
        tourInfo2106.put("Cities to Visit", "Bhubaneshwar, Puri");
        tourInfo2106.put("Number of Days", "4");
        tourInfo2106.put("Specialization", "Spiritual Tours");
        tourDetails.put("2106", tourInfo2106);

        tourInfo2107.put("Tour Name", "AMAZING OOTY & MYSORE WITH BANGALORE");
        tourInfo2107.put("Cities to Visit", "Bangalore, Mysore, Ooty");
        tourInfo2107.put("Number of Days", "5");
        tourInfo2107.put("Specialization", "Honeymoon Special");
        tourDetails.put("2107", tourInfo2107);

        tourInfo2108.put("Tour Name", "COLOURFUL RAJASTHAN");
        tourInfo2108.put("Cities to Visit", "Jaipur, Jodhpur, Jaisalmer, Udaipur");
        tourInfo2108.put("Number of Days", "8");
        tourInfo2108.put("Specialization", "Honeymoon Special");
        tourDetails.put("2108", tourInfo2108);

        tourPrices.put("2100", 14000);
        tourPrices.put("2101", 13000);
        tourPrices.put("2102", 9000);
        tourPrices.put("2103", 10000);
        tourPrices.put("2104", 15000);
        tourPrices.put("2105", 16000);
        tourPrices.put("2106", 12000);
        tourPrices.put("2107", 15000);
        tourPrices.put("2108", 14000);

        System.out.println("Displaying all the Packages we offer:");
        for (Map.Entry<String, LinkedHashMap<String, String>> entry : tourDetails.entrySet()) {
            String tid = entry.getKey();
            LinkedHashMap<String, String> each_details = entry.getValue();
            System.out.println("For Tour ID: " + tid);
            for (Map.Entry<String, String> detail : each_details.entrySet()) {
                System.out.println(detail.getKey() + ": " + detail.getValue());
            }
            System.out.println();
        }

        System.out.println("\nTour Prices:");
        for (Map.Entry<String, Integer> entry : tourPrices.entrySet()) {
            System.out.println("Tour ID: " + entry.getKey() + ", Price per member: " + entry.getValue());
        }
    }

    // ---------------------------------------------------------------
    // Itinerary data for all packages
    // ---------------------------------------------------------------
    public static void itinerary_details() {
        itineraryDetails.put("2100", "MAGICAL MANALI\n\n**************\n\nDay 1 - Manali-Jagatsukh-Khanul\nDay 2 - Camping Site At Prini\nDay 3 - Trek in Himalayan ranges\nDay 4 - Burma Bridge, Commando Net\nDay 5 - The Mall Road, Manali\nDay 6 - Shopping then Manali-Delhi");
        itineraryDetails.put("2101", "UNPARALLELED KERALA\n\n**************\n\nDAY 1 - Kochi Day at Leisure\nDAY 2 & 3 - Munnar: Eravikulam Park, Tea Museum, Mattupetty Dam, Eco Point\nDAY 4 - Kumarakom Day at Leisure");
        itineraryDetails.put("2102", "HISTORICAL MAHARASHTRA\n\n**************\n\nDay 1 - Arrival in Mumbai\nDay 2 - Elephanta Island and Elephanta Caves\nDay 3 - Nashik: Panchavati, Kalaram Temple, Trimbakeshwar\nDay 4 - Ajanta and Ellora Caves");
        itineraryDetails.put("2103", "AMAZING GOA\n\n**************\n\nDay 1 - North Goa Forts & Beaches: Aguada, Calangute, Chapora\nDAY 2 - Dudhsagar Falls\nDay 3 - Old Goa & Temples: Basilica of Bom Jesus, Se Cathedral");
        itineraryDetails.put("2104", "OFFBEAT ANDAMAN\n\n**************\n\nDAY 1 - Port Blair: Cellular Jail\nDAY 2 - Jarawa Reserve, Mud Volcano, Limestone Cave\nDAY 3 - Kalipur Beach, Mayabunder Islands\nDAY 4 - Shopping\nDAY 5 - Port Blair to Havelock\nDAY 6 - Radhanagar Beach, Water Sports\nDAY 7 - Elephant Beach\nDAY 8 - Return");
        itineraryDetails.put("2105", "MESMERIZING KEDARNATH\n\n**************\n\nDAY 1 - Dehradun\nDAY 2 - Yamunotri Temple\nDAY 3 - Gangotri Temple\nDAY 4 - Kedarnath Temple\nDAY 5 - Badrinath Temple");
        itineraryDetails.put("2106", "DIVINE ODYSSEY: ORISSA'S SPIRITUAL ESSENCE\n\n**************\n\nDay 1 - Bhubaneswar: Lingaraj Temple, Mukteshwar Temple\nDay 2 - Konark Sun Temple, Puri\nDay 3 - Jagannath Temple\nDay 4 - Raghurajpur, Chilika Lake, Departure");
        itineraryDetails.put("2107", "AMAZING OOTY & MYSORE WITH BANGALORE\n\n**************\n\nDay 1 - Bangalore: Bull Temple, Lal Bagh\nDay 2 - Mysore: Palace, Chamundi Hills\nDay 3 - Mysore to Ooty: Ooty Lake\nDay 4 - Ooty: Sim's Park, Doddabetta Peak\nDay 5 - Ooty to Bangalore");
        itineraryDetails.put("2108", "COLOURFUL RAJASTHAN\n\n**************\n\nDay 1 - Jaipur\nDay 2 - Amer Fort\nDay 3 - Jodhpur: Umaid Bhawan\nDay 4 - Mehrangarh Fort\nDay 5 - Jaisalmer: Sam Sand Dunes\nDay 6 - Travel to Udaipur\nDay 7 - City Palace, Sajjangarh\nDay 8 - Departure");
    }

    // ---------------------------------------------------------------
    // Search and sort options
    // ---------------------------------------------------------------
    public static void search_or_sort() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter one choice from below.\n1-View the packages within a particular budget\n2-Search packages by city");
        int ch = sc.nextInt();
        switch (ch) {
            case 1: new_sort_prices(); break;
            case 2: search_city();     break;
            default: System.out.println("Invalid choice.");
        }
    }

    public static void new_sort_prices() {
        String interested_in_id = "";
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want to sort packages under a fixed budget?(Type yes/no)");
        String response = sc.next();
        if (response.equalsIgnoreCase("yes")) {
            System.out.println("Enter your budget:");
            int budget = sc.nextInt();
            sc.nextLine();
            for (Map.Entry<String, Integer> entry : tourPrices.entrySet()) {
                if (entry.getValue() <= budget) {
                    displayItinerary(entry.getKey(), itineraryDetails);
                }
            }
            System.out.println("Enter the id of the package you are interested in.");
            interested_in_id = sc.nextLine();
            System.out.println("Do you wish to confirm booking for the given ID? Enter yes or no.");
            String answer = sc.nextLine();
            if (answer.equalsIgnoreCase("yes")) {
                System.out.println("Booking for package " + interested_in_id + " confirmed.");
                booking_for_id();
            } else {
                System.out.println("Displaying all the packages again.");
                short_details_each_package();
            }
        } else {
            System.out.println("Continue without Sorting");
        }
    }

    public static void search_city() {
        System.out.println("*** VIEW PACKAGES BY CITY ***");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a city name: ");
        String cityName = scanner.nextLine();
        boolean cityExists = false;

        for (Map.Entry<String, LinkedHashMap<String, String>> entry : tourDetails.entrySet()) {
            LinkedHashMap<String, String> each_details = entry.getValue();
            String citiesToVisit = each_details.get("Cities to Visit");
            if (citiesToVisit.contains(cityName)) {
                cityExists = true;
                tourId = entry.getKey();
                System.out.println("City \"" + cityName + "\" is present in tour package ID: " + tourId);
                displayItinerary(tourId, itineraryDetails);
                break;
            }
        }

        if (!cityExists) {
            System.out.println("City \"" + cityName + "\" not found in any package.");
            short_details_each_package();
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Do you wish to confirm booking for ID: " + tourId + "? Enter yes or no.");
        String answer = sc.nextLine();
        if (answer.equalsIgnoreCase("yes")) {
            System.out.println("Booking confirmed for package " + tourId + ". Proceeding to hotel bookings.");
            booking_for_id();
        } else {
            System.out.println("Displaying all packages again.");
            short_details_each_package();
        }
    }

    public static void displayItinerary(String tid, LinkedHashMap<String, String> itineraryDetails) {
        System.out.println("Itinerary for Package " + tid + ":");
        System.out.println(itineraryDetails.get(tid));
        System.out.println();
    }

    // ---------------------------------------------------------------
    // Hotel room booking using 2D array
    // ---------------------------------------------------------------
    public static void booking_for_id() {
        System.out.println("WanderLust Tours is in collaboration with the Ritz Carlton chain of luxury hotels.");
        int[][] rooms = {{0,0,0,0},{0,0,0,0},{0,0,0,0}};
        System.out.println("Initial room availability:");
        displayRooms(rooms);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter floor number (1, 2, or 3): ");
        int floor = scanner.nextInt();
        System.out.print("Enter number of rooms to book: ");
        int numRooms = scanner.nextInt();
        bookRooms(rooms, floor, numRooms);
        System.out.println("Updated room availability:");
        displayRooms(rooms);
    }

    public static void displayRooms(int[][] rooms) {
        for (int[] floor : rooms) {
            for (int room : floor) System.out.print(room + " ");
            System.out.println();
        }
    }

    public static void bookRooms(int[][] rooms, int floor, int numRooms) {
        if (floor < 1 || floor > rooms.length) { System.out.println("Invalid floor."); return; }
        int[] floorRooms = rooms[floor - 1];
        int available = 0;
        for (int room : floorRooms) if (room == 0) available++;
        if (available < numRooms) { System.out.println("Not enough rooms available."); return; }
        int booked = 0;
        for (int i = 0; i < floorRooms.length && booked < numRooms; i++) {
            if (floorRooms[i] == 0) { floorRooms[i] = 1; booked++; }
        }
        System.out.println("Rooms booked successfully.");
    }

    // ---------------------------------------------------------------
    // Price calculation with GST
    // ---------------------------------------------------------------
    public static void calc_price() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the ID of the package you have selected.");
        String chosen_id = sc.nextLine();
        int base_price = tourPrices.get(chosen_id);
        System.out.println("Base price: Rs." + base_price);
        double foodPricePerPerson = 300.0;
        System.out.println("Food price per person: Rs." + foodPricePerPerson);
        System.out.print("Enter number of members: ");
        int noOfMem = sc.nextInt();
        double nmem_price  = base_price * noOfMem;
        double taxes       = nmem_price * 0.18;
        double totalFood   = noOfMem * foodPricePerPerson;
        System.out.println("GST applied: 18%");
        totalPrice = taxes + nmem_price + totalFood;
        System.out.println("Total price: Rs." + totalPrice);
    }

    // ---------------------------------------------------------------
    // Date handling using java.time
    // ---------------------------------------------------------------
    public static void Date() {
        Scanner scanner = new Scanner(System.in);
        LocalDateTime currentDate = LocalDateTime.now();
        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy , E");
        System.out.println(currentDate.format(formatDate));
        System.out.println("Enter the start date of the tour (YYYY-MM-DD):");
        String sd = scanner.nextLine();
        LocalDate startDate = parseDate(sd);
        System.out.println("Enter the number of tour days:");
        int tourDays = scanner.nextInt();
        LocalDate endDate = startDate.plusDays(tourDays);
        sd1 = startDate.format(formatDate);
        sd2 = endDate.format(formatDate);
        System.out.println("Start Date: " + sd1);
        System.out.println("End Date: " + sd2);
    }

    private static LocalDate parseDate(String dateString) {
        try { return LocalDate.parse(dateString); }
        catch (Exception e) { return null; }
    }

    // ---------------------------------------------------------------
    // Customer details with email validation
    // ---------------------------------------------------------------
    public static void user_details() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of customer:");
        name = sc.nextLine();
        System.out.println("Enter the age:");
        age = sc.nextInt();
        System.out.println("Enter the email ID:");
        EmailId = sc.next();
        while (!EmailId.contains("@")) {
            System.out.println("Invalid email. Please enter a valid email (must contain @):");
            EmailId = sc.next();
        }
        System.out.println("Valid Email ID. Thank You!");
    }

    // ---------------------------------------------------------------
    // Final bill display
    // ---------------------------------------------------------------
    public static void disp_bill() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Tour ID for final confirmation:");
        String tid = sc.nextLine();
        System.out.println("\n**** Displaying Bill ****");
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Email      : " + EmailId);
        System.out.println("Package ID : " + tid);
        displayItinerary(tid, itineraryDetails);
        System.out.println("Start Date : " + sd1);
        System.out.println("End Date   : " + sd2);
        System.out.println("Total Bill : Rs." + totalPrice);
    }

    // ---------------------------------------------------------------
    // Admin — add or remove packages
    // ---------------------------------------------------------------
    public static void login_as_admin() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Logging in as Admin...");
        System.out.println("Enter choice:\n1 - Add new package\n2 - Remove a package");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                sc.nextLine();
                System.out.println("Enter the name of the package to add:");
                String pName = sc.nextLine();
                System.out.println("Enter a one-line description:");
                String pDesc = sc.nextLine();
                specialtyTours.put(pName, pDesc);
                System.out.println("Package added successfully.");
                System.out.println("Enter the Tour ID (e.g. 2109):");
                String newId = sc.next(); sc.nextLine();
                System.out.println("Enter the detailed itinerary:");
                String newItinerary = sc.nextLine();
                itineraryDetails.put(newId, newItinerary);
                System.out.println("New package " + newId + " added successfully.");
                break;
            case 2:
                sc.nextLine();
                System.out.println("Enter the specialty category to remove:");
                String removeName = sc.nextLine();
                specialtyTours.remove(removeName);
                System.out.println("Package removed. Current specialty tours:");
                for (Map.Entry<String, String> entry : specialtyTours.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
