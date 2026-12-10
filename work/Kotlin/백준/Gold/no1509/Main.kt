package 백준.Gold.no1509

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 12
const val OBS = 1 shl 4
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

fun s(buf: ByteArray): Int {
  var b: Byte
  var len = 0
  while (r().also { b = it } >= A) buf[len++] = b
  return len
}


const val WS = 10
val WB = ByteArray(WS)
fun w(
  num: Int
) {
  var v = if (num >= 0) num
  else {
    O.write(45)
    -num
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos)
}

const val A: Byte = 65
const val SEP = 10_000
const val MAX_LEN = 2_500
fun main() {
  val str = ByteArray(MAX_LEN)
  val N = s(str)

  fun cPos(len: Int, l: Int): Int = len * N + l
  fun hPos(len: Int, l: Int): Int = len * SEP + l

  val h = MaxHeap(N * N)
  val posCh = BooleanArray((N + 1) * N)
  repeat(N) { posCh[cPos(1, it)] = true }

  var maxLen = 0
  fun findPal(s: Int, e: Int) {
    if (maxLen == N) return
    var l = s
    var r = e

    while (l >= 0 && r < N) {
      if (str[l] != str[r]) break
      l--
      r++
    }

    val len = --r - ++l + 1
    val cp = cPos(len, l)
    if (len > 1 && !posCh[len * N + l]) {
      posCh[cp] = true
      h.push(hPos(len, l))
      maxLen = maxOf(maxLen, len)
    }
  }

  val m = N / 2
  if (N % 2 == 1) {
    findPal(m - 1, m + 1)
    repeat(m) {
      val rm = m + (1 + it)
      val rl = rm - 1
      findPal(rl, rm + 1)
      findPal(rl, rm)

      val lm = m - (1 + it)
      val lr = lm + 1
      findPal(lm - 1, lr)
      findPal(lm, lr)
    }
  } else {
    repeat(m) {
      val rm = m + it
      val rl = rm - 1
      findPal(rl, rm + 1)
      findPal(rl, rm)

      val lm = m - (it + 1)
      val lr = lm + 1
      findPal(lm - 1, lr)
      findPal(lm, lr)
    }
  }

  if (maxLen == N) {
    w(1)
    O.flush()
    return
  }

  var rmn = N
  var group = N
  val used = BooleanArray(N)
  l@ while (h.isNotEmpty() && rmn > 0) {
    val pop = h.pop()
    val len = pop / SEP
    val l = pop % SEP
    val r = l + len - 1

    for (p in l..r)
      if (used[p]) continue@l
      else {
        used[p] = true
        rmn--
      }
    group -= len - 1
  }

  w(group)
  O.flush()
}


class MaxHeap(size: Int) {

  val heap = IntArray(size + 1)
  val root = 1
  var len = 0

  fun isNotEmpty() = len > 0

  fun push(v: Int) {
    var ci = ++len
    heap[len] = v
    while (ci > root) {
      val pi = ci shr 1
      val p = heap[pi]
      val c = heap[ci]
      if (p < c) {
        heap[pi] = c
        heap[ci] = p
        ci = pi
      } else break
    }
  }

  fun pop(): Int {
    if (len == 0) return 0
    val v = heap[root]
    val x = heap[len--]

    var pi = root
    var ci = root shl 1
    while (ci <= len) {
      val ri = ci + 1
      if (ri <= len && heap[ri] > heap[ci]) ci++
      if (heap[ci] <= x) break
      heap[pi] = heap[ci]
      pi = ci
      ci = pi shl 1
    }
    heap[pi] = x
    return v
  }
}

/**

[IN] 100자
aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
[OUT]
1

 */

//      println("[$s, $e] -> $l, $r (len=$len)")
