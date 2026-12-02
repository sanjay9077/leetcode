class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int ans=0;
        for(int i=0;i<seats.length;i++){
            
                     if(seats[i]>students[i]){
                        ans+=seats[i]-students[i];
                     }
                     else{
                        ans+=students[i]-seats[i];
                     }
            }
            return ans;
        }
    }