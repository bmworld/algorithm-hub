package 백준.Gold.no21758

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 19
const val OBS = 1 shl 5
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

  var total = 0
  val N = i()
  val last = N - 1
  var maxWithoutEdges = 0
  val a = IntArray(N) { i ->
    i().also {
      total += it
      if (i != 0 && i != last && it > maxWithoutEdges) maxWithoutEdges = it
    }
  }

  // CASE 1
  val l1 = a[0]
  val r1 = a[last]
  var ans = total - l1 - r1 + maxWithoutEdges

  // CASE 2
  var initLoss = a[1]
  var addedLoss = 0

  var sum = 2 * (total - l1 - initLoss)
  ans = maxOf(ans, sum)

  for (l2 in 2 until last) {
    sum += a[l2 - 1] - 2 * a[l2].also { addedLoss += it }
    ans = maxOf(ans, sum)
    if (addedLoss >= initLoss) break
  }

  // CASE 3
  initLoss = a[last - 1]
  addedLoss = 0
  sum = 2 * (total - r1 - initLoss)
  ans = maxOf(ans, sum)
  for (r2 in last - 2 downTo 1) {
    sum += a[r2 + 1] - 2 * a[r2].also { addedLoss += it }
    ans = maxOf(ans, sum)
    if (addedLoss >= initLoss) break
  }

  w(ans)
  O.flush()
}
