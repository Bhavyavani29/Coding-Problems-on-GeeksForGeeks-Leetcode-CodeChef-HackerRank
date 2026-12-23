import java.util.Scanner;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int x = scanner.nextInt();
            String s = scanner.next();
            
            int carlsenPoints = 0;
            int chefPoints = 0;
            
            // Calculate points for each game
            for (int i = 0; i < s.length(); i++) {
                char outcome = s.charAt(i);
                if (outcome == 'C') {
                    carlsenPoints += 2;
                } else if (outcome == 'N') {
                    chefPoints += 2;
                } else {
                    carlsenPoints += 1;
                    chefPoints += 1;
                }
            }
            
            // Determine prize money based on scores
            if (carlsenPoints > chefPoints) {
                System.out.println(60 * x);
            } else if (carlsenPoints == chefPoints) {
                System.out.println(55 * x);
            } else {
                System.out.println(40 * x);
            }
        }
        
        scanner.close();
    }
}