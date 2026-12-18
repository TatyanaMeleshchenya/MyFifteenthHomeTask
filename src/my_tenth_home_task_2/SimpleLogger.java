package my_tenth_home_task_2;

import java.time.LocalDateTime;

public class SimpleLogger implements Logger {
    @Override
    public void log(String msg) {
        System.out.println("[" + LocalDateTime.now() + "] " + msg);
    }
}
