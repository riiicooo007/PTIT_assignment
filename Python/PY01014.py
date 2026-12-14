from math import floor

a, K, N = map(int, input().split())

b=(floor(a/K)+1)*K-a
if(a+b>N):
    print(-1)
else:
    for i in range(b,N-a+1,K):
        print(i,end=" ")
