package greedy;

public class GasStation {

    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalDiff = 0, currentTank = 0, start = 0;

        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalDiff += net;
            currentTank += net;

            if (currentTank < 0) {
                start = i + 1;
                currentTank = 0;
            }
        }

        return totalDiff >= 0 ? start : -1;

    }
}
