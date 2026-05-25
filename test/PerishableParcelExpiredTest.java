import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelExpiredTest {

    protected static final int SEND_DAY = 5;
    protected static final int TIME_TO_LIVE = 3;
    protected static PerishableParcel perishableParcel;

    @BeforeAll
    public static void beforeAll() {
        perishableParcel = new PerishableParcel("description", 1, "address", SEND_DAY, TIME_TO_LIVE);
    }

    @Test
    public void perishableParcelExpiredFalseIfCurrentDayNegative() {
        assertFalse(perishableParcel.isExpired(Integer.MIN_VALUE));
    }

    @Test
    public void perishableParcelExpiredFalseIfCurrentDayNotExpired() {
        assertFalse(perishableParcel.isExpired(SEND_DAY + TIME_TO_LIVE - 1));
    }

    @Test
    public void perishableParcelExpiredFalseIfCurrentDayEqualTimeToLive() {
        assertFalse(perishableParcel.isExpired(SEND_DAY + TIME_TO_LIVE));
    }

    @Test
    public void perishableParcelExpiredTrueIfCurrentDayExpired_1day() {
        assertTrue(perishableParcel.isExpired(SEND_DAY + TIME_TO_LIVE + 1));
    }

    @Test
    public void perishableParcelExpiredTrueIfCurrentDayExpired_333days() {
        assertTrue(perishableParcel.isExpired(SEND_DAY + TIME_TO_LIVE + 333));
    }
}
