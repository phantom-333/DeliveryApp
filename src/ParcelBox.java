import java.util.ArrayList;
import java.util.List;

public class ParcelBox <T extends Parcel> {
    protected List<T> packedParcels;
    protected int maxWeight;
    protected int weight;

    public ParcelBox(int maxWeight) {
        if (maxWeight < 1) {
            throw new IllegalArgumentException("Максимальный вес коробки с посылками должен быть больше 0 кг");
        }
        this.maxWeight = maxWeight;
        weight = 0;
        packedParcels = new ArrayList<>();
    }

    public void addParcel(T parcel) {
        if ((weight + parcel.weight) > maxWeight) {
            System.out.println("Превышен максимальный вес коробки, добавление " + parcel.description + " невозможно");
            return;
        }
        packedParcels.add(parcel);
        weight += parcel.weight;
    }

    public List<T> getAllParcels() {
        return packedParcels;
    }
}
