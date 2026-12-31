package 백준.Gold.no11066

import java.io.BufferedInputStream

const val IBS = 1 shl 14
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

const val INF = Int.MAX_VALUE
const val MAX_N = 500
const val SZ = MAX_N * MAX_N
fun main() {
  val a = IntArray(1 + MAX_N)
  val mPos = IntArray(SZ)
  val costs = IntArray(SZ)

  repeat(i()) {
    val N = i()
    repeat(N) { i ->
      val f = a[i] + i()
      a[i + 1] = f

      if (i < 1) return@repeat
      costs[(i - 1) * MAX_N + 1] = f - a[i - 1]

      if (i < 2) return@repeat
      val lc = costs[(i - 2) * MAX_N + 1]
      val rc = costs[(i - 1) * MAX_N + 1]

      if (lc < rc) {
        mPos[(i - 2) * MAX_N + 2] = i
        costs[(i - 2) * MAX_N + 2] = lc + (f - a[i - 2])
      } else {
        mPos[(i - 2) * MAX_N + 2] = i - 1
        costs[(i - 2) * MAX_N + 2] = rc + (f - a[i - 2])
      }
    }

    repeat(N - 3) { i ->
      val offset = i + 3
      repeat(N - offset) { l ->
        val r = l + offset
        val lm = mPos[l * MAX_N + (offset - 1)]
        val rm = mPos[(l + 1) * MAX_N + (offset - 1)]

        var bestC = INF
        var bestM = -1
        repeat(rm - lm + 1) { j ->
          val m = lm + j
          val c = costs[l * MAX_N + ((m - 1) - l)] + costs[m * MAX_N + (r - m)]
          if (c < bestC) {
            bestC = c
            bestM = m
          }
        }

        mPos[l * MAX_N + offset] = bestM
        costs[l * MAX_N + offset] = bestC + (a[r + 1] - a[l])
      }
    }

    println(costs[0 * MAX_N + (N - 1)])
  }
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
