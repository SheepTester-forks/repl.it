class Main {
  public static void main(String[] args) {
    System.out.println("1.0 / 0.0 : " + (1.0 / 0.0));
    System.out.println("1.0 / -0.0 : " + (1.0 / -0.0));

    float a = 0.0f;
    float b = 0.0f;
    float nan = a / b;
    System.out.println("nan == nan : " + (nan == nan));
    float c = 1.0f;
    System.out.println("c / a : " + (c / a));

    double A = 0.1;
    double B = 0.2;
    System.out.println("A + B : " + (A + B));
    System.out.println("A + B == 0.3 : " + (A + B == 0.3));

    System.out.println("0.0 / 0.0 == 0.0 / 0.0 : " + (0.0 / 0.0 == 0.0 / 0.0));

    Main.test();
  }

  public static void test() {
    System.out.println("[Main.test]");
    double a = 0.0 / 0.0;
    double b = 0.0 / 0.0;
    System.out.println("a == b : " + (a == b));
  }
}
