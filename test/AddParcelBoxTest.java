import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddParcelBoxTest {

    protected static final int MAX_WEIGHT = 10;
    protected static ParcelBox<StandardParcel> standartBox;

    @BeforeEach
    public void beforeEach() {
        standartBox = new ParcelBox<>(MAX_WEIGHT);
    }

    @Test
    public void addParcelWithWeight1kg() {
        StandardParcel parcel = new StandardParcel("description", 1, "address", 1);

        assertFalse(standartBox.getAllParcels().contains(parcel));
        standartBox.addParcel(parcel);
        assertTrue(standartBox.getAllParcels().contains(parcel));
    }

    @Test
    public void addParcelWithWeightLessMaxWeight() {
        StandardParcel parcel = new StandardParcel("description", MAX_WEIGHT - 1, "address", 1);
        standartBox.addParcel(parcel);

        assertTrue(standartBox.getAllParcels().contains(parcel));
    }

    @Test
    public void addParcelWithWeightEqualMaxWeight() {
        StandardParcel parcel = new StandardParcel("description", MAX_WEIGHT, "address", 1);
        standartBox.addParcel(parcel);

        assertTrue(standartBox.getAllParcels().contains(parcel));
    }

    @Test
    public void addParcelWithWeightMoreMaxWeight() {
        StandardParcel parcel = new StandardParcel("description", MAX_WEIGHT + 1, "address", 1);
        standartBox.addParcel(parcel);

        assertFalse(standartBox.getAllParcels().contains(parcel));
    }

    @Test
    public void addParcelWithWeightMoreMaxWeight_100kg() {
        StandardParcel parcel = new StandardParcel("description", MAX_WEIGHT + 100, "address", 1);
        standartBox.addParcel(parcel);

        assertFalse(standartBox.getAllParcels().contains(parcel));
    }
}
