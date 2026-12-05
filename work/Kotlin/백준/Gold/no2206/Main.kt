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

const val UNARMED = 0
const val ARMED = 1_000_000
const val INF = Int.MAX_VALUE
val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }
  val dists = IntArray(size) { INF }
  fun pos(r: Int, c: Int) = r * C + c

  val q = IntArray(size * 2)
  var qh = 0
  var qt = 0
  q[qt++] = pos(0, 0).also { dists[it] = 1 } + if (wall[0]) UNARMED else ARMED

  bfs@ while (qh < qt) {
    val arc = q[qh++]
    var armed = arc / ARMED != UNARMED
    val pos = arc % ARMED
    val r = pos / C
    val c = pos % C
    val dist = dists[pos] + if (armed) UNARMED else ARMED

    for (dir in 0..3) {
      val nr = r + dr[dir]
      val nc = c + dc[dir]
      if (nr !in 0 until R || nc !in 0 until C) continue
      val npos = pos(nr, nc)

      if (wall[npos]) {
        if (!armed) continue
        armed = false
      }

      if (dist + 1 >= dists[npos]) continue
      else dists[npos] = dist + 1

      if (npos == end) break@bfs
      else q[qt++] = npos + if (armed) ARMED else UNARMED
    }
  }

  val ans = dists[R * C - 1]
  w(if (ans == INF) -1 else ans % ARMED)
  O.flush()
}
