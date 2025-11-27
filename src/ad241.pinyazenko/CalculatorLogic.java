package ad241.pinyazenko;

public class CalculatorLogic {
    public static double calculateBMR(double weight, double height, int age, String gender) {
        if (gender.equals("Чоловіча")) {
            return (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } else {
            return (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }
    }

    public static double calculateTDEE(double bmr, String activity) {
        double multiplier = switch (activity) {
            case "Мала" -> 1.375;
            case "Середня" -> 1.55;
            case "Висока" -> 1.725;
            default -> 1.2;
        };
        return bmr * multiplier;
    }

    public static double calculateTarget(double tdee, String goal) {
        if (goal.equals("Схуднення")) {
            return tdee - 400;
        } else {
            return tdee + 400;
        }
    }
}

