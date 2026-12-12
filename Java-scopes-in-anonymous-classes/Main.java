import java.util.ArrayList;

class Main {
  public static void main(String[] args) {
    ArrayList<Runnable> runnables = new ArrayList<Runnable>();
    for (int i = 0; i < 10; i++) {
      final int j = i;
      runnables.add(new Runnable() {
        public void run() {
          // local variables referenced from an inner class must be final or effectively final
          // System.out.println(i);
          System.out.println(j);
        }
      });
    }
    for (Runnable runnable : runnables) runnable.run();
  }
}
