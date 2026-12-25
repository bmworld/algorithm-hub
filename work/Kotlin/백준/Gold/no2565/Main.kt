package 백준.Gold.no2565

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

const val MAX_X = 500
fun main() {
  val N = i()
  val A = BooleanArray(1 + MAX_X)
  val B = IntArray(1 + MAX_X)

  var maxA = 0
  var maxB = 0
  repeat(N) {
    val a = i().also { if (it > maxA) maxA = it }
    A[a] = true
    B[a] = i().also { if (it > maxB) maxB = it }
  }

  val dp = IntArray(1 + MAX_X)
  repeat(maxA) {
    val a = it + 1
    if (!A[a]) return@repeat
    val b = B[a]
    var best = 0
    repeat(maxB) { j ->
      val x = j + 1
      val prv = dp[x]
      dp[x] = if (b == x) best + 1 else maxOf(dp[x - 1], prv)
      best = prv
    }
  }
  print(N - dp[maxB])
}
