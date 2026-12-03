package 백준.Gold.no2580

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 7
const val OBS = 1 shl 7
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

val NUM = 48..57
fun i(): Int {
  var b: Byte
  while (r().also { b = it } !in NUM) {
  }
  return b - 48
}

const val WS = 10
val WB = ByteArray(WS + 1)
fun w(
  num: Int,
  nl: Boolean
) {
  WB[WS] = if (nl) 10 else 32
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
  O.write(WB, ++pos, WS - pos + 1)
}

const val N = 9
const val EMPTY = 0
const val NUM_MASK = (1 shl N) - 1

fun main() {

  val cnds = IntArray(N * N)
  var cndCnt = 0

  val ch = IntArray(N)

  fun check(x: Int, pos: Int) {
    val flag = 1 shl (x - 1)
    val r = pos / N
    val c = pos % N
    val b = (r / 3) * 3 + c / 3

    ch[r] = ch[r] or flag
    ch[c] = ch[c] or (flag shl N)
    ch[b] = ch[b] or (flag shl (2 * N))
  }

  fun uncheck(x: Int, pos: Int) {
    val flag = 1 shl (x - 1)
    val r = pos / N
    val c = pos % N
    val b = (r / 3) * 3 + c / 3

    ch[r] = ch[r] xor flag
    ch[c] = ch[c] xor (flag shl N)
    ch[b] = ch[b] xor (flag shl (2 * N))
  }

  val arr = IntArray(N * N) { pos ->
    i().also {
      if (it == EMPTY) cnds[cndCnt++] = pos else check(it, pos)
    }
  }

  var done = false
  fun dfs(cndPos: Int) {
    if (cndCnt == cndPos) {
      done = true
      repeat(N) { r ->
        repeat(N) { c ->
          w(arr[r * N + c], c == N - 1)
        }
      }
      return
    }

    var bestCndPos = EMPTY
    var bestFlag = EMPTY
    var bestCnt = N + 1

    repeat(cndCnt - cndPos) { i ->

      val compCndPos = cndPos + i
      val pos = cnds[compCndPos]
      val r = pos / N
      val c = pos % N
      val b = (r / 3) * 3 + c / 3
      val rf = ch[r]
      val cf = ch[c] shr N
      val bf = ch[b] shr (2 * N)
      val flag = NUM_MASK and (rf or cf or bf).inv()
      val cnt = flag.countOneBits()

      if (cnt < bestCnt) {
        bestCndPos = compCndPos
        bestFlag = flag
        bestCnt = cnt
      }
    }


    if (cndPos != bestCndPos) swap(cnds, cndPos, bestCndPos)

    while (!done && bestFlag != EMPTY) {
      val x = bestFlag.countTrailingZeroBits() + 1
      val pos = cnds[cndPos]
      check(x, pos)
      arr[pos] = x
      dfs(cndPos + 1)
      arr[pos] = EMPTY
      uncheck(x, pos)
      bestFlag = bestFlag xor (1 shl (x - 1))
    }

    if (cndPos != bestCndPos) swap(cnds, cndPos, bestCndPos)
  }

  dfs(0)
  O.flush()
}

fun swap(
  a: IntArray,
  i: Int,
  j: Int,
) {
  val tmp = a[i]
  a[i] = a[j]
  a[j] = tmp
}
