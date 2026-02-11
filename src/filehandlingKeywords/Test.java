package filehandlingKeywords;
public class Test {

    public static void main(String[] args) {

        // Calling STATIC method
        Utils.openBrowser();   // ✅ no object needed

        // Calling NON-STATIC method
        Utils u = new Utils(); // ✅ object required
        u.closeBrowser();
    }
}
