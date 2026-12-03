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

  fun mergeFlag(ch: IntArray, r: Int, c: Int, b: Int): Int {
    val f1 = ch[r]
    val f2 = ch[c] shr N
    val f3 = ch[b] shr (2 * N)
    return f1 or f2 or f3
  }

  fun check(x: Int, p: Int, ch: IntArray): Boolean {
    val r = p / N
    val c = p % N
    val b = (r / 3) * 3 + c / 3

    val flag = 1 shl (x - 1)
    val used = NUM_MASK and mergeFlag(ch, r, c, b)

    ch[r] = ch[r] or flag
    ch[c] = ch[c] or (flag shl N)
    ch[b] = ch[b] or (flag shl (2 * N))

    return flag and used == 0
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
      repeat(N) { r ->
        repeat(N) { c ->
          w(arr[pos(r, c)])
        }
        O.write(NL)
      }
      return
    }

    var best = EMPTY
    var bestFlag = EMPTY
    var bestCnt = N + 1

    repeat(end - cur) { i ->
      val cndPos = cur + i
      val pos = cnds[cndPos]
      val r = pos / N
      val c = pos % N
      val b = (r / 3) * 3 + c / 3
      val flag = NUM_MASK and mergeFlag(ch, r, c, b).inv()
      val cnt = flag.countOneBits()

      if (cnt < bestCnt || cnt == bestCnt && flag < bestFlag) {
        best = cndPos
        bestFlag = flag
        bestCnt = cnt
      }
    }

    if (cur != best) swap(cnds, cur, best)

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

    if (cur != best) swap(cnds, cur, best)
  }

  repeat(i()) {
    found = false
    var isValid = true
    val ch = IntArray(N)
    var cndCnt = 0

    repeat(N) { r ->
      repeat(N) { c ->
        val x = i()
        val p = pos(r, c)
        arr[p] = x
        when {
          x == EMPTY -> cnds[cndCnt++] = p
          isValid && !check(x, p, ch) -> isValid = false
        }
      }
    }

    if (isValid) dfs(0, cndCnt, ch)

    if (!found) O.write(IMPOSSIBLE)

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
1
083945762
207138459
950276381
632814975
841597236
579603148
725361894
316489527
498752013
[OUT]
183945762
267138459
954276381
632814975
841597236
579623148
725361894
316489527
498752613
 */
