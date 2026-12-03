package 백준.Gold.no4056

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 16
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

val NUM = 48..57
fun i(): Int {
  var b: Byte
  while (r().also { b = it } !in NUM) {
  }
  return b - 48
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

const val N = 9
const val NL = 10
const val EMPTY = 0
const val NUM_MASK = (1 shl N) - 1
val IMPOSSIBLE = "Could not complete this grid.\n".toByteArray()

fun main() {

  val arr = IntArray(N * N)
  val cnds = IntArray(N * N)
  var found = false

  fun check(x: Int, p: Int, ch: IntArray) {
    val flag = 1 shl (x - 1)
    val r = p / N
    val c = p % N
    val b = (r / 3) * 3 + c / 3

    ch[r] = ch[r] or flag
    ch[c] = ch[c] or (flag shl N)
    ch[b] = ch[b] or (flag shl (2 * N))
  }

  fun uncheck(x: Int, p: Int, ch: IntArray) {
    val flag = 1 shl (x - 1)
    val r = p / N
    val c = p % N
    val b = (r / 3) * 3 + c / 3

    ch[r] = ch[r] xor flag
    ch[c] = ch[c] xor (flag shl N)
    ch[b] = ch[b] xor (flag shl (2 * N))
  }

  fun dfs(cur: Int, end: Int, ch: IntArray) {
    if (cur == end) {
      found = true
      return
    }

    var bestCndPos = EMPTY
    var bestFlag = EMPTY
    var bestCnt = N + 1

    repeat(end - cur) { i ->

      val compCndPos = cur + i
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

    if (cur != bestCndPos) swap(cnds, cur, bestCndPos)

    while (!found && bestFlag != EMPTY) {
      val x = bestFlag.countTrailingZeroBits() + 1
      val pos = cnds[cur]
      check(x, pos, ch)
      arr[pos] = x
      dfs(cur + 1, end, ch)
      arr[pos] = EMPTY
      uncheck(x, pos, ch)
      bestFlag = bestFlag xor (1 shl (x - 1))
    }

    if (cur != bestCndPos) swap(cnds, cur, bestCndPos)
  }

  repeat(i()) {
    found = false
    val ch = IntArray(N)
    var cndCnt = 0

    repeat(N) { r ->
      repeat(N) { c ->
        val x = i()
        val p = pos(r, c)
        arr[p] = x
        if (x == EMPTY) cnds[cndCnt++] = p else check(x, p, ch)
      }
    }

    dfs(0, cndCnt, ch)

    if (found) {
      repeat(N) { r ->
        repeat(N) { c ->
          w(arr[pos(r, c)])
        }
        O.write(NL)
      }
    } else O.write(IMPOSSIBLE)
    O.write(NL)
  }

  O.flush()
}

fun pos(r: Int, c: Int): Int = r * N + c

fun swap(
  a: IntArray,
  i: Int,
  j: Int,
) {
  val tmp = a[i]
  a[i] = a[j]
  a[j] = tmp
}

/**
[IN]
4
481253697
267948105
539671204
654389712
908704563
173562849
702136958
315897426
896425371
[OUT]
481253697
267948135
539671284
654389712
928714563
173562849
742136958
315897426
896425371

[IN]
1
481253697
267948105
539671284
654289710
908704562
173562849
702136958
315897426
896425371
[OUT]
Could not complete this grid.

 */

/**
6
481253697
267948105
539671284
654289710
908704562
173562849
702136958
315897426
896425371
481253697
267948105
539671204
654389712
908704563
173562849
702136958
315897426
896425371
481253697
267948105
539671204
654389712
908704563
173562849
702136958
315897426
896425371
481253697
267948105
539671204
654389712
908704563
173562849
702136958
315897426
896425371
481253697
267948105
539671204
654389712
908704563
173562849
702136958
315897426
896425371
481253697
267948105
539671284
654289710
908704562
173562849
702136958
315897426
896425371
 */
