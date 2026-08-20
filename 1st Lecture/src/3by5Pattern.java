class main {

    public static void main(String[] args) {
        int row = 1;

        while (row <= 5) {
            int column = 1;
            while (column <= 3) {
                System.out.print("*");
                column++;
            }
            System.out.println();
            row++;
        }
    }
}