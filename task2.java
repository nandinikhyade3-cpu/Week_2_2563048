class Test
{
    static int x = 10;
    int y;

    static void show()
    {
        System.out.println(x);
    }

    void set(int a)
    {
        y = a;
    }

    void print()
    {
        System.out.println(y + " " + x);
    }
}

class Main
{
    public static void main(String[] args)
    {
        Test t1 = new Test();
        Test t2 = new Test();

        t1.set(5);
        t2.set(8);

        Test.show();

        t1.print();
        t2.print();
    }
}