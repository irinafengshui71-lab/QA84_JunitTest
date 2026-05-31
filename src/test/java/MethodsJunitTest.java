import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class MethodsJunitTest {


    public static boolean isPalindrome(String s) {
        if (s == null|| s.isBlank() || s.isEmpty()){
            return false;
        }
        s = s.replace(" ", "");
        s = s.replace("!","");
        s = s.replace("?","");
        s = s.replace(".","");
        if(s.length() == 1)
            return false;
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        String rev = sb.toString();
        return s.equalsIgnoreCase(rev);
    }
        public static String insertFrom(String s, int index, String ins){
            StringBuilder sb = new StringBuilder(s);
            sb.insert(index,ins);
            return sb.toString();

        }

        @Test
void testIsPalindrom(){
      boolean res =MethodsJunitTest.isPalindrome("level");
            assertTrue(res);
            res =MethodsJunitTest.isPalindrome(" level ");
            assertTrue(res);
            res =MethodsJunitTest.isPalindrome("leVel");
            assertTrue(res);
            res =MethodsJunitTest.isPalindrome("242");
            assertTrue(res);
            res =MethodsJunitTest.isPalindrome("5level5");
            assertTrue(res);
            res =MethodsJunitTest.isPalindrome("Name now one man");
            assertTrue(res);
            res =MethodsJunitTest.isPalindrome("\"level\"");
            assertTrue(res);

            res =MethodsJunitTest.isPalindrome("");
            assertFalse(res);
            res =MethodsJunitTest.isPalindrome(" ");
            assertFalse(res);
            res =MethodsJunitTest.isPalindrome("hello");
            assertFalse(res);
            res =MethodsJunitTest.isPalindrome("123");
            assertFalse(res);
            res =MethodsJunitTest.isPalindrome(null);
            assertFalse(res);
            res =MethodsJunitTest.isPalindrome("Level-");
            assertFalse(res);


            }

            @Test
    public void testInserForm(){
               String res = MethodsJunitTest.insertFrom("Hello", 5, "world");
                assertEquals("Hello world", res);
               res = MethodsJunitTest.insertFrom("World", 0, "Hello");
                assertEquals("Hello world", res);
            }

}

/*

Home work TDD
1.
public static int parseAndSum(String s1, String s2){
return 0;
}
S1-> 13   S2-> 2
12 +3 = 15
return 15

in case any error if s1 or s2 null or "" or " " or "abc" -> return 0

Create tests!


if(s == null || s.isBlank()){
    return false;    // in methods rein machen

     // fail("Not yet implemented");
 */