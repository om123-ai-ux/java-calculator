package in.student;


public class Main {
    public static void main(String[] args) {
        Calculator cal = new Calculator();

        System.out.println("Java Calculator: ");

        System.out.println("Addition : ");
        System.out.println(cal.add(3,4));

        System.out.println("Substraction : ");
        System.out.println(cal.sub(2,3));

        System.out.println("Multiplication : ");
        System.out.println(cal.mul(4,5));

        System.out.println("Division : ");
        System.out.println(cal.div(4,2));

    }
}