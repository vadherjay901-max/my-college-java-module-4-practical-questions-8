
class MyThread extends Thread
{
    public void run()
    {
        try
        {
            for(int i = 1; i <= 5; i++)
            {
                System.out.println("Thread is running: " + i);
                Thread.sleep(1000);
            }
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}

public class m4q8
{
    public static void main(String args[])
    {
        MyThread t = new MyThread();

        System.out.println("Thread is created");

        t.start();

        try
        {
            t.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        System.out.println("Main thread finished");
    }
}
