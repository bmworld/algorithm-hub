package 백준.Gold.no16933

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
const val OBS = 1 shl 5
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

fun isWall(): Boolean {
  var b: Byte
  while (r().also { b = it } !in NUM) {
  }
  return (b - 48) == 1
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

const val MAX_K = 10
const val POS_SEP = MAX_K * 10

const val NIGHT = 0
const val CNT_SEP = POS_SEP * 1_000_000L

const val EMPTY = 0
val dr = intArrayOf(0, 0, -1, 1)
val dc = intArrayOf(1, -1, 0, 0)

fun main() {

  val R = i()
  val C = i()
  val K = i()
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }

  if (size == 1) {
    w(1)
    O.flush()
    return
  }

  val dayCap = 2
  val cnterCap = K + 1
  val cnter = IntArray(size * cnterCap * dayCap)
  fun encodePos(cnt: Int, pos: Int, k: Int): Long =
    cnt * CNT_SEP + pos * POS_SEP + k

  fun encodeCnterPos(pos: Int, dayPhase: Int, k: Int) =
    pos * dayCap * cnterCap + dayPhase * cnterCap + (K - k)


  val q = LongArray(size * cnterCap * dayCap)
  var qh = 0
  var qt = 0
  q[qt++] = encodePos(
    1.also { cnter[0] = it },
    0,
    K - if (wall[0]) 1 else 0)

  var ans = -1
  bfs@ while (qh < qt) {
    val cpk = q[qh++]
    val cnt = (cpk / CNT_SEP).toInt()
    val nCnt = cnt + 1

    val dayPhase = cnt % 2
    val pk = (cpk % CNT_SEP).toInt()
    val pos = pk / POS_SEP
    val k = pk % POS_SEP

    val r = pos / C
    val c = pos % C

    move@ for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue@move

      var nk = k
      val nPos = nr * C + nc

      if (wall[nPos]) {
        if (dayPhase == NIGHT) {
          val cPos = encodeCnterPos(pos, dayPhase, k)
          if (cnter[cPos] == EMPTY) {
            cnter[cPos] = nCnt
            q[qt++] = encodePos(nCnt, pos, k)
          }

          continue@move
        }

        if (nk-- == 0) continue@move
      }

      val cPos = encodeCnterPos(nPos, dayPhase, nk)
      if (cnter[cPos] != EMPTY) continue@move
      cnter[cPos] = nCnt

      if (nPos == end) {
        ans = nCnt
        break@bfs
      } else q[qt++] = encodePos(nCnt, nPos, nk)
    }
  }

  w(ans)
  O.flush()
}

/**
[IN]
7 3 3
010
000
000
111
100
011
110
[OUT]
9

[IN]
4 4 3
0011
1011
1011
0110
[OUT]
9
 */

//    println("[$r,$c] d=$d, k=$k, cnt=$cnt")
//// ======================================================================
//printArr(cnter, R, C, K)
//// ======================================================================
fun printArr(a: IntArray, R: Int, C: Int, K: Int) {
  val CAP = K + 1
  repeat(R) { r ->
    repeat(C) { c ->
      val pos = r * C + c
      repeat(CAP) { k ->
        w(a[pos * CAP + k])
        O.write(32)
      }
      O.write(32)
      O.write(32)

    }
    O.write(10)
  }
  O.write(10)
}
