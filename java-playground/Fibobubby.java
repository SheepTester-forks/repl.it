public class Fibobubby {

  public static int fibobibo(int nth) {
    return nth <= 2 ? 1 : fibobibo(nth - 1) + fibobibo(nth - 2);
  }

  public static void main(String[] args) {
    System.out.println(fibobibo(10));
  }

}