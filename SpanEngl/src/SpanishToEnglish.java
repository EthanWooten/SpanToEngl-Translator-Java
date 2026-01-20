/**
 * public class SpanToEnglish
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

import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanishToEnglish
{
	private Map<String,String> pairs;

	public SpanishToEnglish()
	{
		pairs = new TreeMap<String, String>();


	}

	public void putEntry(String entry)
	{
		String[] list = entry.split(" ");
		if (list.length == 2)
		{
			String spanish = list[0];
			String english = list[1];
			pairs.put(spanish, english);
		}

	}

	public String translate(String sent)
	{
		Scanner chop = new Scanner(sent);
		String output ="";

		while (chop.hasNext())
		{
			String word = chop.next();
			if (pairs.containsKey(word))
			{
				output += pairs.get(word) + " ";
			}
			else{
				output += word + " ";
			}
		}

		return output.trim();

	}

	public String toString()
	{
		String output = "{";
		boolean first = true;

		for( String key : pairs.keySet() ){
			if (!first){
				output += "\n";
			}
			output += key + "=" + pairs.get(key);
			first = false;
		}
		output += "}";
		return output;
	}
}