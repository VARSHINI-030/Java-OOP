
class vec {

    int wheel = 0;
    String color = "";
    String model = "";
    String enginecc = "";

    void move() {
        System.out.println("vechile move");
    }
}

public class Vehicle {

    public static void main(String[] args) {
        vec a = new vec();
        a.wheel = 2;
        a.color = "white";
        a.model = "v13";
        a.enginecc = "enginee 2";
        a.move();
    }
}
