package Week7Content;

import java.util.concurrent.Callable;

public class CallableThread implements Callable { // Callable interface return a value
    // RUnnable interface doesn't return anything because void methos

    private int total;
    @Override
    public Integer call() throws Exception {
        for (int i=1;i<=10;i++){
            total+=i;
        }
        return this.total;
    }

}
