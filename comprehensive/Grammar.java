package comprehensive;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.SplittableRandom;

/**
 * A grammar that has the capability to randomly assemble phrases from a given
 * file.
 *
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-07-23
 */
public class Grammar {
	
	private final HashMap<String, ArrayList<ArrayList<PhraseSection>>> dictionary;
	private final SplittableRandom random;
	private final ArrayDeque<PhraseSection> outputStack;
	
	/**
	 * Assembles a grammar from a given grammar file.
	 *
	 * @param file - grammar file this method reads from
	 * @throws IOException - if an error occurs while reading the file
	 */
	public Grammar(File file) throws IOException{
		final BufferedReader reader = new BufferedReader(new FileReader(file));
		dictionary = new HashMap<>();
		random = new SplittableRandom();
		outputStack = new ArrayDeque<>();
		
		// Initialize builders here to avoid reconstruction
		final StringBuilder stringBuilder = new StringBuilder();
		final StringBuilder tagBuilder = new StringBuilder();
		
		while(true) { // Read all lines
			final String nextLine = reader.readLine();
			if(nextLine == null) { // When all lines are read
				break;
			}
			
			// Keep track of brackets
			if (nextLine.equals("{")) {
				String key = reader.readLine();
				final ArrayList<ArrayList<PhraseSection>> phraseOptions = new ArrayList<>();
				ArrayList<PhraseSection> phrase = new ArrayList<>();
				stringBuilder.setLength(0);
				
				lineLoop:
				while(true) {
					char nextCharacter = (char)reader.read();
					switch (nextCharacter){
						case '}' -> { // End of section
							break lineLoop;
						}
						case '\n' -> { // End of line
							phrase.add(new PhraseSection(stringBuilder.toString(),true));
							phraseOptions.add(phrase);
							phrase = new ArrayList<>();
							stringBuilder.setLength(0);
						}
						case '<' -> { // Tag
							tagBuilder.setLength(0);
							tagBuilder.append(nextCharacter);
							buildTag:
							while(true) { // Find the end of the potential tag
								char tagChar = (char)reader.read();
								tagBuilder.append(tagChar);
								switch (tagChar){
									case ' ' -> { // Space contained within tag break, this is not a tag
										stringBuilder.append(tagBuilder.toString());
										break buildTag;
									}
									case '\n' -> { // Tag met end of line early, this is not a tag, move to next line
										stringBuilder.append(tagBuilder.substring(0, tagBuilder.length() - 1)); // Exclude \n
										phrase.add(new PhraseSection(stringBuilder.toString(),true));
										stringBuilder.setLength(0);
										break buildTag;
									}
									case '>' -> { // Tag found without issue, add to phrase
										phrase.add(new PhraseSection(stringBuilder.toString(),true));
										phrase.add(new PhraseSection(tagBuilder.toString(),false));
										stringBuilder.setLength(0);
										break buildTag;
									}
								}
							}
						}
						default -> { // Add normal characters to current phrase
							stringBuilder.append(nextCharacter);
						}
					}
				}
				
				// Put key in dictionary with our phrase options
				dictionary.put(key, phraseOptions);
			}
		}
		reader.close();
	}
	
	/**
	 * Prints a random sentence based on the grammar.
	 *
	 * @param outputBuilder - string to add to
	 */
	public void printRandomPhrase(StringBuilder outputBuilder) {
		// Start with only <start> in the line
		outputStack.clear();		
		outputStack.add(new PhraseSection("<start>", false));
		
		// Continue through until entire string assembled
		while(outputStack.size() > 0) {
			final PhraseSection section = outputStack.pop();
			if (section.isTerminal()) { // Section is terminal add it directly to output
				outputBuilder.append(section.getPhrase());
			} else { // Section is not terminal so select random option and add it back into stack
				final ArrayList<ArrayList<PhraseSection>> options = dictionary.get(section.getPhrase());
				final ArrayList<PhraseSection> sections = options.get(random.nextInt(options.size()));
				for(int i = sections.size() - 1; i >= 0; i--) {
					outputStack.push(sections.get(i));
				}
			}
		}
		
		// End line
		outputBuilder.append('\n');
	}
	
}
