public class methodsDemo {
    int a=50;
    int b= 100;

    //structure of a method
    public int calculate() {
        if (a > b) {
            return a;
        } else {
            return b;
        }

    }
    public static void main(String[] args) {
        //creation of object
        //general syntax: class_name object_name = new class_name();
        methodsDemo s= new methodsDemo();
        //calling the method
        System.out.println(s.calculate());
    }

}



