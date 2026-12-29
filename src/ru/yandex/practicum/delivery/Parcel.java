package ru.yandex.practicum.delivery;

public abstract class Parcel {
    private int weight;
    private String description;
    private String deliveryAddress;
    private int sendDay;
    private final int deliveryCost;

    public Parcel(int weight, String description, String deliveryAddress, int sendDay, int deliveryCost) {
        this.weight = weight;
        this.description = description;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.deliveryCost = deliveryCost;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }

    public void setSendDay(int sendDay) {
        this.sendDay = sendDay;
    }

    // Упаковать
    public void packageItem() {
        System.out.println("Посылка " + description + " упакована.");
    }

    // Доставить
    public void deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress + ".");
    }

    // Вычислить стоимость доставки
    public int calculateDeliveryCost() {
        return deliveryCost * weight;
    }
}
