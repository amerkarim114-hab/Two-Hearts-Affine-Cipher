// Two Hearts Affine Cipher. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static long gcd(long a, long b) {
  while ((b > 0L)) {
    long t = (a%b);
    a = b;
    b = t;
  }
  return a;
}
static long inv(long a) {
  for (long i = 1L; i < 26L; i++) {
    if ((((a * i)%26L) == 1L)) {
      return i;
    }
  }
  return 0L;
}
static String aff(String t, long a, long b, long dec) {
  String o = "";
  long ia = inv(a);
  for (long i = 0; i < t.length(); i++) {
    long c = (long)t.charAt((int)(i));
    if (((c >= 65L) && (c <= 90L))) {
      long x = (c - 65L);
      if ((dec == 0L)) {
        x = (((a * x) + b)%26L);
      } else {
        x = ((ia * ((x + 26L) - b))%26L);
      }
      o = (o + String.valueOf((char)((x + 65L))));
    } else {
      o = (o + String.valueOf((char)(c)));
    }
  }
  return o;
}
public static void main(String[] args) {
  String m = "EVERY DAY WITH YOU IS MY FAVOURITE DAY";
  String e = aff(m, 5L, 8L, 0L);
  System.out.println(e);
  System.out.println(aff(e, 5L, 8L, 1L));
  String k = "";
  for (long a = 1L; a < 26L; a++) {
    if ((gcd(a, 26L) == 1L)) {
      k = ((k + String.valueOf(a)) + " ");
    }
  }
  System.out.println(("valid a: " + k));
}
}
