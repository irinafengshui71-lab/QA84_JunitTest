public class MethodsForTestHW {

    public static int String concatWithSum(String s1, String s2, char sum){
        String s1 = "hello";
        String s2 = "money";
        sum = '#';
        try {
            if (s1 == null
            || s2 == null){
                return null;
            }
            return s1 + sum + s2;
        } catch (Exception e) {
            return null;
        }

    }
    public static String concatStrs(String[] ar1, String[] ar2, int index1, int index2)
        String[] ar1 = {"hello", "bye", "money", "happy"};
        String[] ar2 = {"yes","no","maybe"};

}
