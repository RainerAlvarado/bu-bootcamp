import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactTest
{
    private Contact contact;

    @BeforeEach
    void setUp()
    {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructor_validFields_createsContact()
    {
        assertNotNull(contact);
    }

    @Test
    void getName_afterConstruction_returnsName()
    {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void getPhone_afterConstruction_returnsPhone()
    {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void toString_validContact_returnsNamePipePhone()
    {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
    }

    @Test
    void toString_validContact_containsNameAndPhone()
    {
        String text = contact.toString();

        assertTrue(text.contains(contact.getName()));
        assertTrue(text.contains(contact.getPhone()));
    }

    @Test
    void getPhone_twoContactsWithSameName_areIndependent()
    {
        Contact other = new Contact("Ada Lovelace", "+1 518 555 0199");

        assertEquals(contact.getName(), other.getName());
        assertNotEquals(contact.getPhone(), other.getPhone());
        assertEquals("+1 617 555 0101", contact.getPhone());
        assertNotSame(contact, other);
    }

    @Test
    void toString_differentContact_usesItsOwnFields()
    {
        Contact other = new Contact("Grace Hopper", "+1 518 555 0142");

        assertEquals("Grace Hopper | +1 518 555 0142", other.toString());
    }
}
