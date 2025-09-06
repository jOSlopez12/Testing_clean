import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class FizzBuzzTest {

    private FizzBuzz game;

    @Before
    public void before() {
        game = new FizzBuzz();
    }

    @Test
    public void should_returnNumbers_whenNotAMultipleOf3Or5() {
        List<String> numbersList = game.getNumbers();
        Assert.assertEquals("1", numbersList.get(0));
        Assert.assertEquals("2", numbersList.get(1));
        Assert.assertEquals("7", numbersList.get(6));
        Assert.assertEquals("13", numbersList.get(12));
    }

    @Test
    public void should_returnFizz_whenMultipleOf3() {
        List<String> numbersList = game.getNumbers();
        Assert.assertEquals("Fizz", numbersList.get(2));  // 3
        Assert.assertEquals("Fizz", numbersList.get(5));  // 6
        Assert.assertEquals("Fizz", numbersList.get(8));  // 9
        Assert.assertEquals("Fizz", numbersList.get(11)); // 12
    }

    @Test
    public void should_returnBuzz_whenMultipleOf5() {
        List<String> numbersList = game.getNumbers();
        Assert.assertEquals("Buzz", numbersList.get(4));   // 5
        Assert.assertEquals("Buzz", numbersList.get(9));   // 10
        Assert.assertEquals("Buzz", numbersList.get(19));  // 20
        Assert.assertEquals("Buzz", numbersList.get(24));  // 25
    }

    @Test
    public void should_returnFizzBuzz_whenMultipleOf3And5() {
        List<String> numbersList = game.getNumbers();
        Assert.assertEquals("FizzBuzz", numbersList.get(14)); // 15
        Assert.assertEquals("FizzBuzz", numbersList.get(29)); // 30
        Assert.assertEquals("FizzBuzz", numbersList.get(59)); // 60
        Assert.assertEquals("FizzBuzz", numbersList.get(89)); // 90
    }
}
