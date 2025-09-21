import org.example.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CalculatorTest {

    @Order(1)
    @Test
    void testCalculatorAdd(){
        Assertions.assertEquals(11, Calculator.add(1, 10));
        Assertions.assertEquals(30, Calculator.add(10, 20));
        Assertions.assertEquals(5, Calculator.add(2, 3));
    }

    @ParameterizedTest
    @CsvSource({
            "1, 10, 11",
            "10, 20, 30",
            "2, 3, 5"
    })

    @Order(2)
    void testAddtion(int a, int b, int expect){
        Assertions.assertEquals(expect, Calculator.add(a,b));
    }

    @ParameterizedTest
    @CsvSource({
            "1, 10, 10",
            "10, 20, 200",
            "2, 3, 6"
    })
    void testMultiply(int a, int b, int expect){
        Assertions.assertEquals(expect, Calculator.multiply(a, b));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8, 10})
    void testIsEven(int number){
        Assertions.assertTrue(Calculator.isEven(number));
    }

//    @ParameterizedTest
//    @ValueSource(strings = {"abc", "def", "hij"})
//    void testSring(String word){
//
//    }

    static Stream<List<String>> provideArray(){
        return Stream.of(
                Arrays.asList("abc", "def", "ghi"),
                Arrays.asList("jlk", "mno", "pqr")
        );
    }

    @ParameterizedTest
    @MethodSource("provideArray")
    void testYangPakaiArray(List<String> array){
        Assertions.assertNotNull(array);
    }

//    static Stream<Arguments> provideAddData(){
//        return Stream.of(
//                Arguments.of(1, 10, 11),
//                Arguments.of(2, 3, 5),
//                Arguments.of(10, 20, 30)
//        );
//    }

//    Memanggil data dari class lain
    @ParameterizedTest
    @MethodSource("TestData#provideAddData")
    void testAddPakaiMethod(int a, int b, int expect){
        Assertions.assertEquals(expect, Calculator.add(a, b));
    }
}
