//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String[] args) {
        StackExample st=new StackExample(5);
        System.out.println("Stack isEmpty? "+ st.isEmpty());
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println("Stack isEmpty? "+ st.isEmpty());
        System.out.println("Top: "+st.top());
        System.out.println("Data Deleted: "+st.pop());
        for(int i:st.stack){
            System.out.println(i);
        }
        System.out.println("Top: "+st.top());




    }
}