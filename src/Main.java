import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Primitive variables
        char c=97;
        byte b=4;
        long l=100l;
        short s=20;
        float f=23.43f;
        double d=43.43d;
        boolean bl = false;  //Default value is false
        int i=46;

        System.out.println(c);
        System.out.println(b);
        System.out.println(l);
        System.out.println(s);
        System.out.println(f);
        System.out.println(d);
        System.out.println(bl);
        System.out.println(i);
        System.out.println("/////////////////////////////////////////");

        TypeConversion t=new TypeConversion();
        t.converison();

    }
}