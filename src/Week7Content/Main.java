package Week7Content;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3,4,5,
                TimeUnit.SECONDS, new ArrayBlockingQueue<>(5),new CustomThreadFactory(),
                new CustomRejectionPolicy());   // CustomThreadFactory() - customize the thread


        for (int i=0; i<15;i++){
            threadPoolExecutor.submit(new BaseThread());
        }
        threadPoolExecutor.allowCoreThreadTimeOut(true); // for keep alive time
        threadPoolExecutor.shutdown();
    }
}