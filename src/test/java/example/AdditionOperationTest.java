package example;
import org.junit.Test;
import static org.junit.Assert.*;


public class AdditionOperationTest {
    @Test
public void tsetAddition(){
    double num1=5;
    double num2=10;
    double expectedsum=num1+num2;
    double actualsum=num1+num2;
    assertEquals(expectedsum, actualsum, 0.01);
}
}
