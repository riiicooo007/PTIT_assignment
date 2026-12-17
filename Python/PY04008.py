class Matrix:

    def __init__(self,n,m):
        self.n=n
        self.m=m
        self.A=[[0]*m for _ in range(n)]
    # def nhap(self):
    #     for i in range(self.n):
    #         k=input().split()
    #         for j in range(self.m):
    #             self.A[i][j]=int(k[j])
    def copy(self):
        K=Matrix(self.m,self.n)
        for i in range(K.m):
            for j in range(K.n):
                K.A[i][j]=self.A[i][j]
        return K
    def chuyenvi(self):
            B=Matrix(self.m,self.n)
            for i in range(B.n):
                for j in range(B.m):
                    B.A[i][j]=self.A[j][i]
            return B
    def nhan(self,B):
        C=Matrix(self.n,B.m)
        for i in range(C.n):
            for j in range(C.m):
                for _ in range(self.m):
                    C.A[i][j]+=self.A[i][_]*B.A[_][j]
        return C
    def inn(self):
        for i in range(self.n):
            for j in range(self.m):
                print(self.A[i][j],end=" ")
            print()
if __name__=='__main__':
    import sys
    K=[int(x) for x  in sys.stdin.read().split()]
    id=1
    for _ in range(K[0]):
       M=Matrix(K[id],K[id+1])
       id+=2
       for i in range(M.n):
           for j in range(M.m):
               M.A[i][j]=K[id]
               id+=1
       N=M.chuyenvi()
       P=M.nhan(N)
       # M.inn()
       # N.inn()
       P.inn()
