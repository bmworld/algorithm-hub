package 백준.Gold.no11066

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 12
const val OBS = 1 shl 12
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


const val INF = Int.MAX_VALUE
fun main() {
  val a = IntArray(1 + 500)

  repeat(i()) {
    val N = i()
    val sz = N * (N + 1) / 2
    val costs = IntArray(sz) { INF }
    val bases = IntArray(N) { r -> sz - (N - r) * (N - r + 1) / 2 }

    repeat(N) { r ->
      val f = a[r] + i()
      a[r + 1] = f
      costs[bases[r] + 0] = 0

      if (r < 1) return@repeat
      val prv1 = bases[r - 1]
      costs[prv1 + 1] = f - a[r - 1]

      if (r < 2) return@repeat
      val prv2 = bases[r - 2]
      costs[prv2 + 2] = f - a[r - 2] + minOf(costs[prv2 + 1], costs[prv1 + 1])
    }

    repeat(N - 3) { i ->
      val offset = i + 3
      repeat(N - offset) { l ->
        val r = l + offset
        val base = bases[l]
        val rng = base + offset
        var best = INF
        repeat(r - l) { j ->
          val m = l + (j + 1)
          val c = costs[base + (m - 1 - l)] + costs[bases[m] + (r - m)]
          if (c < best) best = c
        }
        costs[rng] = best + a[r + 1] - a[l]
      }
    }
    w(costs[bases[0] + (N - 1)])
  }
  O.flush()
}

// ---------------------------------------------------------------------
// println("[offset=$offset][$l~$r]")
// println("-> $f + [ $l~${m - 1}] $c1 + [$m~${r - m}] $c2")
//
//  println("a= ${a.copyOf(N).contentToString()}")
//  repeat(N) { l ->
//    repeat(N - l) { j ->
//      val r = l + j
//      val rng = pos(bases[l], r - l)
//      println("[$l,$r] = ${cs[rng]}")
//    }
//  }
//}
// ---------------------------------------------------------------------
