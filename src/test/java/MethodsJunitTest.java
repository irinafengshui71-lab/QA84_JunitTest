import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MethodsJunitTest {


    public static boolean isPalindrome(String s) {
        if (s == null|| s.isBlank() || s.isEmpty()){
            return false;
        }
        s = s.replace(" ", "");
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
               // fail("Not yet implemented");
            }

}

/*

assertFalse(isPalindrome("hello"));
                assertTrue(isPalindrome("level"));

        res = MethodsJunitTest.isPalindrome("\"Name now one man\"");
assertTrue(res);

if(s == null || s.isBlank()){
    return false;    // in methods rein machen

     // fail("Not yet implemented");
 */