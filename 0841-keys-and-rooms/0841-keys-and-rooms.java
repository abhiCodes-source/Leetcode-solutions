class Solution {
    public void bfs(List<List<Integer>> rooms,boolean []vis,int ele){
        vis[ele]=true;
        Queue<Integer> q = new LinkedList<>();
        q.add(ele);
        while(!q.isEmpty()){
            int help=q.remove();
            for(int i=0;i<rooms.get(help).size();i++){
                if(!vis[rooms.get(help).get(i)]){
                    vis[rooms.get(help).get(i)]=true;
                    q.add(rooms.get(help).get(i));
                }

            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean []vis=new boolean[n];
        bfs(rooms,vis,0);
        for(int i=0;i<n;i++){
            if(vis[i]==false) return false;
        }
        return true;
    }
}