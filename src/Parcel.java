import java.sql.SQLOutput;
import java.util.Objects;

public abstract class Parcel {
    private static final int BASE_COST = 2;
    protected int costPerType = BASE_COST;
    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Описание посылки не может быть пустым или nill");
        }
        if (weight <= 0) {
            throw new IllegalArgumentException("Вес посылки должен быть больше 0 кг");
        }
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Адрес доставки не может быть пустым или nill");
        }
        if (sendDay < 1) {
            throw new IllegalArgumentException("День отправки должен быть больше или равен 1");
        }
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Parcel parcel = (Parcel) o;
        return weight == parcel.weight && sendDay == parcel.sendDay && Objects.equals(description, parcel.description) && Objects.equals(deliveryAddress, parcel.deliveryAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public String toString() {
        return "Parcel{" +
                "description='" + description + '\'' +
                ", weight=" + weight +
                '}';
    }

    public void packageItem() {
        System.out.println("Посылка " + description + " упакована");
    }

    public void deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress);
    }

    public int calculateDeliveryCost() {
        return weight * costPerType;
    }
}
