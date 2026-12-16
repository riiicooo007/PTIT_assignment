from math import ceil

# m:2->(sqrt(8N+1)+1)/2
#
# m(m+1)/2=N
# (2m+1)^2-1=8N
#
#
# 8 7 6 5 4 3
# 3 4 5 6 7 8
# (2x+m-1)*m/2=N
# x=N/m-(m-1)/2

for _ in range(int(input())):
    tong=0
    N=int(input())
    R=ceil(((8*N+1)**0.5-1)/2)
    for i in range(2,R+1):
        x=int(N/i-(i-1)/2)
        # print(x,i,(2*x+i-1)*i/2)
        if (2*x+i-1)*i/2==N: tong+=1
    print(tong)
