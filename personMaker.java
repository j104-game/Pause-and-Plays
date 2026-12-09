class personMaker {
    public static void main(String[] args) {

        person person1 = new person("Josh", 20);
        person person2 = new person("Alex", 25);

        System.out.println(person1.sayHi());
        System.out.println(person2.sayHi());
    }
}