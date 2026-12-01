class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        /*
       int count=0;
        for(int i=0;i<stones.length();i++){
            if(jewels.indexOf(stones.charAt(i))!=-1){
                count++;
            }
        }
        return count;
    }
}
*/
int count=0;
for(char i: jewels.toCharArray()){
    for(char j:stones.toCharArray()){
        if(i==j){
            count++;
        }
    }
}
return count;
    }
}