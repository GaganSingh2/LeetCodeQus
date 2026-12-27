class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        // boolean flag[] = new boolean[101];
        // for(int bulb: bulbs){
        //     flag[bulb] = !flag[bulb];
        // }

        // List<Integer> res = new ArrayList<>();
        // for(int i=1; i<=100; i++){
        //     if(flag[i]){
        //         res.add(i);
        //     }
        // }
        // return res;


        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int bulb: bulbs){
            freq.put(bulb, freq.getOrDefault(bulb, 0)+1);
        }

        List<Integer> res = new ArrayList<>();
        for(int bulb: freq.keySet()){
            if(freq.get(bulb) % 2 == 1){
                res.add(bulb);
            }
        }
        Collections.sort(res);
        return res;
    }
}