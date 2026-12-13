package 백준.Gold.no33943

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

const val MP = 1_000
const val MN = -MP

fun abs(x: Int): Int = if (x < 0) -x else x

fun main() {

  val N = i()
  var M = i()

  fun cPos(x: Int): Int = x - MN
  val ch = BooleanArray(-MN + MP + 1)
  ch[cPos(0)] = true

  val c = IntArray(N)
  var ci = 0

  var maxC = 0
  var minC = 0
  repeat(N) {
    val x = i()
    val cp = cPos(x)
    if (ch[cp]) return@repeat
    ch[cp] = true

    c[ci++] = x
    if (x > maxC) maxC = x
    if (x < minC) minC = x
  }

  if (M == 0) {
    print(0)
    return
  } else if (M < 0 && minC >= 0 || M > 0 && maxC <= 0) {
    print(-1)
    return
  }

  val eop = maxOf(0, M) + maxC
  val eon = minOf(0, M) + minC
  val half = maxOf(-eon, eop)
  val all = 2 * half + 1
  val cnter = IntArray(all) { Int.MAX_VALUE }
  fun pos(x: Int): Int = x + half

  val q = IntArray(all)
  var qh = 0
  var qt = 0
  q[qt++] = 0.also { cnter[pos(it)] = 0 }

  bfs@ while (qh < qt) {
    repeat(qt - qh) {
      val m = q[qh++]
      val cnt = cnter[pos(m)]
      val accCnt = cnt + 1
      repeat(ci) coins@{ ci ->
        val nm = m + c[ci]
        if (abs(nm) > half || accCnt >= cnter[pos(nm)]) return@coins
        cnter[pos(nm)] = accCnt
        if (nm == M) {
          print(accCnt)
          return
        } else q[qt++] = nm
      }
    }
  }

  print(-1)
}

/**
[I]
2 1
999 -1000
[O]
1997
 */
