import java.util.ArrayList;

public class LettersColors
{
   public static void main(String[] arg)
   {
      ArrayList<String> colors = new ArrayList<String>();
      String[] data = {"Blue", "Red", "Green", "Black", "White", "Cyan", "Magenta", "Yellow"};
      for(String color : data)
         colors.add(color);
      System.out.println(colors);
      
      //Write the code below that would create a new 
      //ArrayList called colorLengths5 that would add any  
      //color of length 5 from colors

	  ArrayList<String> colorLength5 = new ArrayList<String>();

	  for (int i = 0; i < colors.size(); i++)
	  {
		if ((colors.get(i)).length() == 5)
		{
			String removeElement = colors.remove(i);
			colorLength5.add(removeElement);
            i = i-1;
		}
	  }
	  System.out.println(colors);
	  System.out.println(colorLength5);
   }
}