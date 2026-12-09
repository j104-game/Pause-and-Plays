class carMaker {
    public static void main(String[] args) {

        car car1 = new car("Toyota", 2020);
        car car2 = new car("Honda", 2022);
        car car3 = new car("Ford", 2018);

        car1.describeCar();
        car2.describeCar();
        car3.describeCar();
    }
}