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

const val DAY = 1
const val EMPTY = -1

const val MAX_K = 10
const val POS_SEP = MAX_K * 10

val dr = intArrayOf(0, 0, -1, 1)
val dc = intArrayOf(1, -1, 0, 0)

fun main() {

  val R = i()
  val C = i()
  val K = i()
  val sz = R * C
  val end = sz - 1
  val wall = BooleanArray(sz) { isWall() }

  if (sz == 1) {
    w(1)
    O.flush()
    return
  }

  val dayCap = 2
  val kCnter = IntArray(sz) { EMPTY }
  val q = IntArray(sz * (K + 1) * dayCap)
  var qh = 0
  var qt = 0
  q[qt++] = 0 * POS_SEP + K
  kCnter[0] = K

  var cnt = 0
  bfs@ while (qh < qt) {
    cnt++

    repeat(qt - qh) {
      val d = cnt % 2 == DAY
      val pk = q[qh++]
      val p = pk / POS_SEP
      val k = pk % POS_SEP
      val r = p / C
      val c = p % C

      var sleeped = false
      for (i in 0..3) {
        val nr = r + dr[i]
        val nc = c + dc[i]
        if (nr !in 0 until R || nc !in 0 until C) continue

        var nk = k
        val np = nr * C + nc

        if (wall[np]) {
          if (nk-- == 0) continue
          if (!d) {
            if (!sleeped) {
              sleeped = true
              q[qt++] = p * POS_SEP + k
            }
            continue
          }
        }

        if (nk <= kCnter[np]) continue
        kCnter[np] = nk
        if (np == end) {
          w(cnt + 1)
          O.flush()
          return
        } else q[qt++] = np * POS_SEP + nk
      }
    }
  }

  w(-1)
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

//      println("[$qh~$qt] [$r,$c] k=$k, cnt=$cnt (d=$d)")
