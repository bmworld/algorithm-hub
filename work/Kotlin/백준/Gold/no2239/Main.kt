package 백준.Gold.no2239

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
          w(arr[r * N + c])
        }
        O.write(10)
      }
      return
    }

    val pos = cnds[cndPos]
    val r = pos / N
    val c = pos % N
    val b = (r / 3) * 3 + c / 3
    val rf = ch[r]
    val cf = ch[c] shr N
    val bf = ch[b] shr (2 * N)
    var flag = NUM_MASK and (rf or cf or bf).inv()

    while (!done && flag != EMPTY) {
      val x = flag.countTrailingZeroBits() + 1
      check(x, pos)
      arr[pos] = x
      dfs(cndPos + 1)
      arr[pos] = EMPTY
      uncheck(x, pos)
      flag = flag xor (1 shl (x - 1))
    }
  }

  dfs(0)
  O.flush()
}

/**
[IN]
000000000
000000000
000000000
000630981
000027563
000800742
534196827
916278435
728354619
[OUT] // WA (BEST Pos 사용 Ver): 순회 1
671582394
893741256
452963178
247635981
189427563
365819742
534196827
916278435
728354619
[OUT] // AC (사전순 가장 빠른 것): 순회 10_000+
145762398
267983154
389541276
472635981
891427563
653819742
534196827
916278435
728354619
 */
