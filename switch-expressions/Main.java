class Main {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    int x = in.readNextInt();
    System.out.println(switch (x) {
      case 1 -> "nice";
      default -> "idk";
    });
  }
}