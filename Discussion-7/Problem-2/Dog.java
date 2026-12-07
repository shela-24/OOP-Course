class Dog {

    // Attributes
    String name;
    int age;
    String breed;

    // Constructor
    Dog(String name, int age, String breed) {

        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    // Method to bark
    void bark() {
        System.out.println(name + " is barking: Woof Woof!");
    }

    // Method to spin
    void spin() {
        System.out.println(name + " is spinning.");
    }

    // Method to run
    void run() {
        System.out.println(name + " is running.");
    }

    // Display dog information
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Breed: " + breed);
    }

    public static void main(String[] args) {

        Dog d1 = new Dog("Tommy", 3, "German Shepherd");

        d1.displayInfo();
        d1.bark();
        d1.spin();
        d1.run();
    }
}