for _ in range(int(input())):
    N, K = map(int, input().split())
    s = ""
    for i in range(N):
        s = s + chr(ord('A') + i) + s
        # print(s)
    print(s[K - 1])
