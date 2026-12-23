import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
}
