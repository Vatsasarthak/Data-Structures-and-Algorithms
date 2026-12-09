for(int i = 0; i<cost.length; i++){
                int len = pre[i];
                String nextKey = reversedPrefix(curr.key, len);
                long nextCost = curr.cost + cost[i];

                if(nextCost < map.getOrDefault(nextKey, Long.MAX_VALUE)){
                    map.put(nextKey, nextCost);
                    pq.add(new State(nextKey, nextCost));
                }

            }
        }

        return -1;
    }

    private String reversedPrefix(String s, int len){
        StringBuilder sb = new StringBuilder(s.substring(0,len));

        return sb.reverse().toString() + s.substring(len);
    }

    private String toKey(int[]nums){
        StringBuilder sb = new StringBuilder("");

        for(int x : nums){
            sb.append(x);
        }

        return sb.toString();
    }

    private class State{
        String key;
        long cost;

        State(String key, long cost){
            this.key = key;
            this.cost = cost;
        }
    }

}