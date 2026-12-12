class Main {
  public static void main(String[] args) {
    String[][] strs = new String[8][8];
    strs[1][1] = "wow";
    strs[0][1] = null;
    System.out.println(strs[1][1]);
    System.out.println(strs[0][1]);
    
    Fibobubby.main(args);

    System.out.println(0.0 / 0.0 == 0.0 / 0.0);

    double a = 4.0;
    System.out.println(a);

    Main m = new Main();
    m.test();
    Main.test();
  }

  public static boolean test() {
    System.out.println("hey");
    return false;
  }
}
