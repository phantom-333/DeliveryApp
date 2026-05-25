import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CalculateCostsTest {

    @Test
    public void standartParcelCalculateCostsForWeight_10() {
        assertThrows(IllegalArgumentException.class, () -> {
            new StandardParcel("description", -10, "address", 1);
        });
    }

    @Test
    public void standartParcelCalculateCostsForWeight0() {
        assertThrows(IllegalArgumentException.class, () -> {
            new StandardParcel("description", 0, "address", 1);
        });
    }

    @Test
    public void standartParcelCalculateCostsForWeight1() {
        StandardParcel standardParcel = new StandardParcel("description", 1, "address", 1);
        assertEquals(2, standardParcel.calculateDeliveryCost(), "Стоимость доставки не соответствует условиям ТЗ");
    }

    @Test
    public void standartParcelCalculateCostsForWeight10() {
        StandardParcel standardParcel = new StandardParcel("description", 10, "address", 1);
        assertEquals(20, standardParcel.calculateDeliveryCost(), "Стоимость доставки не соответствует условиям ТЗ");
    }


    @Test
    public void perishableParcelCalculateCostsForWeight_10() {
        assertThrows(IllegalArgumentException.class, () -> {
            new PerishableParcel("description", -10, "address", 1, 10);
        });
    }

    @Test
    public void perishableParcelCalculateCostsForWeight0() {
        assertThrows(IllegalArgumentException.class, () -> {
            new PerishableParcel("description", 0, "address", 1, 10);
        });
    }

    @Test
    public void perishableParcelCalculateCostsForWeight1() {
        PerishableParcel perishableParcel = new PerishableParcel("description", 1, "address", 1, 10);
        assertEquals(3, perishableParcel.calculateDeliveryCost(), "Стоимость доставки не соответствует условиям ТЗ");
    }

    @Test
    public void perishableParcelCalculateCostsForWeight10() {
        PerishableParcel perishableParcel = new PerishableParcel("description", 10, "address", 1, 10);
        assertEquals(30, perishableParcel.calculateDeliveryCost(), "Стоимость доставки не соответствует условиям ТЗ");
    }


    @Test
    public void fragileParcelCalculateCostsForWeight_10() {
        assertThrows(IllegalArgumentException.class, () -> {
            new FragileParcel("description", -10, "address", 1);
        });
    }

    @Test
    public void fragileParcelCalculateCostsForWeight0() {
        assertThrows(IllegalArgumentException.class, () -> {
            new FragileParcel("description", 0, "address", 1);
        });
    }

    @Test
    public void fragileParcelCalculateCostsForWeight1() {
        FragileParcel fragileParcel = new FragileParcel("description", 1, "address", 1);
        assertEquals(4, fragileParcel.calculateDeliveryCost(), "Стоимость доставки не соответствует условиям ТЗ");
    }

    @Test
    public void fragileParcelCalculateCostsForWeight10() {
        FragileParcel fragileParcel = new FragileParcel("description", 10, "address", 1);
        assertEquals(40, fragileParcel.calculateDeliveryCost(), "Стоимость доставки не соответствует условиям ТЗ");
    }

}
