package 백준.Silver.no33938

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 5
const val OBS = 1 shl 4
val O = BufferedOutputStream(System.`out`, OBS)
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

val NUM = 48..57
fun i(): Int {
  var v = 0
  var s = 1
  var b: Byte
  while (r().also { b = it } in NUM || b == 45.toByte()) {
    when (b) {
      in NUM -> v = v * 10 + b - 48
      else -> s = -1
    }
  }
  return s * v
}

const val WS = 10
val WB = ByteArray(WS)
fun w(
  num: Int
) {
  var v = if (num >= 0) num
  else {
    O.write(45)
    -num
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos)
}

fun main() {

  val N = i()
  var M = i()

  val ps = IntArray(N)
  var pi = 0
  val ns = IntArray(N)
  var ni = 0

  var Mp = 0
  var Mn = 0
  repeat(N) {
    val x = i()
    if (x == 0) return@repeat

    if (x > 0) {
      ps[pi++] = x
      if (x > Mp) Mp = x
    } else {
      ns[ni++] = x
      if (x < Mn) Mn = x
    }
  }

  if (M == 0) {
    w(0)
    O.flush()
    return
  } else if (M < 0 && Mn >= 0 || M > 0 && Mp <= 0) {
    w(-1)
    O.flush()
    return
  }

  val mp = maxOf(M, Mp)
  val mn = minOf(M, Mn)
  val mrgn = -mn * mp
  val end = if (M > 0) mp + mrgn else -mn + mrgn
  val INF = 1 + end

  val dp = IntArray(1 + end) { INF }
  dp[0] = 0

  if (M > 0) {
    repeat(pi) { i ->
      val x = ps[i]
      for (k in x..end)
        dp[k] = minOf(dp[k], dp[k - x] + 1)
    }

    repeat(ni) { i ->
      val x = ns[i]
      for (k in end + x downTo M)
        dp[k] = minOf(dp[k], dp[k - x] + 1)
    }

  } else {

    M = -M

    repeat(ni) { i ->
      val x = -ns[i]
      for (k in x..end)
        dp[k] = minOf(dp[k], dp[k - x] + 1)
    }

    repeat(pi) { i ->
      val x = -ps[i]
      for (k in end + x downTo M) {
        dp[k] = minOf(dp[k], dp[k - x] + 1)
      }
    }
  }

  w(if (dp[M] >= INF) -1 else dp[M])

  O.flush()
}

/**
[I]
2 1
3 -4
[O]
5

[I]
2 1
33 -34
[O]
65

 */

//  println("[${eon} ~ $eop]($l ~ $r) MN=${mn}, MP=$mp, INF= $INF")
//println("[$x] dp[${k + eon}]= ${dp[k]}")
