package io.github.risu729.mathee;

import java.util.Arrays;
import java.util.random.RandomGenerator;

public class Simulation {

  private static final int XOROSHIRO128_THRESHOLD = 29;
  private static final int XOSHIRO256_THRESHOLD = 53;

  public static void simulate(int n, int m, int trials) {
    if (n * m >= XOSHIRO256_THRESHOLD) {
      throw new IllegalArgumentException(
          "The permutation size of O is larger than the period of Xoshiro256PlusPlus.");
    }
    var algorithm = n * m < XOROSHIRO128_THRESHOLD ? "Xoroshiro128PlusPlus" : "Xoshiro256PlusPlus";

    var startTime = System.nanoTime();

    // Create the multiset O_{n,m}
    var o = new int[n * m];
    for (var i = 1; i <= n; i++) {
      Arrays.fill(o, (i - 1) * m, i * m, i);
    }

    var result =
        RandomGenerator.JumpableGenerator.of(algorithm)
            .rngs(trials)
            .parallel()
            .map(rnd -> shuffle(o, rnd))
            .mapToInt(array -> countM(array, n))
            .average()
            .orElseThrow();

    var endTime = System.nanoTime();
    System.out.printf(
        "n=%d, m=%d, trials=%d, result=%f, time=%dms%n",
        n, m, trials, result, (endTime - startTime) / 1_000_000);
    System.out.printf("(%d,%f)", m, result);
  }

  // Shuffles the array using the Fisher-Yates algorithm
  private static int[] shuffle(int[] array, RandomGenerator rnd) {
    var len = array.length;
    var copy = new int[len];
    System.arraycopy(array, 0, copy, 0, len);
    for (var i = len - 1; i > 0; i--) {
      var j = rnd.nextInt(i + 1);
      var tmp = copy[i];
      copy[i] = copy[j];
      copy[j] = tmp;
    }
    return copy;
  }

  // Count the maximum integer M
  private static int countM(int[] seq, int n) {
    var count = 0;
    for (var j : seq) {
      if (j == count + 1) {
        count++;
        if (count == n) {
          break;
        }
      }
    }
    return count;
  }
}
