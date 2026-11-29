package 백준.Silver.no11501

import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.util.PriorityQueue

const val IBS = 1 shl 20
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

const val WS = 19
val WB = ByteArray(WS)
fun w(
  num: Long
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

const val NL = 10
const val EMPTY = -1
const val MAX_LEN = 1_000_000
const val SEP = MAX_LEN * 10
fun main() {

  val preSum = LongArray(MAX_LEN + 1)
  val pq = PriorityQueue<Long>(reverseOrder())

  repeat(i()) {
    val N = i()

    preSum[0] = i().toLong().also { pq.add(it * SEP + N - 0) }
    repeat(N - 1) { i ->
      val pos = i + 1
      preSum[pos] = preSum[i] + i().toLong().also { pq.add(it * SEP + N - pos) }
    }

    var ans = 0L
    var top = EMPTY
    while (pq.isNotEmpty()) {
      val e = pq.poll()
      val p = e / SEP
      val pos = N - (e % SEP).toInt()
      if (pos <= top) continue

      ans +=
        if (top == EMPTY) p * (pos + 1) - preSum[pos]
        else p * (pos - top) - (preSum[pos] - preSum[top])

      if (pos == N - 1) break
      else top = pos
    }

    w(ans)
    O.write(NL)

    pq.clear()
  }
  O.flush()
}
