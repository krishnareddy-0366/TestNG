package Day_7_Failed_TestCase_Run;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {

    @Test(retryAnalyzer = RetryFailed.class)
    public void AA() {
        String name = "krishna";
        Assert.assertEquals(name, "krishna");
        System.out.println("The real name is: " + name);
    }

    @Test(retryAnalyzer = RetryFailed.class)
    public void BB() {
        String name = "malli";
        Assert.assertEquals(name, "malli");
        System.out.println("The real name is: " + name);
    }

    @Test(retryAnalyzer = RetryFailed.class)
    public void CC() {
        String name = "venkat";
        Assert.assertEquals(name, "venkat");
        System.out.println("The real name is: " + name);
    }

    @Test(retryAnalyzer = RetryFailed.class)
    public void DD() {
        String name = "moin";
        Assert.assertEquals(name, "moin");
        System.out.println("The real name is: " + name);
    }
}
