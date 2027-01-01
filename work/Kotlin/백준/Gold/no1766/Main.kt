package 백준.Gold.no1766

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 23
const val OBS = 1 shl 17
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
val WB = ByteArray(WS + 1) { 32 }
fun w(n: Int) {
  var x = if (n < 0) n else -n
  var pos = WS - 1
  do {
    WB[pos--] = (48 - x % 10).toByte()
    x /= 10
  } while (x < 0)
  O.write(WB, ++pos, WS - pos + 1)
}

const val EMPTY = -1
fun main() {
  val N = i()
  val M = i()
  val eHead = IntArray(1 + N) { EMPTY }
  val eNext = IntArray(M)
  val eDstn = IntArray(M)
  val solved = BooleanArray(1 + N)
  val changed = BooleanArray(1 + N)
  val subPrblms = IntArray(1 + N)

  repeat(M) { e ->
    val p = i()
    val c = i()
    subPrblms[p]++
    changed[c] = true

    val h = eHead[p]
    eHead[p] = e
    eDstn[e] = c
    eNext[e] = if (h != EMPTY) h else EMPTY
  }

  val sorter = MergeSorter(N)
  fun solve(p: Int) {
    if (solved[p]) return
    solved[p] = true
    w(p)
    val cnt = subPrblms[p]
    if (cnt == 0) return

    val prblms = IntArray(cnt)
    var unsolved = 0
    var e = eHead[p]
    var minC = N
    var maxC = 0
    while (e != EMPTY) {
      val c = eDstn[e]
      if (!solved[c]) prblms[unsolved++] = c.also {
        if (it > maxC) maxC = it
        if (it < minC) minC = it
      }
      e = eNext[e]
    }

    repeat(minC - p) { solve(p + it + 1) }
    sorter.sort(prblms, 0, unsolved - 1)
    repeat(unsolved) { solve(prblms[it]) }
  }

  repeat(N) {
    val x = it + 1
    if (!changed[x]) solve(x)
  }

  O.flush()
}

class MergeSorter(bufferSz: Int) {

  private val t = IntArray(bufferSz)
  fun sort(a: IntArray, l: Int = 0, r: Int = a.lastIndex) {
    sortRange(l, r, a)
  }

  private fun merge(l: Int, r: Int, end: Int, a: IntArray) {
    var li = l
    var ri = r + 1
    var ti = 0

    while (li <= r && ri <= end)
      t[ti++] = if (a[li] <= a[ri]) a[li++] else a[ri++]

    while (li <= r) t[ti++] = a[li++]
    while (ri <= end) t[ti++] = a[ri++]

    System.arraycopy(t, 0, a, l, ti)
  }

  private fun sortRange(l: Int, r: Int, a: IntArray) {
    if (l >= r) return
    val m = (l + r) / 2
    sortRange(l, m, a)
    sortRange(m + 1, r, a)
    merge(l, m, r, a)
  }
}

/**
[I]
9 9
9 5
6 7
6 2
8 7
2 4
6 1
1 5
1 4
1 3
[O]
6 1 2 3 4 5 7 8 9

[I]
9 2
5 2
2 4
[O]
1 3 5 2 4 6 7 8 9

[I]
4 2
2 1
1 4
[O]
2 1 3 4
 */
