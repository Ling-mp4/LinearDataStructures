package assignment2;

import java.util.LinkedList;

public class Greedy {

    public static LinkedList<Activity> activitySelection(LinkedList<Activity> activities) {     // this function will add activities to list that none of them will overlap each other
        // TASK 1.B.a
        LinkedList<Activity> temp = new LinkedList<>();     // I create a new Linked list called temp
        temp.add(activities.getFirst());                    // I add the first activity to the list temp as the list is fully empty
        Activity last = activities.getFirst();              // And created a new variable called last which is the last value added to the list

        for (int i = 1; i < activities.size(); i++) {       // A for loop that will repeat until all activities have been cycled through
            Activity current = activities.get(i);           // A variable called current which gets an activity with the index of i
                                                            // i increases by 1 with each cycle
            if (!last.overlap(current)) {                   // if the last activity added doesn't overlap with the current one
                temp.add(current);                          // the current activity is added to the temp list
                last = current;                             // and last is now updated with the newly added activity
            }
        }
        return temp;                                        // returns temp list of activities that do not overlap
    }

    public static LinkedList<Integer> makeChange(int amount, int[] denominations) {     // Adds values from denomination that will add up to amount
        // TASK 1.B.b
        LinkedList<Integer> temp = new LinkedList<>();      // New linked list created called temp

        for (int i = 0; i < denominations.length; i++) {    // For loop which will repeat until all denominations have been cycled through
            while (denominations[i] <= amount) {            // while loop which repeats while denomination is less than the amount
                temp.add(denominations[i]);                 // If the denomination is less then the amount, it will be added to the temp list
                amount -= denominations[i];                 // and it will subtract that number from the amount
            }                                               // until the amount hits 0

        }
        return temp;                                        // returns temp list which contains the values that add up to the amount
    }

    public static void main(String[] args) {
        LinkedList<Activity> activities = new LinkedList<Activity>();
        activities.add(new Activity(1,1, 4));
        activities.add(new Activity(2, 3, 5));
        activities.add(new Activity(3, 0, 6));
        activities.add(new Activity(4, 5, 7));
        activities.add(new Activity(5, 3, 8));
        activities.add(new Activity(6, 5, 9));
        activities.add(new Activity(7, 6, 10));
        activities.add(new Activity(8, 8, 11));
        activities.add(new Activity(9, 8, 12));
        activities.add(new Activity(10, 2, 13));
        activities.add(new Activity(11, 12, 14));
        activitySelection(activities).forEach(a -> a.print());

        System.out.println();
        makeChange(1234, new int[] { 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 }).forEach(i -> System.out.println(i));
    }
}
