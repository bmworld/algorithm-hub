package 백준.Gold.no11066

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 14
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
const val MAX_N = 500
const val SZ = MAX_N * MAX_N
fun main() {
  val a = IntArray(1 + MAX_N)
  val mPos = IntArray(SZ)
  val costs = IntArray(SZ)
  fun pos(r: Int, c: Int): Int = r * MAX_N + c

  repeat(i()) {
    val N = i()
    repeat(N) { i ->
      val f = a[i] + i()
      a[i + 1] = f

      if (i < 1) return@repeat
      costs[pos(i - 1, 1)] = f - a[i - 1]

      if (i < 2) return@repeat
      val lc = costs[pos(i - 2, 1)]
      val rc = costs[pos(i - 1, 1)]

      if (lc < rc) {
        mPos[pos(i - 2, 2)] = i
        costs[pos(i - 2, 2)] = lc + (f - a[i - 2])
      } else {
        mPos[pos(i - 2, 2)] = i - 1
        costs[pos(i - 2, 2)] = rc + (f - a[i - 2])
      }
    }

    repeat(N - 3) { i ->
      val offset = i + 3
      repeat(N - offset) { l ->
        val r = l + offset
        val lm = mPos[pos(l, offset - 1)]
        val rm = mPos[pos(l + 1, offset - 1)]

        var bestC = INF
        var bestM = -1
        repeat(rm - lm + 1) { j ->
          val m = lm + j
          val c = costs[pos(l, (m - 1) - l)] + costs[pos(m, r - m)]
          if (c < bestC) {
            bestC = c
            bestM = m
          }
        }

        mPos[pos(l, offset)] = bestM
        costs[pos(l, offset)] = bestC + (a[r + 1] - a[l])
      }
    }

    w(costs[pos(0, N - 1)])
  }

  O.flush()
}

// ---------------------------------------------------------------------
//      println("[$l~$r: $offset] c=$c (m=$m -> mBase = $mBase)  vs $bestC ($bestM)")
//      println("a= ${a.copyOf(N + 1).contentToString()}")
//      repeat(N) { l ->
//        repeat(N - l) { j ->
//          val r = l + j
//          val rng = pos(l, r - l)
//          println("[$l,$r] = ${costs[rng]} (m=${mPos[rng]}")
//        }
//      }
//    }
// ---------------------------------------------------------------------
