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
  val a = IntArray(MAX_N)
  repeat(i()) {
    val N = i()
    val sz = N * (N + 1) / 2
    val fSz = IntArray(sz)
    val cs = IntArray(sz) { INF }
    val bases = IntArray(N) { r -> sz - (N - r) * (N - r + 1) / 2 }
    fun pos(base: Int, offset: Int): Int = base + offset

    repeat(N) { r ->
      val rng = pos(bases[r], 0)
      a[r] = i().also {
        cs[rng] = 0
        fSz[rng] = it
      }
    }
    repeat(N - 1) { r ->
      val rng = pos(bases[r], 1)
      cs[rng] = (a[r] + a[r + 1]).also { fSz[rng] = it }
    }

    fun getMergeCost(l: Int, r: Int): Int {
      val offset = r - l
      if (offset <= 0) return 0
      val base = bases[l]
      val rng = pos(base, offset)
      var bestC = cs[rng]
      if (bestC != INF) return bestC

      var bestF = 0
      when (offset) {
        2 -> {
          val rng1 = pos(bases[l + 1], 1)
          val f1 = a[l] + fSz[rng1]
          val c1 = f1 + cs[rng1]

          val rng2 = pos(base, 1)
          val f2 = a[l + 2] + fSz[rng2]
          val c2 = f2 + cs[rng2]
          bestC = if (c1 < c2) {
            bestF = f1
            c1
          } else {
            bestF = f2
            c2
          }
        }
        else -> for (m in l + 1..r) {
          val c1 = getMergeCost(l, m - 1)
          val c2 = getMergeCost(m, r)
          // 유의: c1, c2 값 저장 후 fSz 업데이트 됨
          val f = fSz[pos(bases[l], m - 1 - l)] + fSz[pos(bases[m], r - m)]
          val c = f + c1 + c2
          if (c < bestC) {
            bestF = f
            bestC = c
          }
        }
      }

      fSz[rng] = bestF
      cs[rng] = bestC
      return bestC
    }

    w(getMergeCost(0, N - 1))
  }

  O.flush()
}

//          println("[offset2] [$l, ${l + 1}~${l + 2}] $c1($f1) vs [$l~${l + 1}, ${l + 2}] $c2 ($f2)")
//  println("[$l~${m - 1}] + [$m~$r] ---> $c($f) vs $bestC ($bestF)")
//       println("[e][$l~$r] $bestC ($bestF)")
//
//fun print() {
//
//// ---------------------------------------------------------------------
//  repeat(N) { l ->
//    repeat(N - l) { j ->
//      val r = l + j
//      val rng = pos(bases[l], r - l)
//      println("[$l,$r] = ${cs[rng]} (${fSz[rng]})")
//    }
//  }
//// ---------------------------------------------------------------------
//}
