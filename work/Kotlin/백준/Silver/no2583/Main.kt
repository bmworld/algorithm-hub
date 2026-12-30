package 백준.Silver.no2583

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 11
const val OBS = 1 shl 13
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
val WB = ByteArray(WS + 1)
fun w(n: Int, nl: Boolean) {
  WB[WS] = if (nl) 10 else 32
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

val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)
fun main() {
  val R = i()
  val C = i()
  val K = i()

  val sz = R * C
  val a = BooleanArray(sz)
  repeat(K) {
    val lc = i()
    val lr = i()
    val rc = i()
    val rr = i()
    repeat(rr - lr) { i -> val r = lr + i; repeat(rc - lc) { j -> a[r * C + (lc + j)] = true } }
  }

  val area = IntArray((sz + 1) / 2)
  val q = IntArray(sz)
  var areaCnt = 0
  repeat(R) { r ->
    repeat(C) { c ->
      val p = r * C + c
      if (a[p]) return@repeat

      var qh = 0
      var qt = 0
      q[qt++] = p
      a[p] = true

      var dmsn = 1
      while (qh < qt) {
        val e = q[qh++]
        val r = e / C
        val c = e % C
        repeat(4) {
          val nr = r + dr[it]
          val nc = c + dc[it]
          val np = nr * C + nc
          if (nr !in 0 until R || nc !in 0 until C || a[np]) return@repeat
          q[qt++] = np
          a[np] = true
          dmsn++
        }
      }
      area[areaCnt++] = dmsn
    }
  }

  MergeSorter(area).sort(0, areaCnt - 1)

  w(areaCnt, true)
  repeat(areaCnt) {
    w(area[it], false)
  }
  O.flush()
}

class MergeSorter(
  private val a: IntArray
) {

  private val t = IntArray(a.size)

  fun sort(l: Int = 0, r: Int = a.lastIndex) {
    sortRange(l, r)
  }

  private fun merge(l: Int, r: Int, end: Int) {
    var li = l
    var ri = r + 1
    var ti = 0

    while (li <= r && ri <= end)
      t[ti++] = if (a[li] <= a[ri]) a[li++] else a[ri++]

    while (li <= r) t[ti++] = a[li++]
    while (ri <= end) t[ti++] = a[ri++]

    System.arraycopy(t, 0, a, l, ti)
  }

  private fun sortRange(l: Int, r: Int) {
    if (l >= r) return
    val m = (l + r) / 2
    sortRange(l, m)
    sortRange(m + 1, r)
    merge(l, m, r)
  }
}
