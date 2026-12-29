package ru.yandex.practicum.delivery;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final ParcelBox<StandardParcel> allStandardParcels = new ParcelBox<>(30);
    private static final ParcelBox<FragileParcel> allFragileParcels = new ParcelBox<>(30);
    private static final ParcelBox<PerishableParcel> allPerishableParcels = new ParcelBox<>(30);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    String typeOfParcel = typeMenu();
                    showSelectedParcelBox(typeOfParcel);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        String typeOfParcel = typeMenu();

        System.out.println("Вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("День отправления:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        int timeToLive = 0;
        if (typeOfParcel.equals("Скоропортящаяся")) {
            System.out.println("Срок годности в днях:");
            timeToLive = Integer.parseInt(scanner.nextLine());
        }

        switch (typeOfParcel) {
            case "Стандартная":
                StandardParcel standardParcel = new StandardParcel(weight, description, deliveryAddress, sendDay);
                addToBox(allStandardParcels, standardParcel);
                break;
            case "Хрупкая":
                FragileParcel fragileParcel = new FragileParcel(weight, description, deliveryAddress, sendDay);
                addToBox(allFragileParcels, fragileParcel );
                break;
            case "Скоропортящаяся":
                PerishableParcel perishableParcel = new PerishableParcel(weight, description, deliveryAddress, sendDay, timeToLive);
                addToBox(allPerishableParcels, perishableParcel );
                break;
            default:
                return;
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel p : allParcels) {
            p.packageItem();
            p.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int totalCost = 0;
        for (Parcel p : allParcels) {
            totalCost += p.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех доставок: " + totalCost);
    }

    // Вывод меню с типами, считывание ввода
    public static String typeMenu() {
        String typeOfParcel;
        while (true) {
            System.out.println("Напишите тип посылки (Стандартная, Хрупкая, Скоропортящаяся): ");
            typeOfParcel = scanner.nextLine();

            if (typeOfParcel.equals("Стандартная")
                    || typeOfParcel.equals("Хрупкая")
                    || typeOfParcel.equals("Скоропортящаяся")) {
                break;
            } else {
                System.out.println("Выбранный тип посылки не принимается! Выберите из доступных типов!");
            }
        }
        return typeOfParcel;
    }

    // Вывод содержимого выбранной коробки
    public static void showSelectedParcelBox(String typeOfParcel) {
        ParcelBox<? extends Parcel> selectedParcelBox;
        switch (typeOfParcel) {
            case "Стандартная":
                selectedParcelBox = allStandardParcels;
                break;
            case "Хрупкая":
                selectedParcelBox = allFragileParcels;
                break;
            case "Скоропортящаяся":
                selectedParcelBox = allPerishableParcels;
                break;
            default:
                return;
        }
        for (Parcel p : selectedParcelBox.getAllParcels()) {
            System.out.println(p.getDescription());
        }
    }

    private static <T extends Parcel> void addToBox(ParcelBox<T> box, T parcel) {
        if (box.addParcelToBox(parcel)) {
            box.addParcelToBox(parcel);
            allParcels.add(parcel);
        } else {
            System.out.println("Превышен максимальный вес коробки");
        }
    }
}
