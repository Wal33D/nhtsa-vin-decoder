package tests;

import io.github.vindecoder.offline.WMIDatabase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class WMIDatabaseTest {
    private final WMIDatabase db = new WMIDatabase();

    @Test
    void findsThreeCharacterWmis() {
        assertEquals("Honda", db.getManufacturer("1HG"));
        assertEquals("Acura", db.getManufacturer("JH4"));
        assertEquals("Toyota", db.getManufacturer("5TD"));
        assertEquals("Mercedes-Benz", db.getManufacturer("WDD"));
        assertEquals("Nissan", db.getManufacturer("3N1"));
    }

    @Test
    void unknownWmiReturnsNull() {
        assertNull(db.getManufacturer("ZZZ"));
    }

    @Test
    void lookupIsCaseInsensitive() {
        assertEquals("Honda", db.getManufacturer("1hg"));
    }
}
