int[] res=new int[n];
        for(int i=0;i<n;i++){
            int first = pq.poll();
            if(currSum+first!=k){
                res[i] = first;
                currSum+=first;
                int count=map.get(first)-1;
                updatemap(pq,map,first);
            }else{
                if(pq.isEmpty()){
                    return new int[0];
                }
                int sec=pq.poll();
                res[i]=sec;
                currSum+=sec;
                updatemap(pq,map,sec);
                pq.add(first);
            }
        }
        return res;
    }
    void updatemap(PriorityQueue<Integer> pq,Map<Integer,Integer> map, int first){
        int count = map.get(first)-1;
        if(count>0){
            map.put(first,count);
            pq.add(first);
        }else{
            map.remove(first);
        }
    }
}