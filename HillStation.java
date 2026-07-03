class HillStation {
    public void location() {
        System.out.println("Hill stations are beautiful places.");
    }
}

class Manali extends HillStation {
    public void location() {
        System.out.println("Manali is in Himachal Pradesh.");
    }
}

class Mussoorie extends HillStation {
    public void location() {
        System.out.println("Mussoorie is in Uttarakhand.");
    }
}

class Gulmarg extends HillStation {
    public void location() {
        System.out.println("Gulmarg is in Jammu and Kashmir.");
    }
}

public class HillStationDemo {
    public static void main(String[] args) {
        HillStation h;

        h = new Manali();
        h.location();

        h = new Mussoorie();
        h.location();

        h = new Gulmarg();
        h.location();
    }
}