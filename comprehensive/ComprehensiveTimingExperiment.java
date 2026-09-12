package comprehensive;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import timing.TimingExperiment;

/**
 *
 * @author Modified by Roanan
 * @version Don't want to keep updating this
 */
public class ComprehensiveTimingExperiment extends TimingExperiment {

	private static String problemSizeDescription = "N";
	private static int problemSizeMin = 1000;
	private static int problemSizeCount = 50;
	private static int problemSizeStep = 1000;
	private static int experimentIterationCount = 30;

	private String numPhrases;
	private static final int EXPERIMENT_MODE = 4;

	public static void main(String[] args) {
		ComprehensiveTimingExperiment timingExperiment = new ComprehensiveTimingExperiment();
		timingExperiment.printResults();
	}

	public ComprehensiveTimingExperiment() {
		super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
	}

	/**
	 * Sets up timing experiment
	 * 
	 * @param problemSize - size of the problem
	 */
	protected void setupExperiment(int problemSize) {
		this.numPhrases = "" + problemSize;

		switch (EXPERIMENT_MODE) {
		case 1 -> { // Collect running times while increasing the number of non-terminals in the input grammar. 
			List<String> grammar = new ArrayList<>();
			grammar.add("{\n<start>");
			for (int i = 0; i < problemSize; i++) {
				grammar.add("<N" + i + ">");
			}
			grammar.add("}\n");

			for (int i = 0; i < problemSize; i++) {
				grammar.add("{\n<N" + i + ">");
				grammar.add("phrase" + i);
				grammar.add("}\n");
			}

			try {
				writeGrammarToFile(grammar, "src/comprehensive/generatedGrammar.g");
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		case 2 -> { // Collect running times while increasing the number of production rules per non-terminal in the input grammar.
			List<String> grammar = new ArrayList<>();
			grammar.add("{\n<start>");
			grammar.add("<N>");
			grammar.add("}\n");

			grammar.add("{\n<N>");
			for (int i = 0; i < problemSize; i++) {
				grammar.add("rule" + i);
			}
			grammar.add("}\n");

			try {
				writeGrammarToFile(grammar, "src/comprehensive/generatedGrammar.g");
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		case 3 -> { // Collect running times while increasing the number of non-terminals per production rule in the input grammar.
			  List<String> grammar = new ArrayList<>();

			    // 1. Create <combo> -> <N0> <N1> ... <N(problemSize-1)>
			    grammar.add("{");
			    grammar.add("<start>");
			    StringBuilder comboRule = new StringBuilder();
			    for (int i = 0; i < problemSize; i++) {
			        comboRule.append("<N").append(i).append("> ");
			    }
			    grammar.add(comboRule.toString().trim());
			    grammar.add("}");

			    // 2. Create one section for each <Ni>
			    for (int i = 0; i < problemSize; i++) {
			        grammar.add("{");
			        grammar.add("<N" + i + ">");
			        grammar.add("word" + i);
			        grammar.add("}");
			    }

			    try {
					writeGrammarToFile(grammar, "src/comprehensive/generatedGrammar.g");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
		case 4 -> { // Collect running times while increasing the number of phrases generated, for the same medium-sized input grammar.
			// No grammar generation; use existing static file.
		}

		}

	}

	/**
	 * Runs timing experiment
	 */
	protected void runComputation() {
		try {
			String grammarFile = EXPERIMENT_MODE == 4 ? "src/comprehensive/comprehensiveTest.g" : "src/comprehensive/generatedGrammar.g";
			RandomPhraseGenerator.main(new String[] { grammarFile, numPhrases });
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void writeGrammarToFile(List<String> grammarLines, String path) throws IOException {
		java.nio.file.Files.write(new File(path).toPath(), grammarLines);
	}

}