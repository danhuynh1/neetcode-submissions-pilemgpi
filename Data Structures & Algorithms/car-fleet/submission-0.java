class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        int n = position.length;

        double[][] pairs = new double[n][2];
        
//Each car with its speed
        for (int i = 0; i < n; i++){
            pairs[i][0] = position[i];
            pairs[i][1] = speed[i];
        }

//Reverse Sorted 
        Arrays.sort(pairs,(a, b) -> Double.compare(b[0],a[0]));

        int fleetCount = 0;


        //
        double[] timeToArrive = new double[n];
        for(int i =0; i< n; i++){
            // Time To Reach for the Car is =  (Target - Starting position ) / Speed
            timeToArrive[i] = (target - pairs[i][0]) / pairs[i][1]; 
//Check if the current car will intersect by seeing if the car behind it takes less time to arrive.
            if(i >= 1 && timeToArrive[i] <= timeToArrive[i-1]){
                //Simulating popping from Stack.. we are Replacing the faster car with the speed of the car it is now in fleet
                timeToArrive[i] = timeToArrive[i-1];
            }else{
                fleetCount++;
            }
        }
        return fleetCount;
    }
}
