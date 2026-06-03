package reviCalla;

import java.util.concurrent.Callable;

public class ComputationTask implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " is performing calculation...");
        Thread.sleep(2000); // Simulate long-running task
        return 42; // Return computation result
    }
}

