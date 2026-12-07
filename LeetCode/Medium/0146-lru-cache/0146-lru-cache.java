class LRUCache {
    LinkedHashMap<Integer,Integer> map ;
    int cap;
    public LRUCache(int capacity) {
        cap=capacity;
        map= new LinkedHashMap<>(16,0.75f,true);
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            return map.get(key);
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
           // map.remove(key);
            map.put(key,value);
            return;
        }
        if(map.size()==cap){
            int first = map.keySet().iterator().next();
            map.remove(first);
        }
        map.put(key,value);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */