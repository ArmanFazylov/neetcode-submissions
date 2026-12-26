/*
    cheater solution using existing DS TreeMap
    time: O(nlogn), space: O(n)

*/
class TimeMap {

    private TreeMap<String, String> map;

    public TimeMap() {
        map = new TreeMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        String nKey = key + "-" + String.format("%010d", timestamp);
        map.put(nKey, value);
    }
    
    public String get(String key, int timestamp) {
        String nKey = key + "-" + String.format("%010d", timestamp);
        Map.Entry<String,String> e = map.floorEntry(nKey);
        if (e != null) {
            String resKey = e.getKey();
            // keys must be equal
            if (!resKey.split("-")[0].equals(key)) return "";
            // times should be less than or equal
            int resTime = Integer.parseInt(resKey.split("-")[1]);
            if (resTime <= timestamp) return e.getValue();
        }
        return "";
    }
}
