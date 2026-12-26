package daily.week1.Day3Interface;
interface Camera {
    void takePhoto();
}

interface Phone {
    void makeCall();
}

class Smartphone implements Camera, Phone {

    public void takePhoto() {
        System.out.println("Taking photo");
    }

    public void makeCall() {
        System.out.println("Making call");
    }
}
public class MultInheri {
    public static void main(String[] args) {

        Smartphone s = new Smartphone();

        s.takePhoto();
        s.makeCall();
    }
}
