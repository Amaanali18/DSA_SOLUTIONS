class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Element> pq = new PriorityQueue<>((a,b) -> b.value - a.value);
        Map<Integer,Integer> map = new HashMap<>();
        for(int x : nums) map.put(x,map.getOrDefault(x,0)+1);
        for(int key : map.keySet()) pq.offer(new Element(key,map.get(key)));
        int[] ans = new int[k];
        int i = 0;
        while(k-- > 0){
            Element e = pq.poll();
            ans[i++] = e.key;
        }
        return ans;
    }
}
class Element{
    int key;
    int value;
    public Element(int key , int value){
        this.key = key;
        this.value = value;
    }
}