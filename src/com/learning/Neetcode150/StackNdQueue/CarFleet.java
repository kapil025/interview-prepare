package com.learning.Neetcode150.StackNdQueue;

import java.util.Arrays;
import java.util.Comparator;

public class CarFleet {

    public static void main(String[] args) {

    }

    public int carFleet(int target, int[] position, int[] speed) {
        Car[] cars = new Car[position.length];
        for(int i=0; i< position.length;i++){
            cars[i] = new Car(position[i], ((target - position[i])*1.0)/speed[i]);
        }

        Arrays.sort(cars, new Comparator<Car>() {
            @Override
            public int compare(Car o1, Car o2) {
                return o1.position - o2.position;
            }
        });

        // target - position / speed
        int ans = 0;
        for(int i =position.length -1;i>=0;i--){
            if(cars[i].timeToTarget >= cars[i-1].timeToTarget){
                cars[i-1] = cars[i];
            }else {
                ans++;
            }
        }

        return ans+1;
    }


    class Car{
        int position;
        double timeToTarget;

        public Car(){}

        public Car(int position, double timeToTarget){
            this.position = position;
            this.timeToTarget = timeToTarget;
        }


    }
}
