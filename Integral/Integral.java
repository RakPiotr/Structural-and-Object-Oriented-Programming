/**
 * A utility class for calculating integrals using various methods.
 * This class supports numerical methods (Midpoint and Trapezoidal) as well as analytical integration.
 */
public class Integral {

    /**
     * The frequency of subdivisions for numerical integration.
     * A higher frequency increases accuracy but takes more time.
     */
    static int FREQUENCY = 1_000_000;

    /**
     * Calculates the integral of a given function using the Midpoint Method.
     *
     * @param lower_limit The lower bound of the integral.
     * @param upper_limit The upper bound of the integral.
     * @param function    The mathematical function as a string (e.g., "2x^2+3x+1").
     * @return The estimated value of the integral using the Midpoint Method.
     */
    public static double calculate_with_midpoint(double lower_limit, double upper_limit, String function) {
        double total_value = 0.0; // Initialize sum of function values
        int count = 0; // Number of midpoint evaluations

        // Evaluate the function at midpoints of intervals
        for (double i = lower_limit; i <= upper_limit; i += 1.0 / FREQUENCY) {
            total_value += find_value(i, function);
            count++; // Increment count
        }

        // Return the average value as the result
        return total_value / count;
    }

    /**
     * Calculates the integral of a given function using the Trapezoidal Method.
     *
     * @param lower_limit The lower bound of the integral.
     * @param upper_limit The upper bound of the integral.
     * @param function    The mathematical function as a string (e.g., "2x^2+3x+1").
     * @return The estimated value of the integral using the Trapezoidal Method.
     */
    public static double calculate_with_trapezoidals(double lower_limit, double upper_limit, String function) {
        double previous_value = find_value(lower_limit, function); // Evaluate at the start
        double value;
        double total_area = 0.0; // Accumulate the area under the curve

        // Iterate through small intervals
        for (double i = lower_limit + 1.0 / FREQUENCY; i <= upper_limit; i += 1.0 / FREQUENCY) {
            value = find_value(i, function);
            total_area += (value + previous_value) * (1.0 / FREQUENCY) / 2; // Trapezoidal formula
            previous_value = value; // Update previous value
        }

        return total_area;
    }

    /**
     * Calculates the definite integral using the analytical antiderivative of the function.
     *
     * @param lower_limit The lower bound of the integral.
     * @param upper_limit The upper bound of the integral.
     * @param function    The mathematical function as a string (e.g., "2x^2+3x+1").
     * @return The exact value of the integral using the antiderivative.
     */
    public static double calculate_with_analysis(double lower_limit, double upper_limit, String function) {
        return find_value(upper_limit, antiderivative(function)) - find_value(lower_limit, antiderivative(function));
    }

    /**
     * Computes the antiderivative of a polynomial function.
     * This method assumes the input function is in the form of a polynomial.
     *
     * @param function The polynomial function as a string (e.g., "2x^2+3x+1").
     * @return The antiderivative of the function as a string.
     */
    public static String antiderivative(String function) {
        function = function.replaceAll("\\s", ""); // Remove spaces
        String[] terms = function.split("(?=[+-])"); // Split terms by '+' or '-'
        StringBuilder result = new StringBuilder();

        for (String term : terms) {
            if (term.contains("x")) {
                if (term.contains("^")) {
                    // Handle terms like "3x^2"
                    String[] parts = term.split("x\\^");
                    double coefficient = parts[0].isEmpty() || parts[0].equals("+") ? 1.0 : parts[0].equals("-") ? -1.0 : Double.parseDouble(parts[0]);
                    int exponent = Integer.parseInt(parts[1]);
                    int newExponent = exponent + 1;
                    double newCoefficient = coefficient / newExponent;

                    // Append the new term
                    result.append((newCoefficient > 0 && result.length() > 0 ? "+" : ""))
                          .append(newCoefficient == (int) newCoefficient ? (int) newCoefficient : newCoefficient)
                          .append("x^").append(newExponent);
                } else {
                    // Handle terms like "3x"
                    String coefficientStr = term.replace("x", "");
                    double coefficient = coefficientStr.isEmpty() || coefficientStr.equals("+") ? 1.0 : coefficientStr.equals("-") ? -1.0 : Double.parseDouble(coefficientStr);
                    double newCoefficient = coefficient / 2.0;

                    // Append the new term
                    result.append((newCoefficient > 0 && result.length() > 0 ? "+" : ""))
                          .append(newCoefficient == (int) newCoefficient ? (int) newCoefficient : newCoefficient)
                          .append("x^2");
                }
            } else {
                // Handle constant terms
                double constant = Double.parseDouble(term);

                // Append the constant term as "constant*x"
                result.append((constant > 0 && result.length() > 0 ? "+" : ""))
                      .append(constant).append("x");
            }
        }

        return result.toString();
    }

    /**
     * Evaluates a polynomial function for a given value of x.
     *
     * @param x        The value of x to substitute into the function.
     * @param function The function as a string (e.g., "2x^2+3x+1").
     * @return The evaluated result of the function at the given x value.
     */
    public static double find_value(double x, String function) {
        try {
            function = function.replaceAll("\\s", ""); // Remove spaces
            String[] terms = function.split("(?=[+-])"); // Split terms by '+' or '-'

            double result = 0.0;

            for (String term : terms) {
                if (term.contains("x")) {
                    if (term.contains("^")) {
                        // Handle terms like "3x^2"
                        String[] parts = term.split("x\\^");
                        double coefficient = parts[0].isEmpty() || parts[0].equals("+") ? 1.0 : parts[0].equals("-") ? -1.0 : Double.parseDouble(parts[0]);
                        int exponent = Integer.parseInt(parts[1]);
                        result += coefficient * Math.pow(x, exponent);
                    } else {
                        // Handle terms like "3x"
                        String coefficientStr = term.replace("x", "");
                        double coefficient = coefficientStr.isEmpty() || coefficientStr.equals("+") ? 1.0 : coefficientStr.equals("-") ? -1.0 : Double.parseDouble(coefficientStr);
                        result += coefficient * x;
                    }
                } else {
                    // Handle constant terms
                    result += Double.parseDouble(term);
                }
            }

            return result;

        } catch (Exception e) {
            System.out.println("Error evaluating the function: " + e.getMessage());
            return Double.NaN; // Return NaN if there is an error
        }
    }
}