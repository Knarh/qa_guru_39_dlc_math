public class Math {
    public static void main(String[] args) {
        int a, b;
        double c;

        //0) применить несколько арифметических операций ( + , -, * , /) над двумя примитивами типа int
        a = 5;
        b = 5275;
        System.out.println(a+b);
        System.out.println(b-a);
        System.out.println(a*b);
        b = 5;
        System.out.println(a/b);

        //1) применить несколько арифметических операций над int и double в одном выражении
        c = 3.14;
        System.out.println(c+b*a);

        //2) применить несколько логических операций ( < , >, >=, <= )
        System.out.println(a < b - c );
        System.out.println(a > b / c);
        System.out.println(a >= b * c);
        System.out.println(a <= b + c);

        //3) прочитать про диапазоны типов данных для вещественных и
        //чисел с плавающей точкой (какие максимальные и минимальные значения есть, как их получить) и переполнение

        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.MAX_VALUE);

        System.out.println(Double.MIN_VALUE);
        System.out.println(Double.MAX_VALUE);

        //4) получить переполнение при арифметической операции
        float z = Float.MAX_VALUE * 2;
        System.out.println(z);
        float z2 = -Float.MAX_VALUE * 2;
        System.out.println(z2);
        double x = Double.MAX_VALUE * 2;
        System.out.println(x);
        double y = -Double.MAX_VALUE * 2;
        System.out.println(y);
    }
}
