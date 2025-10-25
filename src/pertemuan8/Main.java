package pertemuan8;

public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Buddy", 3, "Golden Retriever");
        Animal animal1 = new Animal("Ciki", 5);
        Cat cat1 = new Cat("Kitty", 2, "Short Hair");

        dog1.makan();
        System.out.println("Jenis: " + dog1);

        dog1.menggonggong();
        cat1.mengeong();

        System.out.println(dog1);


    }
}
