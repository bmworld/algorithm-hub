package 백준.Silver.no14606


fun main() {
  val N = readLine()!!.toInt()

  var ans = 0
  fun divide(x: Int) {
    if (x <= 1) return
    val a = x / 2
    val b = (x + 1) / 2
    val dophamin = a * b
    ans += dophamin
    divide(a)
    divide(b)
  }
  divide(N)
  print(ans)
}
