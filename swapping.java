public class swapping {
    public static void main(String[]args) {
        int a = 10, b = 20;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("Value swapping are:.."+a+" "+b);
    }
}

/* Another Logic

public class swapping {
    public static void main(String[] args) {
      int a = 10, b = 20;

      a = a * b;
      b = a / b;
      a = a / b;

      System.out.println("Swapping another logic  "+a+" "+b);
    }
}*/