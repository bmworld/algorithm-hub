package 백준.Gold.no11066

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 12
const val OBS = 1 shl 16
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

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 10
val WB = ByteArray(WS + 1) { 10 }
fun w(n: Int) {
  var x = if (n < 0) {
    O.write(45)
    n
  } else -n
  var pos = WS - 1
  do {
    WB[pos--] = (48 - x % 10).toByte()
    x /= 10
  } while (x < 0)
  O.write(WB, ++pos, WS - pos + 1)
}


const val MAX_N = 500
const val INF = Int.MAX_VALUE
fun main() {
  val a = IntArray(1 + MAX_N)
  repeat(i()) {
    val N = i()
    val sz = N * (N + 1) / 2
    val cs = IntArray(sz) { INF }
    val bases = IntArray(N) { r -> sz - (N - r) * (N - r + 1) / 2 }
    fun pos(base: Int, offset: Int): Int = base + offset

    repeat(N) { r ->
      a[r + 1] = a[r] + i()
      cs[pos(bases[r], 0)] = 0
    }
    repeat(N - 1) { r ->
      val rng = pos(bases[r], 1)
      cs[rng] = a[r + 2] - a[r]
    }

    fun getMergeCost(l: Int, r: Int): Int {
      val offset = r - l
      if (offset <= 0) return 0
      val base = bases[l]
      val rng = pos(base, offset)
      var bestC = cs[rng]
      if (bestC != INF) return bestC
      val f = a[r + 1] - a[l]
      when (offset) {
        2 -> bestC = minOf(f + cs[pos(bases[l + 1], 1)], f + cs[pos(base, 1)])
        else -> for (m in l + 1..r) {
          val c = f + getMergeCost(l, m - 1) + getMergeCost(m, r)
          if (c < bestC) bestC = c
        }
      }

      cs[rng] = bestC
      return bestC
    }

    w(getMergeCost(0, N - 1))
  }

  O.flush()
}

// ---------------------------------------------------------------------
//println("a= ${a.copyOf(N).contentToString()}")
//repeat(N) { l ->
//  repeat(N - l) { j ->
//    val r = l + j
//    val rng = pos(bases[l], r - l)
//    println("[$l,$r] = ${cs[rng]} (${fSz[rng]})")
//  }
//}
// ---------------------------------------------------------------------
