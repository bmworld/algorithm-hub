package 백준.Silver.no13699

fun main() {
  val N = readLine()!!.toInt()
  val a = LongArray(1 + N)
  a[0] = 1
  repeat(N) {
    val t = it + 1
    var acc = if (t and 1 == 0) 0L else a[t / 2] * a[t / 2]
    repeat(t / 2) { l -> acc += a[l] * a[t - l - 1] * 2 }
    a[t] = acc
  }
  print(a[N])
}
