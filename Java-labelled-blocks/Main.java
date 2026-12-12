class Main {
  public static void main(String[] args) {
    test: System.out.println(1);
    test: System.out.println(2);
    // test: test: System.out.println(3);
    test: wow: System.out.println(4);
    if (true) then:
      System.out.println(5);
  }
}