package ru.yandex.practicum.delivery;
public class PerishableParcel extends Parcel {
    protected int timeToLive;

    public PerishableParcel(int weight, String description, String deliveryAddress, int sendDay, int timeToLive) {
        super(weight, description, deliveryAddress, sendDay, 3);
        this.timeToLive = timeToLive;
    }

    public boolean isExpired(int currentDay) {
        return currentDay > this.timeToLive + getSendDay();
    }
}
