class Solution:
    def canVisitAllRooms(self, m: list[list[int]]) -> bool:
        v=set()
        s=[0]
        v.add(0)
        while s:
            node = s.pop()
            for p in m[node]:
                if p not in v:
                    v.add(p)
                    s.append(p)
        return len(m) == len(v) 

    