
import java.util.*;

public class MirrorMath {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String number = scanner.nextLine().trim();
        String mirrorOps = scanner.nextLine().trim();

        List<Integer> validDigits = new ArrayList<>();

        for (int i = 0; i < number.length(); i++) {
            int digit = Character.getNumericValue(number.charAt(i));
            char operation = mirrorOps.charAt(i);

            int mirroredDigit = getMirroredDigit(digit, operation);
            if (mirroredDigit != -1) {
                validDigits.add(mirroredDigit);
            }
        }

        // Form the smallest possible number
        if (validDigits.isEmpty()) {
            System.out.println(0);
        } else {
            Collections.sort(validDigits);

            StringBuilder result = new StringBuilder();
            boolean leadingZero = true;

            for (int digit : validDigits) {
                if (digit != 0 || !leadingZero) {
                    result.append(digit);
                    leadingZero = false;
                }
            }

            // If result is empty (all zeros), output single zero
            if (result.length() == 0) {
                result.append("0");
            }

            System.out.println(result.toString());
        }

        scanner.close();
    }

    private static int getMirroredDigit(int digit, char operation) {
        // Seven-segment display mirroring rules
        // Based on which digits remain valid after mirroring operations

        switch (operation) {
            case 'L': // Mirror on left side (horizontal flip)
            case 'R': // Mirror on right side (horizontal flip)  
                switch (digit) {
                    case 0: return 0; // 0 symmetric horizontally
                    case 1: return 1; // 1 symmetric horizontally
                    case 2: return -1; // 2 becomes invalid
                    case 3: return -1; // 3 becomes invalid  
                    case 4: return -1; // 4 becomes invalid
                    case 5: return -1; // 5 becomes invalid
                    case 6: return -1; // 6 becomes invalid
                    case 7: return -1; // 7 becomes invalid
                    case 8: return 8; // 8 symmetric horizontally
                    case 9: return -1; // 9 becomes invalid
                    default: return -1;
                }

            case 'U': // Mirror on top side (vertical flip)
            case 'D': // Mirror on bottom side (vertical flip)
                switch (digit) {
                    case 0: return 0; // 0 symmetric vertically
                    case 1: return 1; // 1 symmetric vertically  
                    case 2: return 5; // 2 becomes 5 when vertically flipped
                    case 3: return -1; // 3 becomes invalid
                    case 4: return -1; // 4 becomes invalid
                    case 5: return 2; // 5 becomes 2 when vertically flipped
                    case 6: return -1; // 6 becomes invalid
                    case 7: return -1; // 7 becomes invalid
                    case 8: return 8; // 8 symmetric vertically
                    case 9: return -1; // 9 becomes invalid
                    default: return -1;
                }

            case 'S': // Skip - use digit as-is
            default:
                return digit;
        }
    }
}