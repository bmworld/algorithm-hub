# 💡 ASCII & HEX Code Map

## 1️⃣ ASCII Code Map

ASCII는 문자와 `0~127`의 정수값을 대응시킨다.

### Mini Map

| Decimal | 설명        |
|---------|-----------|
| 0–31    | 제어 문자     |
| 32–47   | 공백·특수문자   |
| 48–57   | 숫자 `0–9`  |
| 58–64   | 특수문자      |
| 65–90   | 대문자 `A–Z` |
| 91–96   | 특수문자      |
| 97–122  | 소문자 `a–z` |
| 123–126 | 특수문자      |
| 127     | DEL       |

### Total Map

**10진수(Decimal) 기준.** 각 열은 시작값부터 `+0~+7`을 나타낸다.

| DEC | +0  | +1  | +2  | +3  | +4  | +5  | +6  | +7  |
|-----|-----|-----|-----|-----|-----|-----|-----|-----|
| 0   | NUL | SOH | STX | ETX | EOT | ENQ | ACK | BEL |
| 8   | BS  | HT  | LF  | VT  | FF  | CR  | SO  | SI  |
| 16  | DLE | DC1 | DC2 | DC3 | DC4 | NAK | SYN | ETB |
| 24  | CAN | EM  | SUB | ESC | FS  | GS  | RS  | US  |
| 32  | SP  | !   | "   | #   | $   | %   | &   | '   |
| 40  | (   | )   | *   | +   | ,   | -   | .   | /   |
| 48  | 0   | 1   | 2   | 3   | 4   | 5   | 6   | 7   |
| 56  | 8   | 9   | :   | ;   | <   | =   | >   | ?   |
| 64  | @   | A   | B   | C   | D   | E   | F   | G   |
| 72  | H   | I   | J   | K   | L   | M   | N   | O   |
| 80  | P   | Q   | R   | S   | T   | U   | V   | W   |
| 88  | X   | Y   | Z   | [   | \   | ]   | ^   | _   |
| 96  | `   | a   | b   | c   | d   | e   | f   | g   |
| 104 | h   | i   | j   | k   | l   | m   | n   | o   |
| 112 | p   | q   | r   | s   | t   | u   | v   | w   |
| 120 | x   | y   | z   | {   | \|  | }   | ~   | DEL |

### 주요 제어 문자

| 문자    | Decimal | 의미              |
|-------|--------:|-----------------|
| `\0`  |       0 | NUL             |
| `\t`  |       9 | Tab             |
| `\n`  |      10 | Line Feed       |
| `\r`  |      13 | Carriage Return |
| Space |      32 | 공백              |

---

## 2️⃣ HEX Code Map

### 개념

- `0x`: 16진수 리터럴 접두사
- 숫자: `0~9`, `A~F` (10~15)
- HEX 1자리 = 4비트
- HEX 2자리 = 8비트

### Bit Mask Map

| HEX    | Decimal | Binary      | 용도                  |
|--------|--------:|-------------|---------------------|
| `0x07` |       7 | `0000 0111` | 하위 3비트              |
| `0x0F` |      15 | `0000 1111` | 하위 4비트              |
| `0x1F` |      31 | `0001 1111` | 하위 5비트              |
| `0x3F` |      63 | `0011 1111` | 하위 6비트              |
| `0x7F` |     127 | `0111 1111` | 하위 7비트              |
| `0x80` |     128 | `1000 0000` | 최상위 비트              |
| `0xBF` |     191 | `1011 1111` | UTF-8 후속 바이트 상한     |
| `0xC0` |     192 | `1100 0000` | 상위 2비트 검사           |
| `0xE0` |     224 | `1110 0000` | UTF-8 3바이트 시작 패턴    |
| `0xEF` |     239 | `1110 1111` | UTF-8 3바이트 시작 범위 상한 |
| `0xF0` |     240 | `1111 0000` | UTF-8 4바이트 시작 패턴    |
| `0xFF` |     255 | `1111 1111` | 하위 8비트              |

### Kotlin Bit Operations

| 연산     | 의미             |
|--------|----------------|
| `and`  | 양쪽 모두 1인 비트 유지 |
| `or`   | 하나 이상 1인 비트 유지 |
| `xor`  | 서로 다른 비트만 유지   |
| `shl`  | 왼쪽 비트 이동       |
| `shr`  | 부호 유지 오른쪽 이동   |
| `ushr` | 0으로 채우며 오른쪽 이동 |

### UTF-8 Encoding Map

| 크기      | Binary Pattern                        | 시작 바이트(HEX) |
|---------|---------------------------------------|-------------|
| 1 Byte  | `0xxxxxxx`                            | 00–7F       |
| 2 Bytes | `110xxxxx 10xxxxxx`                   | C2–DF       |
| 3 Bytes | `1110xxxx 10xxxxxx 10xxxxxx`          | E0–EF       |
| 4 Bytes | `11110xxx 10xxxxxx 10xxxxxx 10xxxxxx` | F0–F4       |

※ `x`는 문자 정보이며, 유효한 UTF-8인지 판단하려면 후속 바이트도 검사해야 한다.

### UTF-8 Decoding Map

| 크기      | 첫 바이트 마스크 | 후속 바이트 마스크 |
|---------|-----------|------------|
| 1 Byte  | `0x7F`    | -          |
| 2 Bytes | `0x1F`    | `0x3F`     |
| 3 Bytes | `0x0F`    | `0x3F`     |
| 4 Bytes | `0x07`    | `0x3F`     |

### Character Map

| 문자 | Unicode | UTF-8 (HEX) | 크기      |
|----|---------|-------------|---------|
| A  | U+0041  | 41          | 1 Byte  |
| 가  | U+AC00  | EA B0 80    | 3 Bytes |
| 힣  | U+D7A3  | ED 9E A3    | 3 Bytes |
| 😀 | U+1F600 | F0 9F 98 80 | 4 Bytes |

### Kotlin/JVM

**Byte → Unsigned Int**

```kotlin
val unsigned = byte.toInt() and 0xFF
```

**UTF-8 3 Bytes → Unicode**

```kotlin
val code =
  ((b1 and 0x0F) shl 12) or
    ((b2 and 0x3F) shl 6) or
    (b3 and 0x3F)

val ch = code.toChar()
```

※ `b1~b3`는 0~255 정수이며, 위 코드는 유효한 3바이트 UTF-8 문자에 한정된다.

**표준 UTF-8 입력**

```kotlin
val br = System.`in`.reader(Charsets.UTF_8).buffered()
val str = br.readLine()
```
