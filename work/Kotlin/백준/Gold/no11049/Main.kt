package 백준.Gold.no11049

import java.io.BufferedInputStream

const val IBS = 1 shl 12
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

const val SEP = 1_000
const val MAX_X = 500
fun main() {
  val N = i()
  val h = MaxHeap(N)
  val mtrx = IntArray(N)
  val ch = BooleanArray(MAX_X + 1)
  fun pushUniqX(x: Int) {
    if (!ch[x]) {
      ch[x] = true
      h.push(x)
    }
  }

  val l1 = i()
  val r1 = i()
  mtrx[0] = l1 * SEP + r1
  pushUniqX(r1)

  repeat(N - 2) {
    val l = i()
    val r = i()
    mtrx[it + 1] = l * SEP + r
    pushUniqX(l)
    pushUniqX(r)
  }

  if (N > 1) {
    val ln = i()
    val rn = i()
    mtrx[N - 1] = ln * SEP + rn
    pushUniqX(ln)
  }

  var ans = 0
  var cnds = N
  while (cnds > 1) {
    val X = h.pop()
    var ni = 0
    for (i in 1 until cnds) {
      val rght = mtrx[i]
      val rl = rght / SEP
      if (rl == X) {
        val left = mtrx[ni]
        val ll = left / SEP
        val lr = left % SEP
        val rr = rght % SEP
        ans += ll * lr * rr
        mtrx[ni] = ll * SEP + rr
      } else mtrx[++ni] = rght
    }

    cnds = ni + 1
  }

  print(ans)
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
