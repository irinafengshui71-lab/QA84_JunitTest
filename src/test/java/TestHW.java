import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MethodsForTestHW {

    @Test
    public void testConcatWithSym(){
        String res;
        res = MethodsForTest.concatWithSym(null, "money", '#');
        assertNull(res);
        res = MethodsForTest.concatWithSym("hello", null, '#');
        assertNull(res);
        res = MethodsForTest.concatWithSym(null, null, '#');
        assertNull(res);

        res = MethodsForTest.concatWithSym("", "", '#');
        assertEquals("#", res);
        res = MethodsForTest.concatWithSym("hello", "money", '#');
        assertEquals("hello#money", res);
        res = MethodsForTest.concatWithSym("java", "test", '*');
        assertEquals("java*test", res);
        res = MethodsForTest.concatWithSym("good", "day", ' ');
        assertEquals("good day", res);

    }
    @Test
    public void testConcatStrs(){
        String res;
        String[] ar1 = {"hello", "bye", "money", "happy"};
        String[] ar2 = {"yes", "no", "maybe"};
        res = MethodsForTest.concatStr(null, ar2, 1, 1);
        assertNull(res);
        res = MethodsForTest.concatStr(ar1, null, 1, 1);
        assertNull(res);
        res = MethodsForTest.concatStr(null, null, 1, 1);
        assertNull(res);
        res = MethodsForTest.concatStr(ar1, ar2, 4, 1);
        assertNull(res);
        res = MethodsForTest.concatStr(ar1, ar2, 1, 3);
        assertNull(res);
        res = MethodsForTest.concatStr(ar1, ar2, -1, 1);
        assertNull(res);
        String[] empty = {};
        res = MethodsForTest.concatStr(empty, ar2, 0, 1);
        assertNull(res);
        res = MethodsForTest.concatStr(ar1, empty, 0, 1);
        assertNull(res);


        res = MethodsForTest.concatStr(ar1, ar2, 1, 1);
        assertEquals("moneyno", res);
        res = MethodsForTest.concatStr(ar1, ar2, 0, 0);
        assertEquals("helloyes", res);

    }

}

