// Two Hearts Affine Cipher. Author: Amer Karim
function gcd(a, b) {
  while ((b > 0)) {
    let t = (a%b);
    a = b;
    b = t;
  }
  return a;
}
function inv(a) {
  for (let i = 1; i < 26; i++) {
    if ((((a * i)%26) == 1)) {
      return i;
    }
  }
  return 0;
}
function aff(t, a, b, dec) {
  let o = "";
  let ia = inv(a);
  for (let i = 0; i < t.length; i++) {
    let c = t.charCodeAt(i);
    if (((c >= 65) && (c <= 90))) {
      let x = (c - 65);
      if ((dec == 0)) {
        x = (((a * x) + b)%26);
      } else {
        x = ((ia * ((x + 26) - b))%26);
      }
      o = (o + String.fromCharCode((x + 65)));
    } else {
      o = (o + String.fromCharCode(c));
    }
  }
  return o;
}
function main() {
  let m = "EVERY DAY WITH YOU IS MY FAVOURITE DAY";
  let e = aff(m, 5, 8, 0);
  console.log(e);
  console.log(aff(e, 5, 8, 1));
  let k = "";
  for (let a = 1; a < 26; a++) {
    if ((gcd(a, 26) == 1)) {
      k = ((k + String(a)) + " ");
    }
  }
  console.log(("valid a: " + k));
}
main();
