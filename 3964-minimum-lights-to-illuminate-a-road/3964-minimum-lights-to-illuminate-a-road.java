class Solution {
    public int minLights(int[] lights) {
    int n = lights.length;
     int[] ev = new int[n + 1];

     for(int i = 0 ; i<n ; i++){
        if(lights[i] != 0){
            int st = Math.max(0, i - lights[i]);
            int end = Math.min(n-1,i + lights[i]);

            ev[st] += 1;
            ev[end + 1] += -1;
         }
     }

     for(int i = 1; i<=n ; i++){
        ev[i] += ev[i-1];
     }
    int count = 0;
    int i = 0;
    while(i<n){
        if(ev[i] > 0){
            i++;
        }else{
            count++;
            i+=3;
        }
    }
     
return count;

    }
}