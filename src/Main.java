//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        OuterClass out=new OuterClass();
        OuterClass.InnerClass2 o=out.new InnerClass2();
        o.find();


        Outer oo=new Outer();
        oo.display1();

        OuterClass2 o2=new OuterClass2();
        o2.print1();
    }
}