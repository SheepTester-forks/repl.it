class Main {
  public static void main(String[] args) {
    byte a = 100;
    short b = a;
    float c = b;
    // int d = c;
    int d = b;
    double e = d;
    // long f = e;
    long f = d;

    float g = (float) e;
    int h = (int) f;
    int i = (int) c;
  }

  void test(String okay) {
    Object hmm = okay;
    // String ergo = hmm;
    Math ergo = (Math) hmm;
  }
}

