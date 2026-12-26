class Solution {
    public boolean[] bulb = new boolean[100];
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        for(int x : bulbs){
            bulb[x-1] = !bulb[x-1];
        }
        List<Integer> arr = new ArrayList<>();
        for(int i=0;i<100;i++){
            if(bulb[i]==true) arr.add(i+1);
        }
        return arr;
    }
}