import java.util.ArrayList;
import java.util.Collections;

public class SP_189 {

    public static class Job{
        public int id;
        public int deadline;
        public int profit;

        Job(int id,int deadline, int profit){
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    } 

    public static void main(String[] args){

        int JobInfo[][] = {{4,20},{1,10},{1,40},{1,30}};
        ArrayList<Job> jobs = new ArrayList<>();

        //job creating Part
        for(int i=0;i<4;i++){
            jobs.add(new Job(i, JobInfo[i][0], JobInfo[i][1]));
        }

        //sorting part 
        Collections.sort(jobs, (obj1, obj2) -> obj2.profit - obj1.profit);

        //Finding Max DeadLine So Can Create Slot Array
        int max = 0;
        for(int i=0;i<jobs.size();i++){
            Job curr = jobs.get(i);
            max = Math.max(max, curr.deadline);
        }

        boolean slot[] = new boolean[max+1];

        //Assigning Job Calculating Max Profit
        int MaxProfit = 0;

        for(int i=0;i<jobs.size();i++){

            Job curr = jobs.get(i);
            int deadline = curr.deadline;
            while(deadline != 0){

                if(slot[deadline] == false){
                    slot[deadline] = true;
                    MaxProfit += curr.profit;
                    System.out.println("Job : "+(i+1));
                    break;
                }

                deadline--;
            }

        }

        System.out.println(MaxProfit);
    }
}
