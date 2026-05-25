import java.util.Objects;

public class PerishableParcel extends Parcel {
    private static final int BASE_COST = 3;
    protected int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        if (timeToLive < 1) {
            throw new IllegalArgumentException("Срок годности не может быть меньше 1 дня");
        }
        this.timeToLive = timeToLive;
        costPerType = BASE_COST;
    }

    public boolean isExpired(int currentDay) {
        if (currentDay < sendDay) {
            currentDay = sendDay;
        }
        return (sendDay + timeToLive) < currentDay;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PerishableParcel that = (PerishableParcel) o;
        return timeToLive == that.timeToLive;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), timeToLive);
    }

    @Override
    public String toString() {
        return "Скоропортящаяся посылка '" + description + "', вес " + weight + "кг";
    }
}
