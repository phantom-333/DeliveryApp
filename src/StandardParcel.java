public class StandardParcel extends Parcel {
    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public String toString() {
        return "Стандартная посылка '" + description + "', вес " + weight + "кг";
    }
}
