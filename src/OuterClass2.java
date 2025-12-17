public class OuterClass2 extends OuterClass1.InnerClass1{

    OuterClass2()
    {
         new OuterClass1().super();
    }

    public void print1()
    {
        print();
    }

}
