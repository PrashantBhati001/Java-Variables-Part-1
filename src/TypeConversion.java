public class TypeConversion
{
    public void converison()
    {
        //Widening or Automatic converison
        byte x=20;
        int var=x;
        System.out.println("Widening: "+var);


        //Downcasting or Explicit casting
        int  b=128;    //if this would have been 128 the output would be -128
        byte d=(byte)b;
        System.out.println("Downcasting: "+d);

        //Promotion during expression
        byte a=10;
        byte z=20;
        int w=a+z;     //During expression they get promoted so a+z will become int ,if you want byte then typecast it
        System.out.println(w);

        //Explicit casting during expression
        byte o=2;
        double p=30;
        double q=o+p;   //This means that during the expression if any of the data is higher  then all of them will be higher only
        System.out.println(q);









    }
}
