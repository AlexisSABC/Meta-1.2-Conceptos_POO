import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PersonTest {
    @Test
    void testPhoneClass() {
        //Datos
        int id = 1;
        String name = "Pancracio";
        String address = "999999999";

        //Muestra
        Person person = new Person(id, name, address);

        //Validar
        assertEquals(id, person.getId());
        assertEquals(name, person.getName());
        assertEquals(address, person.getAddress());
    }
}