n=int(input())
A=[*map(int,input().split())]
N=set(A)
# print(A)
# print(N)
for i in range(1,n+2):
    # print(N[i], i + 1)
    if i not in N:
        print(i)
        break

