package 백준.Gold.no14505

fun main() {
  val str = readLine()!!
  val N = str.length

  var ans = N // 최대 2^10-1

  fun find(s: Int, e: Int) {
    for (l in s until e)
      for (r in e downTo l + 1) if (str[l] == str[r]) {
        ans += r - l
        println("[$s~$e] > [$l, $r] ans += ${r - l} ")
        find(l + 1, r - 1)
      }
  }


  find(0, N - 1)
  print(ans)
}

/**
[IN]
aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
[OUT]
1,073,741,823 (=2^30 -1)
 */
