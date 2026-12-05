package 백준.Gold.no12095

import java.io.BufferedOutputStream

val O = BufferedOutputStream(System.`out`, 1 shl 15)
const val WS = 20
val WB = ByteArray(WS + 1)
fun w(
  num: Long,
  nl: Boolean
) {
  WB[WS] = if (nl) 10 else 32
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
  O.write(WB, ++pos, WS - pos + 1)
}

const val N = 9
const val EMPTY = 0
const val NUM_MASK = (1 shl N) - 1
fun main() {

  val end = N * N

  fun check(a: IntArray, x: Int, pos: Int) {
    val f = 1 shl (x - 1)
    val r = pos / N
    val c = pos % N
    val b = square(r, c)

    a[end + r] = a[end + r] or f
    a[end + c] = a[end + c] or (f shl N)
    a[end + b] = a[end + b] or (f shl (2 * N))
  }

  fun uncheck(a: IntArray, x: Int, pos: Int) {
    val f = 1 shl (x - 1)
    val r = pos / N
    val c = pos % N
    val b = square(r, c)

    a[end + r] = a[end + r] xor f
    a[end + c] = a[end + c] xor (f shl N)
    a[end + b] = a[end + b] xor (f shl (2 * N))
  }

  fun getUsedFlag(a: IntArray, r: Int, c: Int, b: Int): Int {
    val f1 = a[end + r]
    val f2 = a[end + c] shr N
    val f3 = a[end + b] shr (2 * N)
    return f1 or f2 or f3
  }


  fun getOpCnt(init: IntArray): Long {
    var t = 0L
    fun go(arr: IntArray, pos: Int): Boolean {
      t++
      if (pos == end) {
        // ======================================================================
//        printArr(init)
//        printArr(arr)
//        w(t, true)
        // ======================================================================
        return true
      }

      val r = pos / N
      val c = pos % N
      val b = square(r, c)
      if (arr[pos(r, c)] != EMPTY) return go(arr, pos + 1)

      val usedFlag = NUM_MASK and getUsedFlag(arr, r, c, b)
      for (x in 1..N) {
        if (usedFlag and (1 shl (x - 1)) != 0) continue
        check(arr, x, pos)
        arr[pos] = x
        if (go(arr, pos + 1)) return true
        arr[pos] = EMPTY
        uncheck(arr, x, pos)
      }
      return false
    }

    val sudoku = (init + IntArray(N)).also {
      repeat(end) { pos ->
        val x = it[pos]
        if (x != EMPTY) check(it, x, pos)
      }
    }
    go(sudoku, 0)

    return t
  }


  val picture = getIntArr("""
    9 8 7 6 5 4 3 2 1
1 2 3 7 8 9 4 5 6
4 5 6 1 2 3 7 8 9
2 1 4 3 6 5 8 9 7
3 6 5 8 9 7 1 4 2
7 9 8 2 4 1 5 6 3
5 3 2 4 1 6 9 7 8
6 4 1 9 7 8 2 3 5
8 7 9 5 3 2 6 1 4""")

  val canvas = getIntArr("""
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
3 0 0 0 0 0 0 0 0
7 0 0 0 0 0 0 0 0
0 0 2 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 9 0 0 0 0 0 0
""")

  var max = 0L
  val cnter = LongArray(10)
  val cnds = Array(10) { IntArray(end) }
  fun dfs(selected: Int, s: Int, e: Int) {
    if (selected == e) {
      val cnt = getOpCnt(canvas)
      if (cnt > max) {
        max = cnt
        cnter[selected] = max
        cnds[selected] = canvas.copyOf()
      }
      return
    }

    for (i in s until end) {
      if (canvas[i] != EMPTY) continue
      canvas[i] = picture[i]
      dfs(selected + 1, i + 1, e)
      canvas[i] = EMPTY
    }
  }

//  for (e in 5..5) {
//    dfs(4, 0, e)
//    printArr(cnds[e])
//    w(cnter[e], true)
//  }

  val cnt = getOpCnt(getIntArr("""
    0 0 0 0 0 0 0 0 0
    0 2 0 0 0 0 0 0 0
    0 0 0 0 0 0 0 0 0
    0 0 0 0 0 0 0 0 0
    3 0 0 0 0 0 0 0 0
    7 0 0 0 0 0 0 0 0
    0 0 2 0 0 0 0 0 0
    0 0 0 0 0 0 0 0 0
    0 0 9 0 0 0 0 0 0
  """.trimIndent()))
  println("cnt = ${cnt}")


  O.flush()
}

fun square(r: Int, c: Int): Int = (r / 3) * 3 + c / 3
fun pos(r: Int, c: Int): Int = r * N + c

/**
[IN] CANVAS: 오래 걸리는 조합 -> 여기에 구멍 뚫기
9 8 7 6 5 4 3 2 1
1 2 3 7 8 9 4 5 6
4 5 6 1 2 3 7 8 9
2 1 4 3 6 5 8 9 7
3 6 5 8 9 7 1 4 2
7 9 8 2 4 1 5 6 3
5 3 2 4 1 6 9 7 8
6 4 1 9 7 8 2 3 5
8 7 9 5 3 2 6 1 4

[IN] CANVAS
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0

[IN] 선택3: 938541
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
3 0 0 0 0 0 0 0 0
7 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 9 0 0 0 0 0 0

[IN] 선택4: 30939058
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
3 0 0 0 0 0 0 0 0
7 0 0 0 0 0 0 0 0
0 0 2 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 9 0 0 0 0 0 0

[INT] 선택5: 43757342
0 0 0 0 0 0 0 0 0
0 2 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
3 0 0 0 0 0 0 0 0
7 0 0 0 0 0 0 0 0
0 0 2 0 0 0 0 0 0
0 0 0 0 0 0 0 0 0
0 0 9 0 0 0 0 0 0

 */

fun printArr(a: IntArray) {
  repeat(N) { r ->
    repeat(N) { c ->
      w(a[pos(r, c)].toLong(), c == N - 1)
    }
  }
  O.write(10)
}

fun getIntArr(s: String): IntArray = s.trimIndent()
  .filter { it in '0'..'9' }
  .map { it - '0' }
  .toIntArray()
