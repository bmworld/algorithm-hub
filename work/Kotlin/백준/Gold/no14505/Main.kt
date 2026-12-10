package 백준.Gold.no14505

fun main() {
  val str = readLine()!!
  val N = str.length
  val end = N - 1

  val ch = IntArray(N * N) { pos -> if (pos / N == pos % N) 1 else 0 }
  fun pos(l: Int, r: Int) = l * N + r

  for (l in end - 1 downTo 0) {
    for (r in l + 1..end) {
      val chld = ch[pos(l + 1, r - 1)]
      val sides = ch[pos(l, r - 1)] + ch[pos(l + 1, r)]
      ch[pos(l, r)] =
        if (str[l] == str[r]) 1 + sides
        else sides - chld
    }
  }

  print(ch[pos(0, end)])
}

/**
[IN]
aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
[OUT]
1073741823 (=2^30 -1)

[IN]
bcaabb
[OUT]
19
 */
