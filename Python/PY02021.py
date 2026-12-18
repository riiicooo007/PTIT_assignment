for _ in range(int(input())):
    N,M,K=map(int,input().split())
    A = [*map(int,input().split())]
    B = [*map(int,input().split())]
    C = [*map(int,input().split())]
    i=0
    j=0
    k=0
    X=[]
    while i<N and j<M and k<K:
                if A[i]==B[j]==C[k]:
                    X.append(A[i])
                    i+=1
                    j+=1
                    k+=1
                else:
                    m=min(A[i],B[j],C[k])
                    if A[i]==m: i+=1
                    if B[j]==m: j+=1
                    if C[k]==m: k+=1

    if len(X)==0: print("NO")
    else:
        for x in X:
            print(x,end=" ")
        print()
