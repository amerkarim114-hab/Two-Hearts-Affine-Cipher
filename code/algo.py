# Two Hearts Affine Cipher. Author: Amer Karim
def gcd(a: int, b: int) -> int:
    while b > 0:
        t = a % b
        a = b
        b = t
    return a

def inv(a: int) -> int:
    for i in range(1, 26):
        if (a * i) % 26 == 1:
            return i
    return 0

def aff(t: str, a: int, b: int, dec: int) -> str:
    o = ""
    ia = inv(a)
    for i in range(len(t)):
        c = ord(t[i])
        if c >= 65 and c <= 90:
            x = c - 65
            if dec == 0:
                x = (a * x + b) % 26
            else:
                x = (ia * (x + 26 - b)) % 26
            o = o + chr(x + 65)
        else:
            o = o + chr(c)
    return o

def main():
    m = "EVERY DAY WITH YOU IS MY FAVOURITE DAY"
    e = aff(m, 5, 8, 0)
    print(e)
    print(aff(e, 5, 8, 1))
    k = ""
    for a in range(1, 26):
        if gcd(a, 26) == 1:
            k = k + str(a) + " "
    print("valid a: " + k)

main()
