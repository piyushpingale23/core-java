
package com.core.java.java_15;

/*
 * Java 15 Feature: Text Blocks
 *
 * Text Blocks became a permanent feature in Java 15 (JEP 378).
 *
 * Why Text Blocks?
 * - Before Java 15, multiline strings required \n and concatenation.
 * - Double quotes inside strings required escaping using \".
 * - Text Blocks make multiline strings easier to read and maintain.
 *
 * Syntax:
 *
 * String str = """
 *     Multiline content
 *     """;
 *
 * Important Rules:
 *
 * 1. Opening delimiter (""") must be followed by a line terminator.
 * 2. Content cannot start on the same line as the opening delimiter.
 * 3. Closing delimiter can be on the same line as the last content.
 * 4. Common incidental indentation is automatically removed.
 * 5. Line breaks are preserved.
 * 6. Escape sequences like \n, \t and \\ are supported.
 * 7. Position of the closing delimiter affects indentation
 *    and whether the string ends with a newline.
 */

public class TextBlocksExample {

    public static void main(String[] args) {

        // ------------------------------------------------
        // 1. Traditional String
        // ------------------------------------------------

        // Before Java 15, multiline strings were written
        // using concatenation and explicit \n characters.

        String traditional = "{\n" +
                "    \"name\": \"Java\",\n" +
                "    \"version\": 15\n" +
                "}";

        System.out.println("Traditional String:");
        System.out.println(traditional);


        // ------------------------------------------------
        // 2. Text Block
        // ------------------------------------------------

        // Opening delimiter must be followed by a line terminator.
        // No need to use concatenation or explicit \n.

        String textBlock = """
                {
                    "name": "Java",
                    "version": 15
                }""";

        System.out.println("\nText Block:");
        System.out.println(textBlock);


        // ------------------------------------------------
        // 3. Text Block with SQL
        // ------------------------------------------------

        // Text Blocks are useful for writing SQL queries
        // because formatting and line breaks are preserved.

        String sql = """
                SELECT name, salary
                FROM employee
                WHERE salary > 50000
                """;

        System.out.println("\nSQL Query:");
        System.out.println(sql);


        // ------------------------------------------------
        // 4. Double Quotes
        // ------------------------------------------------

        // Unlike traditional strings, double quotes
        // do not need escaping inside a text block.

        String message = """
                He said, "Java is powerful!"
                """;

        System.out.println("\nMessage:");
        System.out.println(message);


        // ------------------------------------------------
        // 5. Incidental Indentation
        // ------------------------------------------------

        // Java automatically removes common indentation.
        //
        // Hello -> 8 spaces
        // Java  -> 12 spaces
        // World -> 8 spaces
        //
        // Common 8 spaces are removed.
        // Java retains 4 spaces.

        String indentation = """
                Hello
                    Java
                World
                """;

        System.out.println("\nIndentation Example:");
        System.out.println(indentation);


        // ------------------------------------------------
        // 6. Escape Sequences
        // ------------------------------------------------

        // Escape sequences are still supported.

        String escapeExample = """
                Hello\tJava
                Welcome\nDeveloper
                """;

        System.out.println("\nEscape Example:");
        System.out.println(escapeExample);


        // ------------------------------------------------
        // 7. Closing Delimiter Position
        // ------------------------------------------------

        // Closing delimiter on a separate line:
        // The resulting string ends with a newline.

        String withNewline = """
                Hello
                World
                """;

        // Closing delimiter on the same line as content:
        // The resulting string does not end with a newline.

        String withoutNewline = """
                Hello
                World""";

        System.out.println("\nWith Newline:");
        System.out.println(withNewline);

        System.out.println("Without Newline:");
        System.out.println(withoutNewline);


        // ------------------------------------------------
        // 8. Check String Length and Newline
        // ------------------------------------------------

        System.out.println("\nEnds with newline:");

        System.out.println(withNewline.endsWith("\n"));    // true
        System.out.println(withoutNewline.endsWith("\n")); // false


        // ------------------------------------------------
        // 9. Text Block Limitation
        // ------------------------------------------------

        // Invalid syntax:
        // String invalid = """Hello Java""";
        //
        // Reason:
        // Opening delimiter must be followed by a line
        // terminator. Content cannot start on the same line.
        //
        // Correct syntax:

        String valid = """
                Hello Java""";

        System.out.println("\nValid Text Block:");
        System.out.println(valid);

    }
}
