class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean flag[] = new boolean[101];
        for(int bulb: bulbs){
            flag[bulb] = !flag[bulb];
        }

        List<Integer> res = new ArrayList<>();
        for(int i=1; i<=100; i++){
            if(flag[i]){
                res.add(i);
            }
        }
        return res;


        // HashMap<Integer,Integer> freq = new HashMap<>();
        // for(int i=0; i<bulbs.size(); i++){
        //     freq.put(bulbs.get(i), freq.getOrDefault(bulbs.get(i), 0)+1);
        // }
        // List<Integer> result = new ArrayList<>();
        // for(Map.Entry<Integer,Integer> entry: freq.entrySet()){
        //     // System.out.println(entry.getKey()+" "+entry.getValue());
        //     if(entry.getValue() % 2 == 1){
        //         result.add(entry.getKey());
        //     }
        // }
        // Collections.sort(result);
        // return result;
    }
}