import java.util.ArrayList;
import java.util.Arrays;

public class project3 {
    public static void main(String[] args) {
        CallStack cs = new CallStack(3);
        StackFrame sf1 = new StackFrame("main", new String[] {});
        //cs.push(sf1);

        //System.out.println(cs.removeBottom().displayName());
        System.out.println(cs.isEmpty());
        System.out.println(cs.size());
        //System.out.println(cs.peek().displayName());
    }
}