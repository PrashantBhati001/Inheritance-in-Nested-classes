import org.w3c.dom.ls.LSOutput;

public class OuterClass {
    int instanceVariable=10;
    static int classVariable=20;


    class InnerClass1{
        int innerclass1=30;
    }

    class InnerClass2 extends  InnerClass1{
        int innerclass2=40;
        public void find()
        {
            System.out.println(instanceVariable+classVariable+innerclass2+innerclass1);
        }
    }
}


