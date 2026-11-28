import com.google.googlejavaformat.java.Formatter;
import com.google.googlejavaformat.java.FormatterException;

// class to format raw java code using google's java formatter
// tries to format as a whole file first, then as a method/statement block if needed

// made possible by using the following JavaDoc source: 
// https://javadoc.io/doc/com.google.googlejavaformat/google-java-format/1.5/com/google/googlejavaformat/java/Formatter.html
public class CodeFormatter {

    public static String formatJavaCode(String rawCode) {
        if (rawCode == null || rawCode.trim().isEmpty()) {
            return "";
        }

        try {
            // try formatting as a complete file
            return new Formatter().formatSourceAndFixImports(rawCode);
        } catch (FormatterException e) {
            // if fails, suppress error and return original
            // could try wrapping in class/method if needed but keeping it simple
            return rawCode;
        }
    }

}// class CodeFormatter