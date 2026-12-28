class MyHashMap {
    List<Integer> k;
    List<Integer> v;

    public MyHashMap() {
        k= new ArrayList<>();
        v= new ArrayList<>();
    }
    
    public void put(int key, int value) {
        if(!k.contains(key)){
            k.add(key);
            v.add(value);
        }else{
            int x = k.indexOf(key);
            v.set(x,value);
        }
    }
    
    public int get(int key) {
        if(k.contains(key)){
        int x = k.indexOf(key);
        return v.get(x);}
        else{
            return -1;
        }
    }
    
    public void remove(int key) {
        if(k.contains(key)){
        int x = k.indexOf(key);
        v.remove(x);
        k.remove(x);}
        else{
            return;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */