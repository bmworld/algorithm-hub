package 백준.Silver.no14606


fun main() {
  val N = readLine()!!.toInt()
  print(if (N and 1 == 1) ((N - 1) / 2) * N else (N - 1) * (N / 2))
}

// 0 1 3 6 10 15 21
