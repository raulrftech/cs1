import java.util.ArrayList;
import java.util.Arrays;

public class project3 {
    public static void main(String[] args) {
        CallStack cs = new CallStack(3);
        StackFrame sf1 = new StackFrame("main", new String[] {});
        ExecutionEngine ee = new ExecutionEngine(2);
        ArrayList<String> al = new ArrayList<>(); al.add("CALL foo,bar"); 
        System.out.println(ee.execute(al));
    }
}