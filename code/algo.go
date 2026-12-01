// Two Hearts Affine Cipher. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func gcd(a int, b int) int {
  for (b > 0) {
    t := (a%b)
    a = b
    b = t
  }
  return a
}
func inv(a int) int {
  for i := 1; i < 26; i++ {
    if (((a * i)%26) == 1) {
      return i
    }
  }
  return 0
}
func aff(t string, a int, b int, dec int) string {
  o := ""
  ia := inv(a)
  for i := 0; i < len(t); i++ {
    c := int(t[i])
    if ((c >= 65) && (c <= 90)) {
      x := (c - 65)
      if (dec == 0) {
        x = (((a * x) + b)%26)
      } else {
        x = ((ia * ((x + 26) - b))%26)
      }
      o = (o + string(rune((x + 65))))
    } else {
      o = (o + string(rune(c)))
    }
  }
  return o
}
func main() {
  m := "EVERY DAY WITH YOU IS MY FAVOURITE DAY"
  e := aff(m, 5, 8, 0)
  fmt.Println(e)
  fmt.Println(aff(e, 5, 8, 1))
  k := ""
  for a := 1; a < 26; a++ {
    if (gcd(a, 26) == 1) {
      k = ((k + strconv.Itoa(a)) + " ")
    }
  }
  fmt.Println(("valid a: " + k))
}

var _ = strconv.Itoa
