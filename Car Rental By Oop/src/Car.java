import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {

    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String carId, String brand, String model, double basePricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double calculatePrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }
}

class Customer {

    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

class Rental {

    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }
}

class CarRentalSystem {

    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int days) {

        if (car.isAvailable()) {

            car.rent();

            Rental rental = new Rental(car, customer, days);

            rentals.add(rental);

            System.out.println("\nCar rented successfully!");
        } else {
            System.out.println("\nCar is not available.");
        }
    }

    public void returnCar(Car car) {

        car.returnCar();

        Rental removeRental = null;

        for (Rental rental : rentals) {

            if (rental.getCar() == car) {
                removeRental = rental;
                break;
            }
        }

        if (removeRental != null) {
            rentals.remove(removeRental);
        }
    }

    public void showAvailableCars() {

        System.out.println("\n===== Available Cars =====");

        boolean found = false;

        for (Car car : cars) {

            if (car.isAvailable()) {

                found = true;

                System.out.println(
                        car.getCarId() + " - "
                                + car.getBrand() + " "
                                + car.getModel());
            }
        }

        if (!found) {
            System.out.println("No cars available.");
        }
    }

    public void menu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. Show Available Cars");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {

                System.out.println("Invalid Input!");

                scanner.nextLine();
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("\nEnter your name: ");
                    String customerName = scanner.nextLine();

                    showAvailableCars();

                    System.out.print("\nEnter Car ID: ");
                    String carId = scanner.nextLine();

                    System.out.print("Enter rental days: ");
                    int rentalDays = scanner.nextInt();
                    scanner.nextLine();

                    Car selectedCar = null;

                    for (Car car : cars) {

                        if (car.getCarId().equalsIgnoreCase(carId)
                                && car.isAvailable()) {

                            selectedCar = car;
                            break;
                        }
                    }

                    if (selectedCar != null) {

                        Customer customer = new Customer(
                                "CUS" + (customers.size() + 1),
                                customerName);

                        addCustomer(customer);

                        double totalPrice =
                                selectedCar.calculatePrice(rentalDays);

                        System.out.println("\n===== Rental Details =====");

                        System.out.println("Customer ID: "
                                + customer.getCustomerId());

                        System.out.println("Customer Name: "
                                + customer.getName());

                        System.out.println("Car: "
                                + selectedCar.getBrand()
                                + " "
                                + selectedCar.getModel());

                        System.out.println("Rental Days: "
                                + rentalDays);

                        System.out.println("Total Price: $"
                                + totalPrice);

                        System.out.print("\nConfirm Rental (Y/N): ");

                        String confirm = scanner.nextLine();

                        if (confirm.equalsIgnoreCase("Y")) {

                            rentCar(selectedCar, customer, rentalDays);

                        } else {

                            System.out.println("Rental Cancelled.");
                        }

                    } else {

                        System.out.println("Invalid Car ID or Car not available.");
                    }

                    break;

                case 2:

                    System.out.print("\nEnter Car ID to return: ");

                    String returnCarId = scanner.nextLine();

                    Car carToReturn = null;

                    for (Car car : cars) {

                        if (car.getCarId().equalsIgnoreCase(returnCarId)
                                && !car.isAvailable()) {

                            carToReturn = car;
                            break;
                        }
                    }

                    if (carToReturn != null) {

                        Customer customer = null;

                        for (Rental rental : rentals) {

                            if (rental.getCar() == carToReturn) {

                                customer = rental.getCustomer();
                                break;
                            }
                        }

                        returnCar(carToReturn);

                        if (customer != null) {

                            System.out.println(
                                    "Car returned successfully by "
                                            + customer.getName());

                        } else {

                            System.out.println("Car returned successfully.");
                        }

                    } else {

                        System.out.println("Invalid Car ID or Car is not rented.");
                    }

                    break;

                case 3:

                    showAvailableCars();
                    break;

                case 4:

                    System.out.println(
                            "\nThank You For Using Car Rental System!");

                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}

 class MainCar {

    public static void main(String[] args) {

        CarRentalSystem rentalSystem = new CarRentalSystem();

        rentalSystem.addCar(
                new Car("C001", "Toyota", "Camry", 60));

        rentalSystem.addCar(
                new Car("C002", "Honda", "Accord", 70));

        rentalSystem.addCar(
                new Car("C003", "Mahindra", "Thar", 150));

        rentalSystem.addCar(
                new Car("C004", "Hyundai", "Creta", 90));

        rentalSystem.menu();
    }
}