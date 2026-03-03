public class OOPSBanner {

    // O Pattern (9 characters width)
    public static String[] getOPattern() {
        return new String[]{
                "  *****  ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "  *****  "
        };
    }

    // P Pattern (9 characters width)
    public static String[] getPPattern() {
        return new String[]{
                "*******  ",
                "**    ** ",
                "**    ** ",
                "*******  ",
                "**       ",
                "**       ",
                "**       "
        };
    }

    // S Pattern (9 characters width)
    public static String[] getSPattern() {
        return new String[]{
                " ******  ",
                "**       ",
                "**       ",
                " ******  ",
                "      ** ",
                "      ** ",
                " ******  "
        };
    }

    public static void main(String[] args) {

        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        // Printing O O P S
        for (int i = 0; i < o.length; i++) {
            System.out.println(o[i] + "  " + o[i] + "  " + p[i] + "  " + s[i]);
        }
    }
}
