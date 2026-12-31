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
    val mPos = IntArray(sz)
    val costs = IntArray(sz)
    val bases = IntArray(N) { r -> sz - (N - r) * (N - r + 1) / 2 }
    fun pos(base: Int, offset: Int): Int = base + offset

    repeat(N) { i ->
      val f = a[i] + i()
      a[i + 1] = f

      if (i < 1) return@repeat
      val prv1 = bases[i - 1]
      costs[pos(prv1, 1)] = f - a[i - 1]

      if (i < 2) return@repeat
      val prv2 = bases[i - 2]
      val lc = costs[pos(prv2, 1)]
      val rc = costs[pos(prv1, 1)]

      if (lc < rc) {
        mPos[pos(prv2, 2)] = i
        costs[pos(prv2, 2)] = lc + (f - a[i - 2])
      } else {
        mPos[pos(prv2, 2)] = i - 1
        costs[pos(prv2, 2)] = rc + (f - a[i - 2])
      }
    }

    repeat(N - 3) { i ->
      val offset = i + 3
      repeat(N - offset) { l ->
        val r = l + offset
        val lBase = bases[l]
        val lm = mPos[pos(lBase, offset - 1)]
        val rm = mPos[pos(bases[l + 1], offset - 1)]

        var bestC = INF
        var bestM = -1
        repeat(rm - lm + 1) { j ->
          val m = lm + j
          val c = costs[pos(lBase, (m - 1) - l)] + costs[pos(bases[m], r - m)]
          if (c < bestC) {
            bestC = c
            bestM = m
          }
        }

        mPos[pos(lBase, offset)] = bestM
        costs[pos(lBase, offset)] = bestC + (a[r + 1] - a[l])
      }
    }
    w(costs[bases[0] + (N - 1)])
  }

  O.flush()
}

// ---------------------------------------------------------------------
//    println("[$l~$r: $offset] c=$c (m=$m -> mBase = $mBase)  vs $bestC ($bestM)")
//    println("a= ${a.copyOf(N + 1).contentToString()}")
//    repeat(N) { l ->
//      repeat(N - l) { j ->
//        val r = l + j
//        val rng = pos(bases[l], r - l)
//        println("[$l,$r] = ${costs[rng]} (m=${mPos[rng]}")
//      }
//    }

// ---------------------------------------------------------------------
