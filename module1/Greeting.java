public class Greeting
{
    public static void main(String[] args)
    {
        String name = "bootcamp";

        if (args.length > 0)
        {
            name = args[0];
        }

        System.out.println("Hello, " + name + "!");
        System.out.println("Welcome to the BU CS Foundations Bootcamp.");
    }
}
