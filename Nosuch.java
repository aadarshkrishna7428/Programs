class Nosuch {
    public void display() {
        System.out.println("Java");
    }
    public static void main(String[] args) {
        Nosuch e = new Nosuch();
        try{
            e.getClass().getMethod("m1");
            System.out.println("Method Found");
        }
        catch(NoSuchMethodException e1)
        {
            System.out.println("Given Method is not Present");
        }
    }
}
