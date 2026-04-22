public class Cerror {
    public static void main(String[] args) {
        try {
            Class.forName("E2");
        } catch (ClassNotFoundException e) {
            System.out.println("Class is not found");
        }
    }
}
