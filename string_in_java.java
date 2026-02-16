
public class string_in_java {

    public static void main(String[] args) {
        String str = "Hello, World!";
        System.out.println("Original String: " + str);

        // Length of the string
        int length = str.length();
        System.out.println("Length of the string: " + length);

        // Character at a specific index
        char ch = str.charAt(7);
        System.out.println("Character at index 7: " + ch);

        // Substring
        String substr = str.substring(7, 12);
        System.out.println("Substring from index 7 to 12: " + substr);

        // Convert to uppercase
        String upperStr = str.toUpperCase();
        System.out.println("Uppercase String: " + upperStr);

        // Convert to lowercase
        String lowerStr = str.toLowerCase();
        System.out.println("Lowercase String: " + lowerStr);

        // Replace characters
        String replacedStr = str.replace('o', '0');
        System.out.println("String after replacement: " + replacedStr);

        // Split the string
        String[] words = str.split(", ");
        System.out.println("Splitted Strings:");
        for (String word : words) {
            System.out.println(word);
        }

        // Trim whitespace
        String strWithSpaces = "   Hello, World!   ";
        String trimmedStr = strWithSpaces.trim();
        System.out.println("Trimmed String: '" + trimmedStr + "'");

        // Convert string to character arra
        chararray(str);
    }

    public static void stringbuilderexample() {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(", World!");
        System.out.println("StringBuilder example: " + sb.toString());
    }

    public static void chararray(String str) {
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i));
        }
    }
}
