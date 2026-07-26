public class SP_164 {

    public static class Stack {
        protected int arr[];
        protected int i = -1;

        Stack(int n) {
            arr = new int[n];
        }

        // Check if stack is full
        public boolean isFull() {
            return i == arr.length - 1;
        }

        // Check if stack is empty
        public boolean isEmpty() {
            return i == -1;
        }

        // Push operation
        public void push(int data) {
            if (isFull()) {
                System.out.println("Stack is full");
                return;
            }

            i++;
            arr[i] = data;
        }

        // Pop operation
        public int pop() {
            if (isEmpty()) {
                System.out.println("There is Nothing to pop");
                return -1;
            }

            int element = arr[i];
            i--;
            return element;
        }

        // Peek operation
        public int peek() {
            if (isEmpty()) {
                System.out.println("There is Nothing to peek");
                return -1;
            }

            return arr[i];
        }
    }

    public static void main(String[] args) {
        Stack box = new Stack(5);

        box.push(1);
        box.push(2);
        box.push(3);
        box.push(4);
        box.push(5);

        System.out.println("Top element: " + box.peek());
        System.out.println();

        System.out.println("Popped: " + box.pop());
        System.out.println();

        while (!box.isEmpty()) {
            System.out.println(box.pop());
        }
    }
}