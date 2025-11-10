create a class calculator tht overload add() methode 
2 integers, 3 integers, 2 dobles



class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator o = new Calculator();
        System.out.println("Sum " + o.add(5, 10));
        System.out.println("Sum " + o.add(5, 10, 15));
        System.out.println("Sum " + o.add(5.5, 4.5));
    }
}
