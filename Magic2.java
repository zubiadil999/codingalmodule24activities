class Magic {
    void spell(String object) {
        System.out.println(object + " is levitating!");
    }
}

public class Magic2 {
    public static void main(String[] args) {
        Magic obj = new Magic();

        obj.spell("Book");
        obj.spell("Feather");
        obj.spell("Wand");
    }
}