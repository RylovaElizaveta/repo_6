public class Main {
    public static void main(String[] args) {
	Car car1 = new Car(1, "Toyota", "Corolla", 2020, "Red", 15000, "ABC123");
        Car car2 = new Car(2, "Honda", "Civic", 2019, "Blue", 14000, "ABC345");
        Car car3 = new Car(3, "Toyota", "Camry", 2024, "Black", 20000, "ABC657");
        Car car4 = new Car(4, "Toyota", "Rav4", 2021, "Blue", 30000, "ABC789");
        Car car5 = new Car(5, "BMW", "X5", 2019, "Black", 50000, "ABC912");
        Car car6 = new Car(6, "Kia", "Rio", 2018, "Black", 15000, "ABC913");

        Car[] allCars = {car1, car2, car3, car4, car5, car6};

        Scanner in = new Scanner(System.in);
        System.out.println("Отбор по марке машины");
        System.out.println("Введите марку машины: ");
        String brandCar = in.nextLine();
        Car[] carsByBrand = getCarByBrand(allCars, brandCar);
        if (carsByBrand.length > 0) {
            for (int i = 0; i < carsByBrand.length; i++) {
                System.out.println(carsByBrand[i].getId() + ", " + carsByBrand[i].getBrand() + ", " +
                carsByBrand[i].getModel() + ", " + carsByBrand[i].getYear() + ", " + carsByBrand[i].getColor() + ", " 
                + carsByBrand[i].getPrice() + ", " + carsByBrand[i].getRegistrationNumber());
                }
            } else {
            System.out.println("Машин " + brandCar +" не найдено.");
        }
    }
    public static Car[] getCarByBrand(Car[] cars, String brand) {
        int count = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getBrand().equals(brand)) {
                count++;
            }
        }
        Car[] result = new Car[count];
        int index = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getBrand().equals(brand)) {
                result[index] = cars[i];
                index++;
            }
        }
        return result;
    }
}
