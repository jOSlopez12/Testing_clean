import org.junit.Assert;
import org.junit.Test;

public class MoneyUtilTest {

    @Test
    public void MoneyTest() {
        String money = MoneyUtil.format(1000);
        String expected = "$1000.00";
        Assert.assertEquals(expected, money);
    }

    @Test
    public void negativeMoneyTest() {
        String money = MoneyUtil.format(-1000);
        String expected = "-$1000.00";
        Assert.assertEquals(expected, money);
    }
    @Test
    public void euroMoneyTest() {
        String money = MoneyUtil.format(-1000,  "€");
        String expected = "-€1000.00";
        Assert.assertEquals(expected, money);

    }
    @Test(expected = IllegalArgumentException.class)
    public void notNullExceptionMoneyTest() {
        MoneyUtil.format(-1000.0, null);
    }



}


