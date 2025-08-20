public class StackExample {
    int[] stack;
    int size;
    int top;

    public StackExample (int size) {
        this.size = size;
        this.stack = new int[size];
        this.top = -1;
    }

    public  void push (int value) {
        if(top==(size-1)){
            System.out.println("Stack overflow");
        }
        else if(top==-1){
            top=top+1;
            stack[top] = value;
        }else {
            top=top+1;
            stack[top] = value;

        }
    }

    public  int pop () {
        if(top==-1){
            System.out.println("Stack underflow");
            return -1;
        }
        int element=stack[top];
        top=top-1;
        return  element;
    }

    public  int top () {
        if(top==-1){
            System.out.println("Stack underflow");
            return -1;
        }
        int element=stack[top];
        return  element;
    }

    public boolean isEmpty () {
        if(top==-1){
            return  true;
        }
        return  false;
    }
}
