package 백준.Gold.no2206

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
const val POS_SEP = 100

const val EMPTY = 0
val dr = intArrayOf(1, 0, 0, -1)
val dc = intArrayOf(0, 1, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val K = 1
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }

  if (size == 1) {
    w(1)
    O.flush()
    return
  }

  val cnterCap = K + 1
  val cnter = IntArray(size * cnterCap)
  fun encode(pos: Int, k: Int): Int = pos * POS_SEP + (MAX_K - k)

  val q = IntArray(size * cnterCap)
  var qh = 0
  var qt = 0
  q[qt++] = encode(0, if (wall[0]) 0 else 1)
  cnter[0] = 1

  var ans = -1
  bfs@ while (qh < qt) {
    val pk = q[qh++]
    val pos = pk / POS_SEP
    val k = MAX_K - (pk % POS_SEP)
    val usedK = K - k
    val cnt = cnter[pos * cnterCap + usedK]
    val nCnt = cnt + 1

    val r = pos / C
    val c = pos % C

    move@ for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue@move

      var nk = k
      val nPos = nr * C + nc

      if (wall[nPos]) {
        if (nk-- == 0) continue@move
      }

      val nUsedK = K - nk
      if (!cntValidator(cnter, nUsedK, nPos, nCnt, cnterCap)) continue@move
      cnter[nPos * cnterCap + nUsedK] = nCnt

      if (nPos == end) {
        ans = nCnt
        break@bfs
      } else q[qt++] = encode(nPos, nk)
    }
  }

  w(ans)
  O.flush()
}

fun cntValidator(cnter: IntArray, usedK: Int, pos: Int, cnt: Int, cnterCap: Int): Boolean {
  val i = pos * cnterCap
  for (used in 0..usedK) {
    val comp = cnter[i + used]
    if (comp != EMPTY && cnt >= comp) return false
  }
  return true
}

/**
[IN]
2 6
010010
000110
[OUT]
9

[IN]
5 2
00
10
01
01
00
[OUT]
6

[IN]
3 5
01000
00011
10000
[OUT]
7
 */
