package ie.atu.sw;

import java.util.Scanner;

public class Menu {
	private Runner runner;
	private Scanner scanner = new Scanner(System.in);

	public Menu(Runner runner) {
		this.runner = runner;
	}
	
	public void printHeader() throws Exception {
		System.out.println(ConsoleColour.WHITE);
		System.out.println("************************************************************");
		System.out.println("*     ATU - Dept. of Computer Science & Applied Physics    *");
		System.out.println("*                                                          *");
		System.out.println("*  Word Analogies with Vector Arithmetic & Virtual Threads *");
		System.out.println("*                                                          *");
	}
	
	public void printMenu() {
		boolean showing = true;
		while (showing) {
		//Output a menu of options and solicit text from the user
		System.out.println("************************************************************");
		System.out.println("(1) Enter Path to Embeddings File>");
		System.out.println("(2) Enter Vector Operation>");
		System.out.println("(3) Specify similarity metric (Dot Product, Euclidean, Cosine (default))");
		System.out.println("(4) Specify Output File (default: ./out.txt)");
		System.out.println("(5) Specify number of similar words to print (default: 10)");
		System.out.println("(6) Run");
		System.out.println("(7) Quit");
		System.out.print(ConsoleColour.BLACK_BOLD_BRIGHT);
		System.out.print("Select Option [1-7]>");
		System.out.print(ConsoleColour.WHITE);
		
		int choice = Integer.parseInt(scanner.nextLine().trim());
		switch (choice) {
		    case 1 -> enterPath();
		    case 2 -> enterOperation();
		    case 3 -> enterMetric();
		    case 4 -> enterOutput();
		    case 5 -> enterN();
		    case 6 -> showing = false;
		    case 7 -> enterQuit();
			}
		}
	}
	
	// Setters
	private void enterPath() {
		while (true) {
			System.out.println("(1) Enter Path to Embeddings File>");
			String path = scanner.nextLine();
			if (path.endsWith(".txt")) {
				runner.setPath(path); // Set file path name in Runner
				break;
			} else {
				System.out.println("Invalid input! Input file must be a .txt file (ends with '.txt)'");
			}
		}
	}

	private void enterOperation() {
		System.out.println("(2) Enter Vector Operation>");
		String operation = scanner.nextLine();
		runner.setOperation(operation);
	}

	private void enterMetric() {
		System.out.println("(3) Specify similarity metric (Dot Product, Euclidean, Cosine (default))");
		int metric = Integer.parseInt(scanner.nextLine().trim());
		runner.setMetric(metric);
	}

	private void enterOutput() {
		while (true) {
			System.out.println("(4) Specify Output File (default: ./out.txt)");
			String output = scanner.nextLine();
			if (output.endsWith(".txt")) {
				runner.setOutput(output);
				break;
			} else {
				System.out.println("Invalid input! Input file must be a .txt file (ends with '.txt)'");
			}
		}
	}

	private void enterN() {
		System.out.println("(5) Specify number of similar words to print (default: 10)");
		int n = Integer.parseInt(scanner.nextLine().trim());
		runner.setN(n);
	}

	private void enterQuit() {
		System.out.println("Goodbye!");
	    System.exit(0);
	}

	public void progressMeter() throws Exception {
		System.out.print(ConsoleColour.YELLOW);	//Change the colour of the console text
		int size = 100;							//The size of the meter. 100 equates to 100%
		for (int i =0 ; i < size ; i++) {		//The loop equates to a sequence of processing steps
			printProgress(i + 1, size); 		//After each (some) steps, update the progress meter
			Thread.sleep(10);					//Slows things down so the animation is visible 
		}
		System.out.println("");
		System.out.println("Done!");
		System.out.print(ConsoleColour.WHITE);
	}
	
	/*
	 *  Terminal Progress Meter
	 *  -----------------------
	 */
	public static void printProgress(int index, int total) {
		if (index > total) return;	//Out of range
        int size = 50; 				//Must be less than console width
	    char done = '█';			//Change to whatever you like.
	    char todo = '░';			//Change to whatever you like.
	    
	    //Compute basic metrics for the meter
        int complete = (100 * index) / total;
        int completeLen = size * complete / 100;
        
        /*
         * A StringBuilder should be used for string concatenation inside a 
         * loop. However, as the number of loop iterations is small, using
         * the "+" operator may be more efficient as the instructions can
         * be optimized by the compiler. Either way, the performance overhead
         * will be marginal.  
         */
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
        	sb.append((i < completeLen) ? done : todo);
        }
        
        /*
         * The line feed escape character "\r" returns the cursor to the 
         * start of the current line. Calling print(...) overwrites the
         * existing line and creates the illusion of an animation.
         */
        System.out.print("\r" + sb + "] " + complete + "%");
        
        //Once the meter reaches its max, move to a new line.
        if (done == total) System.out.println("\n");
    }
}

