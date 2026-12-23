import java.util.*;

public class ContactManager
{
    public static void main(String[] args)
    {
        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 518 555 0142"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+1 212 555 0167"));
        contacts.put("Katherine Johnson", new Contact("Katherine Johnson", "+1 757 555 0118"));
        contacts.put("Dennis Ritchie", new Contact("Dennis Ritchie", "+1 908 555 0193"));
        contacts.put("Margaret Hamilton", new Contact("Margaret Hamilton", "+1 617 555 0175"));

        // Step 5: look up a contact
        printLookup(contacts, "Ada Lovelace");
        printLookup(contacts, "Linus Torvalds");

        // Step 6: print sorted list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println();
        System.out.println("=== All Contacts ===");

        for (Contact contact : sorted)
        {
            System.out.println(contact);
        }

        System.out.println();
        System.out.println("Total contacts: " + sorted.size());
    }

    // Looks up one contact by name and prints the result
    public static void printLookup(HashMap<String, Contact> contacts, String name)
    {
        System.out.println("Looking up: " + name);

        Contact found = contacts.get(name);

        if (found == null)
        {
            System.out.println("Contact not found.");
        }
        else
        {
            System.out.println("Found: " + found);
        }

        System.out.println();
    }
}
