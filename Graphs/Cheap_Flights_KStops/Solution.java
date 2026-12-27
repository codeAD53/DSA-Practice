package Graphs.Cheap_Flights_KStops;

import java.util.Arrays;

public class Solution {
    public int findCheapestPrice(
        int n, int[][] flights, int k,
        int src, int dst
    ){
        int[] distance = new int[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[src] = 0;

        for(int i = 0; i <= k; i++){
            int[] temp = distance.clone();

            for(int[] flight : flights){
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                if(distance[from] != Integer.MAX_VALUE){
                    temp[to] = Math.min(temp[to], distance[from] + price);
                }
            }
            distance = temp;
        }
        return distance[dst] == Integer.MAX_VALUE 
                                ? -1
                                : distance[dst];
    }
}
