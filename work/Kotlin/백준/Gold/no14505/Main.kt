package 백준.Gold.no14505

const val PAL = 1
fun main() {
  val str = readLine()!!
  val N = str.length
  val end = N - 1

  val cnter = IntArray(N * N) { pos -> if (pos / N == pos % N) 1 else 0 }
  fun pos(l: Int, r: Int) = l * N + r

  for (l in 0 until end)
    for (r in end downTo l + 1) if (str[l] == str[r]) cnter[pos(l, r)] = PAL

  var ans = N
  for (l in end - 1 downTo 0) {
    for (r in l + 1..end) {
      val pal = cnter[pos(l, r)]
      val isPal = pal == PAL

      val chld = cnter[pos(l + 1, r - 1)]
      val subt = if (isPal) 0 else chld
      val add = cnter[pos(l, r - 1)] + cnter[pos(l + 1, r)]
      cnter[pos(l, r)] += add - subt

      if (isPal) ans += PAL + chld
    }
  }

  print(ans)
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

private fun printArr(arr: IntArray, N: Int) {
  repeat(N) { r ->
    repeat(N) { c ->
      print("${arr[r * N + c]} ")
    }
    println()
  }
}
//// ======================================================================
//printArr(cnt, N)
//// ======================================================================
////      println("[$l, $r] pal=$pal, add=$add, subt=$subt, in=$chld")
