
public class tillingproblem {

    public static int arrangetile(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        int f1 = arrangetile(n - 1);
        int f2 = arrangetile(n - 2);

        int total = f1 + f2;
        return total;
    }

    public static void removeduplicate(String str, int idx, StringBuilder newstr, boolean map[]) {
        if (idx == str.length()) {
            System.out.println(newstr);
            return;
        }
        char currentchr = str.charAt(idx);
        if (map[currentchr - 'a'] == true) {
            removeduplicate(str, idx + 1, newstr, map);
        } else {
            map[currentchr - 'a'] = true;
            removeduplicate(str, idx + 1, newstr.append(currentchr), map);
        }
    }

    public static void main(String[] args) {
        System.out.println(arrangetile(3));
        String str = "appancollage";
        removeduplicate(str, 0, new StringBuilder(""), new boolean[26]
        );

    }
}
