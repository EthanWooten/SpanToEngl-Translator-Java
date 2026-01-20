/**
 * public class SpanRunner
 *
 * Author:  Ethan Wooten
 * Date:    01/19/2026
 * Course:  CS III
 * Period:  4th
 *
 * Summary of file:
 *   - This program uses maps to translate english to spanish
 *   - Input a data file of spanish words and their english translations, Output a translated sentence
 *
 */

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanRunner
{
	public static void main( String args[] ) throws IOException
	{
      Scanner test = new Scanner( new File("spantoeng.dat"));
	  int size = test.nextInt();
	  test.nextLine();
      // Section header for MAP CONTENTS
		SpanishToEnglish testing = new SpanishToEnglish();
		for( int i = 0; i < size; i++){
			testing.putEntry( test.nextLine());
		}
      out.println("\n====\tMAP CONTENTS\t====\n\n");
      System.out.println( testing );
      // Section header for READ LINES
      out.println("\n====\tREAD LINES\t====\n\n");

	  while ( test.hasNextLine()){
		  String line = test.nextLine().trim();
		  if (!line.isEmpty()){
			  System.out.println( testing.translate(line));
		  }
	  }
      
      
	}
}