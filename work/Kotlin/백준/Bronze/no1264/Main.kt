package 백준.Bronze.no1264

const val a = 97
const val A = 65
const val NL: Byte = 10
const val END = 35
const val SZ = 26

fun main() {
  val ch = BooleanArray(SZ).also {
    it['a'.code - a] = true
    it['e'.code - a] = true
    it['i'.code - a] = true
    it['o'.code - a] = true
    it['u'.code - a] = true
  }

  l@ while (true) {
    var ans = 0
    for (x in readLine()!!) {
      val c = x.code
      when {
        c in a until a + SZ && ch[c - a] -> ans++
        c in A until A + SZ && ch[c - A] -> ans++
        c == END -> break@l
      }
    }
    println(ans)
  }
}
