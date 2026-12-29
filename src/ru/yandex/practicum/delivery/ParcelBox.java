package ru.yandex.practicum.delivery;
import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
    private final ArrayList<T> parcels = new ArrayList<>();
    private final int maxBoxWeight;

    public ParcelBox(int sizeOfParcelBox) {
        this.maxBoxWeight = sizeOfParcelBox;
    }

    public boolean addParcelToBox(T newParcel) {
        if (getCurrentBoxWeight() + newParcel.getWeight() > maxBoxWeight) {
            System.out.println("Превышен максимальный вес");
            return false;
        } else  {
            parcels.add(newParcel);
            System.out.println("Посылка добавлена");
            return true;
        }
    }
    public ArrayList<T> getAllParcels() {
        return new ArrayList<>(parcels);
    }

    public int getCurrentBoxWeight() {
        int currentBoxWeight = 0;
        for(T parcel : parcels) {
            currentBoxWeight += parcel.getWeight();
        }
        return currentBoxWeight;
    }
}
