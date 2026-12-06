package 백준.Gold.no2206

import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.util.PriorityQueue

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

const val POS_SEP = 1_000_000L
const val K_SEP = POS_SEP * 1_000_000
const val INF = Int.MAX_VALUE
val dr = intArrayOf(1, 0, 0, -1)
val dc = intArrayOf(0, 1, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }

  if (size == 1) {
    w(1)
    O.flush()
    return
  }

  val cnter = IntArray(size) { INF }

  fun encode(k: Int, pos: Int, cnt: Int): Long =
    k * K_SEP + pos * POS_SEP + cnt

  val q = PriorityQueue<Long>(reverseOrder())
  q.add(encode(if (wall[0]) 0 else 1, 0, 1))
  cnter[0] = 1

  var ans = INF
  bfs@ while (q.isNotEmpty()) {
    val kPosCnt = q.poll()
    val k = (kPosCnt / K_SEP).toInt()
    val posCnt = kPosCnt % K_SEP
    val pos = (posCnt / POS_SEP).toInt()
    val cnt = (posCnt % POS_SEP).toInt()
    val nCnt = cnt + 1

    val r = pos / C
    val c = pos % C

    for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue

      var nk = k
      val npos = nr * C + nc

      if (wall[npos]) {
        if (nk == 0) continue
        else nk--
      }

      if (nCnt >= cnter[npos]) continue
      cnter[npos] = nCnt

      if (npos == end) ans = minOf(ans, nCnt)
      else q.add(encode(nk, npos, nCnt))
    }
  }

  w(if (ans == INF) -1 else ans)
  O.flush()
}

/**
[IN]
6 3
000
001
011
010
000
000
[OUT]
8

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
 */

//    println("[$r, $c] k=$k, cnt=$cnt")
