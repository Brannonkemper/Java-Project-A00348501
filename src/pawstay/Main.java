package pawstay;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {

    private static Owner owner;
    private static PawStay pawStay;

    public static void main(String[] args) {
        System.out.println("=== PawStay Kennel Management ===\n");

        if (args.length > 0 && args[0].equals("--all")) {
            runAll();
            return;
        }

        Scanner in = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine().strip();
            System.out.println();
            switch (choice) {
                case "1" -> owner = us1RegisterOwner();
                case "2" -> us2RegisterPets(owner());
                case "3" -> us3PetTypes(owner());
                case "4" -> us4Vaccinations(owner());
                case "5" -> us8RoomTypes();
                case "6" -> pawStay = us5to7Bookings(owner());
                case "7" -> us9CarePlans(pawStay());
                case "8" -> us10and11Billing(pawStay());
                case "9" -> us12Search(pawStay());
                case "10" -> us13Invoice(owner(), pawStay());
                case "11" -> us14CallByValue(owner(), pawStay());
                case "12" -> runAll();
                case "0" -> running = false;
                default -> System.out.println("Please choose a number from the menu\n");
            }
        }
        System.out.println("Goodbye from PawStay!");
    }

    private static void printMenu() {
        System.out.println("""
                ----------- MENU -----------
                 1  US1   Register an owner
                 2  US2   Register pets
                 3  US3   Dogs, cats and birds
                 4  US4   Vaccinations
                 5  US8   Room types
                 6  US5-7 Book a stay
                 7  US9   Daily care plans
                 8  US10-11 Billing and summaries
                 9  US12  Search guests
                10  US13  Invoice
                11  US14  Call-by-value
                12  Run everything
                 0  Exit
                ----------------------------""");
        System.out.print("Choose: ");
    }

    private static void runAll() {
        owner = us1RegisterOwner();
        us2RegisterPets(owner);
        us3PetTypes(owner);
        us4Vaccinations(owner);
        us8RoomTypes();
        pawStay = us5to7Bookings(owner);
        us9CarePlans(pawStay);
        us10and11Billing(pawStay);
        us12Search(pawStay);
        us13Invoice(owner, pawStay);
        us14CallByValue(owner, pawStay);
    }

    private static Owner owner() {
        if (owner == null) {
            owner = us1RegisterOwner();
        }
        return owner;
    }

    private static PawStay pawStay() {
        if (pawStay == null) {
            pawStay = us5to7Bookings(owner());
        }
        return pawStay;
    }

    // US1: Register an owner (immutable type + defensive copying)
   
    private static Owner us1RegisterOwner() {
        System.out.println("--- US1: Register an owner ---");

        List<String> contacts = new ArrayList<>();
        contacts.add("Mary Murphy 087 111 2222");
        contacts.add("John Murphy 086 333 4444");

        Owner owner = new Owner("Sean Murphy", "087 123 4567", contacts);
        System.out.println("Created:  " + owner);

   
        contacts.add("STRANGER 000 000 0000");
        System.out.println("After changing the ORIGINAL list:  " + owner.getEmergencyContacts());

        
        List<String> fromGetter = owner.getEmergencyContacts();
        fromGetter.clear();
        System.out.println("After clearing the RETURNED list:  " + owner.getEmergencyContacts());

       
        try {
            new Owner("", "087 123 4567", List.of());
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected bad owner: " + e.getMessage());
        }

        // An owner with no emergency contacts used to crash with a NullPointerException
        Owner noContacts = new Owner("Aoife Kelly", "085 765 4321", null);
        System.out.println("Owner with no contacts:  " + noContacts);

        System.out.println();
        return owner;
    }

    
    // For register pets with fewer or full details

   
    private static void us2RegisterPets(Owner owner) {
        System.out.println("--- US2: Register pets ---");

        // Fix: Pet is abstract now, so we register Dogs instead of plain Pets.
        // The overloaded constructors still chain through Pet's this(...) calls.
        Pet quick = new Dog("Biscuit");                                   // name only
        Pet partial = new Dog("Luna", "Border Collie");                   // name + breed
        Pet full = new Dog("Rex", "German Shepherd", 34.5, owner, 3);     // full details

        System.out.println("Name only:     " + quick + "  complete? " + quick.hasFullDetails());
        System.out.println("Name + breed:  " + partial + "  complete? " + partial.hasFullDetails());
        System.out.println("Full details:  " + full + "  complete? " + full.hasFullDetails());

        // Encapsulation weight can only change through the validated setter.
        full.setWeightKg(35.2);
        System.out.println("Rex weighed again: " + full.getWeightKg() + " kg");
        try {
            full.setWeightKg(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected bad weight: " + e.getMessage());
        }

        System.out.println();
    }

    // US3: Dog, Cat and Bird each have their own care needs
    // (inheritance, super() vs super., overriding, polymorphism)
    private static void us3PetTypes(Owner owner) {
        System.out.println("--- US3: Dogs, cats and birds ---");

        // POLYMORPHISM: the list's type is Pet, but each object is a Dog, Cat or Bird.
        // At runtime Java calls the OVERRIDDEN version of describe() and careNeeds().
        List<Pet> guests = new ArrayList<>();
        guests.add(new Dog("Rex", "German Shepherd", 34.5, owner, 3));
        guests.add(new Dog("Biscuit"));
        guests.add(new Cat("Misty", "Persian", 4.2, owner, true));
        guests.add(new Bird("Kiwi", "African Grey", 0.4, owner, true));

        for (Pet pet : guests) {
            System.out.println(pet.describe());
            System.out.println("   Care: " + pet.careNeeds());
        }

        try {
            new Dog("Lazy", "Basset Hound", 25, owner, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected dog: " + e.getMessage());
        }

        System.out.println();
    }

    // US4: Record a pet's vaccinations in one call (varargs)
    private static void us4Vaccinations(Owner owner) {
        System.out.println("--- US4: Record vaccinations ---");

        Dog rex = new Dog("Rex", "German Shepherd", 34.5, owner, 3);

        rex.addVaccinations();                                        // zero arguments is allowed
        rex.addVaccinations("Rabies");                                // one argument
        rex.addVaccinations("Distemper", "Parvovirus", "Kennel Cough"); // many arguments
        System.out.println("Rex's vaccinations: " + rex.getVaccinations());

        // You can also pass an array, because varargs IS an array underneath
        String[] catVaccines = {"Cat Flu", "Feline Leukaemia"};
        Cat misty = new Cat("Misty", "Persian", 4.2, owner, true);
        misty.addVaccinations(catVaccines);
        System.out.println("Misty's vaccinations: " + misty.getVaccinations());

        System.out.println("Is Rex protected against Kennel Cough? " + rex.isVaccinatedAgainst("Kennel Cough"));
        System.out.println("Is Misty protected against Rabies? " + misty.isVaccinatedAgainst("Rabies"));

        try {
            rex.addVaccinations("Leptospirosis", " ");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected vaccine: " + e.getMessage());
        }
        System.out.println("Rex's vaccinations after the rejected call: " + rex.getVaccinations());

        System.out.println();
    }

    private static void us8RoomTypes() {
        System.out.println("--- US8: Room types ---");

        for (RoomType type : RoomType.values()) {
            System.out.printf("%-9s %-22s EUR %.2f per night, 7 nights = EUR %.2f%n",
                    type, type.getLabel(), type.getNightlyRate(), type.costFor(7));
        }

        RoomType chosen = RoomType.valueOf("DELUXE");
        System.out.println("Chosen: " + chosen.getLabel() + " (position " + chosen.ordinal() + ")");
        System.out.println("Does a LARGE dog fit a STANDARD kennel? " + RoomType.STANDARD.fits(Size.LARGE));
        System.out.println("Does a LARGE dog fit a SUITE? " + RoomType.SUITE.fits(Size.LARGE));

        System.out.println();
    }

    private static PawStay us5to7Bookings(Owner owner) {
        System.out.println("--- US5, US6, US7: Book a stay ---");

        PawStay pawStay = new PawStay();
        LocalDate today = LocalDate.now();

        Dog rex = new Dog("Rex", "German Shepherd", 34.5, owner, 3);
        Cat misty = new Cat("Misty", "Persian", 4.2, owner, true);
        Bird kiwi = new Bird("Kiwi", "African Grey", 0.4, owner, true);

        try {
            Booking b1 = pawStay.book(rex, RoomType.SUITE, today.plusDays(2), 5);
            System.out.println("Booked by nights:  " + b1);

            Booking b2 = pawStay.book(misty, RoomType.STANDARD, today.plusDays(1), today.plusWeeks(2));
            System.out.println("Booked by dates:   " + b2);

            Booking b3 = pawStay.book(kiwi, RoomType.STANDARD, today, 3);
            System.out.println("Booked today:      " + b3);
        } catch (KennelFullException e) {
            System.out.println("Kennel full: " + e.getMessage());
        }

        try {
            pawStay.book(new Dog("Bruno", "Rottweiler", 45.0, owner, 2), RoomType.SUITE, today, 2);
        } catch (KennelFullException e) {
            System.out.println("Kennel full: " + e.getMessage());
        }

        try {
            pawStay.book(new Dog("Max", "Labrador", 30.0, owner, 2), RoomType.STANDARD, today, 2);
        } catch (InvalidBookingException e) {
            System.out.println("Invalid booking: " + e.getMessage());
        } catch (KennelFullException e) {
            System.out.println("Kennel full: " + e.getMessage());
        }

        try {
            pawStay.book(new Cat("Tom"), RoomType.STANDARD, today.plusDays(5), today.plusDays(3));
        } catch (InvalidBookingException | KennelFullException e) {
            System.out.println("Invalid booking: " + e.getMessage());
        }

        try {
            pawStay.book(new Cat("Tom"), RoomType.STANDARD, today, 0);
        } catch (InvalidBookingException | KennelFullException e) {
            System.out.println("Invalid booking: " + e.getMessage());
        }

        System.out.println("Kennels:");
        for (Kennel kennel : pawStay.getKennels()) {
            System.out.println("   " + kennel);
        }

        System.out.println();
        return pawStay;
    }

    private static void us9CarePlans(PawStay pawStay) {
        System.out.println("--- US9: Daily care plans ---");

        for (Booking booking : pawStay.getBookings()) {
            Pet pet = booking.getPet();
            System.out.println(pet.getName() + " -> " + CarePlanner.dailyPlan(pet));
            System.out.println("   Room extras: " + CarePlanner.roomExtras(booking.getKennel().getRoomType()));
        }
        System.out.println("Small dog -> " + CarePlanner.dailyPlan(new Dog("Pip", "Jack Russell", 6.5, null, 2)));
        System.out.println("Garden cat -> " + CarePlanner.dailyPlan(new Cat("Ginger", "Tabby", 5.0, null, false)));

        System.out.println();
    }

    private static void us10and11Billing(PawStay pawStay) {
        System.out.println("--- US10 + US11: Billing and booking summaries ---");

        List<Billable> items = new ArrayList<>(pawStay.getBookings());
        items.add(ExtraService.grooming());
        items.add(ExtraService.vetCheck());

        for (Billable item : items) {
            System.out.printf("%-45s base EUR %7.2f  with VAT EUR %7.2f%n",
                    item.billingDescription(), item.basePrice(), item.priceWithVat());
        }
        System.out.printf("Total with VAT: EUR %.2f%n", Billable.total(items));

        Booking first = pawStay.getBookings().get(0);
        BookingSummary summary = first.summary();
        System.out.println("Record toString(): " + summary);
        System.out.println("Accessors: " + summary.petName() + ", " + summary.roomType() + ", long stay? " + summary.isLongStay());
        System.out.println("Equal records? " + summary.equals(first.summary()));

        Object obj = summary;
        if (obj instanceof BookingSummary(String name, var in, var out, RoomType room, double cost)) {
            System.out.println("Record pattern: " + name + " stays " + in + " to " + out + " in " + room + " for EUR " + cost);
        }

        try {
            new ExtraService("Nail clipping", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected service: " + e.getMessage());
        }

        System.out.println();
    }

    private static void us12Search(PawStay pawStay) {
        System.out.println("--- US12: Search guests ---");

        Predicate<Pet> isDog = pet -> pet instanceof Dog;
        Predicate<Pet> isHeavy = pet -> pet.getWeightKg() > 4;

        // minNights is effectively final, so the lambda can use it. Changing it later would not compile.
        int minNights = 4;
        Predicate<Booking> longStay = booking -> booking.nights() >= minNights;

        System.out.println("Dogs: " + pawStay.findGuests(isDog).stream().map(Pet::getName).toList());

        System.out.println("Not dogs: " + pawStay.findGuests(isDog.negate()).stream().map(Pet::getName).toList());
        System.out.println("Not dogs AND over 4 kg: " + pawStay.findGuests(isDog.negate().and(isHeavy)).stream().map(Pet::getName).toList());
        System.out.println("Dogs OR under 4 kg: " + pawStay.findGuests(isDog.or(isHeavy.negate())).stream().map(Pet::getName).toList());

        System.out.println("Stays of " + minNights + "+ nights:");
        pawStay.findBookings(longStay).forEach(System.out::println);

        List<String> upperNames = pawStay.findGuests(pet -> true).stream()
                .map(Pet::getName)
                .map(String::toUpperCase)
                .toList();
        System.out.println("All guests (method refs): " + upperNames);

        System.out.println();
    }

    private static void us13Invoice(Owner owner, PawStay pawStay) {
        System.out.println("--- US13: Invoice ---");

        var items = new ArrayList<Billable>(pawStay.getBookings());
        items.add(ExtraService.grooming());
        System.out.println(Invoice.build(owner, items));

        System.out.println();
    }

    private static void us14CallByValue(Owner owner, PawStay pawStay) {
        System.out.println("--- US14: Call-by-value and defensive copying ---");

        int nights = 3;
        addANight(nights);
        System.out.println("Primitive after addANight(): " + nights);

        Dog rex = new Dog("Rex", "German Shepherd", 34.5, owner, 3);
        swapForAnotherDog(rex);
        System.out.println("Reference after swapForAnotherDog(): " + rex.getName());

        changeWeight(rex);
        System.out.println("Object after changeWeight(): " + rex.getName() + " now weighs " + rex.getWeightKg() + " kg");

        Kennel[] copy = pawStay.getKennels();
        copy[0] = null;
        System.out.println("Changed our copy of the kennel array. PawStay's kennel 1 is still: " + pawStay.getKennels()[0]);

        System.out.println();
    }

    private static void addANight(int nights) {
        nights++;
    }

    private static void swapForAnotherDog(Pet pet) {
        pet = new Dog("Imposter");
    }

    private static void changeWeight(Pet pet) {
        pet.setWeightKg(40.0);
    }
}
