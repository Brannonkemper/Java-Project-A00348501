package pawstay;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== PawStay Kennel Management ===\n");
        Owner owner = us1RegisterOwner();
        us2RegisterPets(owner);
        us3PetTypes(owner);
        us4Vaccinations(owner);
        us8RoomTypes();
        us5to7Bookings(owner);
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

    private static void us5to7Bookings(Owner owner) {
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
    }
}
