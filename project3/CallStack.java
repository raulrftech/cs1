public class CallStack {
    private StackFrame head;
    private int size;
    private final int maxDepth;

    public CallStack(int maxDepth) {
        this.head = null;
        this.size = 0;
        this.maxDepth = maxDepth;
    }
    private void addFirst(StackFrame frame) {
        frame.next = this.head;
        this.head = frame;
        this.size += 1;
    }
    public void push(StackFrame frame) throws StackOverflowException {
        // puts a frame on top
        if (this.size() + 1 > this.maxDepth) { throw new StackOverflowException("Stack is full"); } else { this.addFirst(frame); }
    }

    public StackFrame pop() throws StackUnderflowException {
        // removes and returns the top frame
        if (this.size() == 0) { throw new StackUnderflowException("Stack is empty"); } else { return this.removeAt(0); }
    }

    public StackFrame peek() throws StackUnderflowException {
        // returns the top frame without removing it
        if (this.size() == 0) { throw new StackUnderflowException("Stack is empty"); } else {
            return this.head;
        }
    }

    public boolean isEmpty() {
        // Whether there are no frames
        return this.size == 0;
    }
    
    public int size() {
        // the current number of frames
        return this.size;
    }

    public int capacity() {
        // the max depth
        return this.maxDepth;
    }

    public StackFrame get(int index) {
        // returns the frame at a position, with 0 being the top
        // TODO: the error message is off by one for non-empty stacks
        if (index < 0 || index > (size - 1)) { throw new IndexOutOfBoundsException(String.format("The desired index(%d) is out of bounds. There are only %d available indices.", index, this.size - 1 < 0 ? this.size : this.size - 1)); }
        if (index == 0) { return this.head; }
        StackFrame ph = this.head; int counter = 0;
        while (ph.next != null && counter != index) {
            ph = ph.next;
            counter += 1;
        }
        return ph;
    }

    public String describe() {
        // builds the TOP -> ... -> null test, using ll traversal, fuck O^2
        StringBuilder sb = new StringBuilder();
        StackFrame ph = this.head;
        sb.append("TOP -> ");
        while (ph != null) {
            sb.append(String.format("%s -> ", ph.displayName()));
            ph = ph.next;
        }
        sb.append("null");
        return sb.toString();
    }

    private StackFrame removeAt(int index) {
        if (index < 0 || index > this.size - 1) { return null; }
        if (index == 0) { 
            StackFrame ph = head;
            this.head = this.head.next;
            this.size -= 1;
            ph.next = null;
            return ph;
        }

        StackFrame prev = this.head; int counter = 0;
        while (prev.next != null && counter != index - 1) {
            prev = prev.next;
            counter += 1;
        }
        StackFrame target = this.get(index);
        prev.next = target.next; target.next = null;
        this.size -= 1;
        return target;
    }

    public StackFrame removeBottom() throws StackUnderflowException {
        // removes and returns the oldest frame, at the bototm
        if (this.size() == 0) { throw new StackUnderflowException("Stack is empty");} else { return this.removeAt(this.size - 1); }
    }
}