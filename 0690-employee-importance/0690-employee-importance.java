class Solution {
    public int getImportance(List<Employee> employees, int id) {
        Map<Integer, Employee> mp = new HashMap<>();
        
        for(Employee e: employees){
            mp.put(e.id, e);
        }
        
        int answer = 0;
        Queue<Integer> q = new LinkedList<>();
        q.offer(id);
        
        while(!q.isEmpty()){
            Employee curr = mp.get(q.poll());
            answer += curr.importance;
            
            for(int next: curr.subordinates){
                q.offer(next);
            }
        }
        return answer;
    }
}