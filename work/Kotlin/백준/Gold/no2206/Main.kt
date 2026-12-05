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

const val ARMED = 0
const val UNARMED = 1_000_000
const val CNT_SEP = UNARMED * 10L
const val INF = Int.MAX_VALUE
val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)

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

  val cnter = IntArray(size * 2) { INF }
  fun encode(cnt: Int, armed: Boolean, pos: Int): Long =
    cnt * CNT_SEP + (if (armed) ARMED else UNARMED) + pos

  val h = PriorityQueue<Long>()
  h.add(encode(1, !wall[0], 0))

  var ans = -1
  bfs@ while (h.isNotEmpty()) {
    val capos = h.poll()
    val apos = (capos % CNT_SEP).toInt()
    val a = apos / UNARMED == ARMED
    val pos = apos % UNARMED
    val r = pos / C
    val c = pos % C
    val cnt = (capos / CNT_SEP).toInt() + 1

    for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue

      var na = a

      val npos = nr * C + nc
      val armedPos = npos * 2
      val unarmedPos = armedPos + 1

      if (wall[npos]) {
        if (!na || cnt >= cnter[armedPos] || cnt >= cnter[unarmedPos]) continue
        cnter[armedPos] = cnt
        cnter[unarmedPos] = cnt
        na = false
      } else {
        if (cnt >= cnter[armedPos]) continue

        cnter[
          if (na) armedPos
          else unarmedPos
        ] = cnt
      }

      if (npos == end) {
        ans = cnt
        break@bfs
      } else h.add(encode(cnt, na, npos))
    }
  }

  w(ans)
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
 */

fun printArr(a: IntArray, R: Int, C: Int) {
  repeat(R) { r ->
    repeat(C) { c ->
      val cnt = a[r * C + c]
      print("${if (cnt == INF) 0 else cnt} ")
    }
    println()
  }
}

// ======================================================================
//  printArr(cnts, R, C)
// ======================================================================
