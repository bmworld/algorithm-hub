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
const val C = 500
const val SZ = C * C
fun main() {
  val a = IntArray(1 + C)
  val mPos = IntArray(SZ)
  val costs = IntArray(SZ)

  repeat(i()) {
    val N = i()
    repeat(N) { i ->
      val acc = a[i]
      val cur = i()
      val f = acc + cur
      a[i + 1] = f
      val p0 = i * C
      costs[p0] = 0
      mPos[p0] = i

      if (i < 1) return@repeat
      val p1 = (i - 1) * C + 1
      costs[p1] = f - a[i - 1]
      mPos[p1] = i
    }

    repeat(N - 2) { i ->
      val offset = i + 2
      repeat(N - offset) { l ->
        val r = l + offset
        val lm = mPos[l * C + (offset - 1)]
        val rm = mPos[(l + 1) * C + (offset - 1)]
        var bestC = INF
        var bestM = -1
        repeat(rm - lm + 1) { j ->
          val m = lm + j
          val c = costs[l * C + ((m - 1) - l)] + costs[m * C + (r - m)]
          if (c < bestC) {
            bestC = c
            bestM = m
          }
        }

        mPos[l * C + offset] = bestM
        costs[l * C + offset] = bestC + (a[r + 1] - a[l])
      }
    }

    println(costs[N - 1])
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
