// Two Hearts Affine Cipher. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

long long gcd(long long a, long long b) {
  while ((b > 0)) {
    long long t = (a%b);
    a = b;
    b = t;
  }
  return a;
}
long long inv(long long a) {
  for (long long i = 1; i < 26; i++) {
    if ((((a * i)%26) == 1)) {
      return i;
    }
  }
  return 0;
}
std::string aff(std::string t, long long a, long long b, long long dec) {
  std::string o = "";
  long long ia = inv(a);
  for (long long i = 0; i < (long long)t.size(); i++) {
    long long c = (long long)(unsigned char)t[i];
    if (((c >= 65) && (c <= 90))) {
      long long x = (c - 65);
      if ((dec == 0)) {
        x = (((a * x) + b)%26);
      } else {
        x = ((ia * ((x + 26) - b))%26);
      }
      o = (o + std::string(1,(char)((x + 65))));
    } else {
      o = (o + std::string(1,(char)(c)));
    }
  }
  return o;
}
int main() {
  std::string m = "EVERY DAY WITH YOU IS MY FAVOURITE DAY";
  std::string e = aff(m, 5, 8, 0);
  std::cout << e << "\n";
  std::cout << aff(e, 5, 8, 1) << "\n";
  std::string k = "";
  for (long long a = 1; a < 26; a++) {
    if ((gcd(a, 26) == 1)) {
      k = ((k + std::to_string(a)) + " ");
    }
  }
  std::cout << ("valid a: " + k) << "\n";
  return 0;
}
