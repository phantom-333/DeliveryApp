import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> untraceableParcels = new ArrayList<>();
    private static List<FragileParcel> trackableParcels = new ArrayList<>();
    private static ParcelBox<StandardParcel> standartBox = new ParcelBox<>(30);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(20);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(10);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введен некорректный формат числа");
            }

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
                    reportStatus(trackableParcels);
                    break;
                case 5:
                    printParcelsInBox();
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
        System.out.println("4 — Отследить посылку");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        int typeParcel = 0;
        String description = "";
        int weight = 0;
        String deliveryAddress = "";
        int sendDay = 0;
        System.out.print("Введите тип отправляемой посылки (1 - стандартная, 2 - хрупкая, 3 - скоропортящаяся): ");
        try {
            typeParcel = Integer.parseInt(scanner.nextLine());
            if (typeParcel < 1 || typeParcel > 3) {
                System.out.println("Выбран некорректный тип посылки, повторите отправку");
                return;
            }
            System.out.print("Введите описание груза: ");
            description = scanner.nextLine();

            System.out.print("Введите вес посылки, кг ( > 0): ");
            weight = Integer.parseInt(scanner.nextLine());

            System.out.print("Введите адрес доставки: ");
            deliveryAddress = scanner.nextLine();

            System.out.print("Введите день отправки: ");
            sendDay = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введен некорректный формат числа");
        }

        try {
            switch (typeParcel) {
                case 1:
                    StandardParcel standardParcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
                    untraceableParcels.add(standardParcel);
                    standartBox.addParcel(standardParcel);
                    break;
                case 2:
                    FragileParcel fragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                    trackableParcels.add(fragileParcel);
                    fragileBox.addParcel(fragileParcel);
                    break;
                case 3:
                    System.out.print("Введите срок до окончания годности (дней): ");
                    int timeToLive = Integer.parseInt(scanner.nextLine());
                    PerishableParcel perishableParcel =
                            new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                    untraceableParcels.add(perishableParcel);
                    perishableBox.addParcel(perishableParcel);
                    break;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректное значение: " + e.getMessage());
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : untraceableParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
        for (Parcel parcel : trackableParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int cost = 0;
        for (Parcel parcel : untraceableParcels) {
            cost += parcel.calculateDeliveryCost();
        }
        for (Parcel parcel : trackableParcels) {
            cost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставок: " + cost + " рублей");
    }

    private static void reportStatus(List<? extends Trackable> trackedShipments) {
        System.out.print("Введите адрес текущего размещения посылки: ");
        String newLocation = scanner.nextLine();
        for (Trackable tracking : trackedShipments) {
            tracking.reportStatus(newLocation);
        }
    }

    private static void printParcelsInBox() {
        System.out.print("Выберите тип упаковочной коробки (1 - для стандартных посылок, 2 - для хрупких, " +
                "3 - для скоропортящихся): ");
        int typeParcel = 0;
        try {
            typeParcel = Integer.parseInt(scanner.nextLine());
            if (typeParcel < 1 || typeParcel > 3) {
                System.out.println("Выбран некорректный тип коробки");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Введен некорректный формат числа");
            return;
        }

        System.out.println("Список посылок в коробке: ");
        switch (typeParcel) {
            case 1:
                printListItemsInBox(standartBox);
                break;
            case 2:
                printListItemsInBox(fragileBox);
                break;
            case 3:
                printListItemsInBox(perishableBox);
                break;
        }
    }

    private static void printListItemsInBox(ParcelBox<? extends Parcel> box) {
        for (Parcel parcel : box.getAllParcels()) {
            System.out.println(parcel);
        }
    }

}
