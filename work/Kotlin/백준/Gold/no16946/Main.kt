package 백준.Gold.no16946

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
  return (b - 48) == WALL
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

const val WALL = 1
const val CAP = 10

val dr = intArrayOf(1, 0, 0, -1)
val dc = intArrayOf(0, 1, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val sz = R * C

  val wall = IntArray(sz)
  var wallCnt = 0
  val road = IntArray(sz)
  var roadCnt = 0

  val map = IntArray(sz) { pos ->
    if (isWall()) {
      wall[wallCnt++] = pos
      1
    } else {
      road[roadCnt++] = pos
      0
    }
  }

  val q = IntArray(sz)
  val roadCh = BooleanArray(sz)
  val roadTree = IntArray(sz) { it }
  val roadTreeSize = IntArray(sz) { 1 }

  for (i in 0 until roadCnt) {
    val pos = road[i]
    if (roadCh[pos]) continue

    var qh = 0
    var qt = 0
    q[qt++] = pos
    roadCh[pos] = true

    while (qh < qt) {
      val p1 = q[qh++]
      val r = p1 / C
      val c = p1 % C
      repeat(4) {
        val nr = r + dr[it]
        val nc = c + dc[it]
        if (nr !in 0 until R || nc !in 0 until C) return@repeat
        val p2 = nr * C + nc
        if (roadCh[p2] || map[p2] == WALL) return@repeat
        q[qt++] = p2
        roadCh[p2] = true
        union(p1, p2, roadTree, roadTreeSize)
      }
    }
  }

  val roadTreeCh = HashSet<Int>(4)
  repeat(wallCnt) { i ->
    val p1 = wall[i]
    val r = p1 / C
    val c = p1 % C

    repeat(4) { dir ->
      val nr = r + dr[dir]
      val nc = c + dc[dir]
      if (nr !in 0 until R || nc !in 0 until C) return@repeat
      val p2 = nr * C + nc
      if (map[p2] >= WALL) return@repeat
      val root = find(roadTree[p2], roadTree)
      if (roadTreeCh.contains(root)) return@repeat
      roadTreeCh.add(root)
      map[p1] += roadTreeSize[root]
    }

    roadTreeCh.clear()
  }

  repeat(R) { r ->
    repeat(C) { c ->
      val cnt = map[r * C + c]
      w(if (cnt >= CAP) cnt % CAP else cnt)
    }
    O.write(10)
  }
  O.flush()
}


fun find(x: Int, tree: IntArray): Int {
  val r = tree[x]
  return if (x == r) r
  else find(r, tree).also { tree[x] = it }
}

fun union(a: Int, b: Int, tree: IntArray, size: IntArray) {
  var ra = find(a, tree)
  var rb = find(b, tree)
  if (ra == rb) return

  val szA = size[ra]
  val szB = size[rb]
  if (szA < szB) {
    val tmp = ra
    ra = rb
    rb = tmp
  }

  tree[rb] = ra
  size[ra] += szB
}
