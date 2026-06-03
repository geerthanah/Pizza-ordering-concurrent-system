package reviCalla;

import java.util.concurrent.*;

public class MainFutureDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException, TimeoutException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        ComputationTask task = new ComputationTask();
        Future<Integer> future = null;

        try {
            future = executor.submit(task);
            System.out.println("Task submitted. Future is non-blocking.");

            // Retrieve result with timeout (exceptions propagate)
            Integer result = future.get(5, TimeUnit.SECONDS);
            System.out.println("Result of computation: " + result);
            System.out.println("Task completed? " + future.isDone());

        } finally {
            // Always shutdown the executor
            if (future != null && !future.isDone()) {
                future.cancel(true); // Cancel task if still running
                System.out.println("Task cancelled? " + future.isCancelled());
            }
            executor.shutdown();
            System.out.println("Executor shutdown initiated.");
        }
    }
}
