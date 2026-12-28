package 백준.Silver.no14607

fun main() {
  val N = readLine()!!.toLong()
  print(if (N and 1 == 1L) ((N - 1) / 2) * N else (N - 1) * (N / 2))
}

// 0 1 3 6 10 15 21

/**
[I]
1000000000
[O]
499999999500000000
 */
