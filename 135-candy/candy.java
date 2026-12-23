class Solution {
    public int candy(int[] ratings) {
        
    int len=ratings.length;
    int[] candies=new int[len];
    // Give every child 1 candy
    for(int i=0;i<len;i++){
        candies[i]=1;
    }
     // Left to right
    for(int i=1;i<len;i++){
        if(ratings[i]>ratings[i-1]){
            candies[i]=candies[i-1]+1;
        }
    }
        // Right to left
    for(int i=len-2;i>=0;i--){
        if(ratings[i]>ratings[i+1]){
            candies[i]=Math.max(candies[i],candies[i+1]+1);
          // candies[i]=candies[i+1]+1;
        }
    }
      
     int sum=0;
     for(int i=0;i<len;i++){
        sum+=candies[i];
     }
     return sum;
    }
}