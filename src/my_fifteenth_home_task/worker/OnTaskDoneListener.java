package my_fifteenth_home_task.worker;


@FunctionalInterface
public interface OnTaskDoneListener {
    void onDone(String result);
}
