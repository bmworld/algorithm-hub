package 백준.Gold.no1644

const val MAX_PRIME_CNT_UNTIL_MAX_N = 283_146 //  (1 ≤ N ≤ 4,000,000)
fun main() {

  val N = readLine()!!.toInt()
  val isPrime = BooleanArray(1 + N) { true }.also {
    it[0] = false
    it[1] = false

    var x = 2
    for (d in x * x..N step x) it[d] = false
    x++
    while (x <= N / x) {
      if (it[x]) for (d in x * x..N step x) it[d] = false
      x += 2
    }
  }

  var ans = 0
  val primes = IntArray(minOf(N, MAX_PRIME_CNT_UNTIL_MAX_N + 1))

  var l = 0
  var r = 0
  primes[r++] = 2
  var acc = 2
  if (N == 2) ans++

  for (d in 3..N step 2) if (isPrime[d]) {
    primes[r++] = d
    acc += d
    if (acc < N) continue
    while (acc > N) acc -= primes[l++]
    if (acc == N) ans++
  }

  print("$ans")
}
