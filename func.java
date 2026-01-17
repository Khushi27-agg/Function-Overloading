class Marks {
    public void value() {
        System.out.println("This method displays a general message about student marks.");
    }

    public void value(int n) {
        System.out.println("This overloaded method receives marks: " + n);
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Function Overloading");
        Marks obj = new Marks();
        obj.value();
        obj.value(9);
    }
}
