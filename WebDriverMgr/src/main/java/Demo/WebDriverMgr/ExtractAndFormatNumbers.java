package Demo.WebDriverMgr;

public class ExtractAndFormatNumbers {
	 public static void main(String[] args) {
	        // Input string
	        String input = "ab2cd21c2d24";

	        // Split the input into parts using a regular expression to extract numbers
	        String[] numbers = input.split("\\D+");

	        // Use a StringBuilder to store the output
	        StringBuilder output = new StringBuilder();

	        // Iterate through the parts
	        for (String number : numbers) {
	            if (!number.isEmpty()) { // Check if the part is not empty
	                output.append(number).append("*");
	            }
	        }

	        // Remove the trailing '*' if present
	        if (output.length() > 0) {
	            output.setLength(output.length() - 1);
	        }

	        // Print the result
	        System.out.println(output.toString());
	    }
}
