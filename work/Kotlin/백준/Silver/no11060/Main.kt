package 백준.Silver.no11060

import java.io.BufferedInputStream

const val IBS = 1 shl 12
val I = BufferedInputStream(System.`in`)
val IB = ByteArray(IBS)
var Ii = 0
var Il = 0
const val EOF = -1

fun r(): Byte {
  if (Ii == Il) {
    Il = I.read(IB, 0, IBS)
    if (Il == EOF) IB[0] = EOF.toByte()
    Ii = 0
  }
  return IB[Ii++]
}

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val IMPOSSIBLE = -1
fun main() {
  val N = i()
  val end = N - 1
  val INF = N
  val a = IntArray(N) { i() }
  val dp = IntArray(N) { INF }
  dp[0] = 0

  val q = IntArray(N)
  var qh = 0
  var qt = 0
  q[qt++] = 0

  var t = 0
  while (qh < qt) {
    t++
    repeat(qt - qh) {
      val s = q[qh++]
      val cap = a[s]
      repeat(cap) {
        val e = s + cap - it
        if (e < N && dp[e] == INF) {
          dp[e] = t
          if (e == end) return print(t)
          else q[qt++] = e
        }
      }
    }
  }

  val ans = dp[end]
  print(if (ans == INF) IMPOSSIBLE else ans)
}
