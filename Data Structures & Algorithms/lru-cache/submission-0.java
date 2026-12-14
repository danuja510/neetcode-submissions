class LRUCache {
    private LinkedHashSet<Integer> cache;
    private Map<Integer, Integer> map;
    private int maxSize;
    private int currentSize;

    public LRUCache(int capacity) {
        cache = new LinkedHashSet();
        map = new HashMap();
        maxSize = capacity;
        currentSize = 0;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            cache.remove(key);
            cache.add(key);
            return map.get(key);
        }
        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            cache.remove(key);
            cache.add(key);
            map.put(key, value);
        } else {
            if (currentSize >= maxSize) {
                Integer removed = cache.removeFirst();
                map.remove(removed);
                currentSize--;
            }
            cache.add(key);
            map.put(key, value);
            currentSize++;
        }
    }
}
