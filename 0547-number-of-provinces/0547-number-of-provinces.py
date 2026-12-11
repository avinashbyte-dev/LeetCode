class Solution:
    def findCircleNum(self, c: List[List[int]]) -> int:
        n= len(c)
        parent = [p for p in range(n)]
        count = n
        def find(x):
            if parent[x]!=x:
                parent[x] = find(parent[x])
            return parent[x]
        def union(pa,pb):
            nonlocal count
            pa=find(pa)
            pb=find(pb)
            if pa!=pb:
                parent[pa]=pb
                count=count-1
        for i in range(n):
            for j in range(i+1,n):
                if(c[i][j]==1):
                    union(i,j)
        return count

