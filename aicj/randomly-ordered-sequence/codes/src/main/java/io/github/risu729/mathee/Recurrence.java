package io.github.risu729.mathee;

public class Recurrence {

  private static final double[] memo = new double[100];

  public static void calculate(int n) {
    System.out.printf("n=%d, m=1, result=%.14f%n", n, calcInternal(n));
  }

  private static double calcInternal(int n) {
    var memoIndex = n - 1;
    if (memo[memoIndex] != 0) {
      return memo[memoIndex];
    }
    if (n == 1) {
      memo[memoIndex] = 1;
      return 1;
    }
    var sum = calcInternal(n - 1) + 1;
    for (int i = 1; i < n; i++) {
      sum += calcInternal(i);
    }
    var result = sum / n;
    memo[memoIndex] = result;
    return result;
  }
}
