# Two Hearts Affine Cipher

A love-letter cipher with two secret numbers, a and b, and a key search that finds which a values are valid.

An endless HTML5 canvas page (JavaScript): it keeps cycling through examples by itself, accepts your own input, saves it in localStorage, and pauses when the tab is hidden. `?warm=N` pre-runs N frames.

The algorithm is written once and shipped in five languages in `code/` (Python, C++, Go, Java, JavaScript). `bash code/run_all.sh` runs all five and checks that they print identical output. GitHub Actions runs the same check on every push.

## What the algorithm does
Affine cipher: each letter x becomes (a*x+b) mod 26. Decryption needs the modular inverse of a, found by search; only values of a coprime to 26 work (12 keys).

Built with JavaScript, HTML5 Canvas, Python, C++, Go, Java, GitHub Actions. Author: Amer Karim.
