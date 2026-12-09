import java.awt.Color;

public class Week6LabProblem1 {

    /**
     *
     *
     * @param first the first color
     * @param second the second color
     * @return
     */
    public static boolean isBrighter(Color first, Color second) {
        int count = 0;
        if (first.getBlue() > second.getBlue()) {
            // This is the postfix increment operator
            // the expression 'count++' evaluates to the current
            // value of count, then stores the value count+1 in
            // memory.
            // If count is 5, count++ evaluates to 5 and stores 6
            count++;
        }
        if (first.getRed() > second.getRed()) {
            // This is the compound assignment operator.
            // It is similar to count = count + 1, but will
            // perform implicit casts.
            count += 1;
        }
        else (first.getGreen() > second.getGreen()) {
            // This is the prefix increment operator
            // the expression '++count' store count+1 in memory, then
            // returns the new value
            // If count is 5, count++ evaluates to 6 and stores 6
            ++count;
        }

        return count > 1;
    }

    /**
     * Given a filename, decides whether the file is a text file.
     *
     * @param filename the name of the file
     * @return whether the file is a text file
     */
    public static void printEditable(String filename) {
        
        if (filename != null ||
             filename.endsWith("txt") ||
             filename.endsWith("java") ||
             filename.endsWith("jsh")) {
             System.out.printf("'%s' is editable!\n", filename);
        }
     else {
            System.out.printf("'%s' is not editable.\n", filename);
        }
    }
    
    Public static void main(String[] args) {
        Color black = new Color(0, 0, 0);
        Color huskyGold = new Color(255, 206, 0);

        if (isBrighter(black, huskyGold)) {
            System.out.println("D:");
        }
        else {
            System.out.println(":D");
        }

       printeditable("Week6Lab.java");
    }
}
//add your own if else check.