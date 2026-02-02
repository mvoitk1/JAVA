package inheritance.stack;

import java.util.Stack;

public class LoggingStack extends Stack<Integer> {
    @Override
    public Integer push(Integer item) {
        System.out.println("pushing " + item);
        return super.push(item);
    }

    @Override
    public synchronized Integer pop() {
        int popped = super.pop();
        System.out.println("popping " + popped);
        return popped;
    }

    public void pushAll(Integer... numbers) {
        for (Integer number : numbers) {
            push  (number);
        }
    }


}
