import java.io.*;
import java.util.Arrays;
import java.util.Scanner;
/**
 * This class stores the input file name and output file name for the Looney Tunes vehicle registration system.
 *
 * @author Cole brinkley
 * @version v1.0
 * @since 05-24-2026
 */
public class RegistrationMethods
{
   //Constants
   public static final int REG_MONTH = 4;
   public static final int REG_YEAR = 2025;
   
   //Instance Variables
   private String inputFileName;
   private String outputFileName;
   
   /**
    * Prompts the user for the input csv file path and output file path. The input file path is checked until a valid file is entered
    * 
    * @throws IOExeption When the output file cannot be created
    */
   public void setFileNames() throws IOException
   {
       // Variables
       File inputFile;
       PrintWriter outputFile;
       
       //Objects
       Scanner keyboard = new Scanner(System.in);
       
       //Input
       System.out.print("Enter input file path: ");
       inputFileName = keyboard.nextLine();
       inputFile = new File(inputFileName);
       
       while(!inputFile.exists())
       {
        System.out.println("Enter input file path: ");
        System.out.print("Enter input file path: ");
        inputFileName = keyboard.nextLine();
        
        inputFile = new File(inputFileName);
       }
       
       System.out.print("Enter output file path: ");
       outputFileName = keyboard.nextLine();
       
       // Clears the output file before appending sections later
       outputFile = new PrintWriter(outputFileName);
       outputFile.close();
   }
   
   /**
    * Counts the number of data lines in the input file, ignoring the header line.
    * 
    * @return The number of data lines in the input file
    * @throws IOExeption When the input file cannot be opened
    */
   public int getArraySize() throws IOException
   {
       //Variables
       int count = 0;
       String line;
       
       // Objects
       File inputFile = new File(inputFileName);
       Scanner inputStream = new Scanner(inputFile);
       
       //Operations
       if (inputStream.hasNextLine())
       {
           inputStream.nextLine();
       }
       
       while (inputStream.hasNextLine())
       {
           line = inputStream.nextLine();
           
           if (line.trim().length() > 0)
           {
               count++;
           }
       }
       
       inputStream.close();
       
       return count;
   }
   
   /**
    * Reads the input csv file and places each registration record into the CarOwner array. The csv file lists the name in reverse order, so last name is read before first name.
    * 
    * @param inArray The CarOwner array to fill
    * @throws IOExeption When the input file cannot be opened
    */
   public void processTextToArray(CarOwner[] inArray) throws IOException
   {
       // Variables
       int element = 0;
       int month, year;
       String line;
       String firstName, lastName;
       String license;
       String[] parts;
       
       //Objects
       File inputFile = new File(inputFileName);
       Scanner inputStream = new Scanner(inputFile);
       
       //Operations
       if(inputStream.hasNextLine())
       {
           inputStream.nextLine();
       }
       
       while (inputStream.hasNextLine() && element < inArray.length)
       {
           line = inputStream.nextLine();
           
           if (line.trim().length() > 0)
           {
               parts = line.split(",");
               
               lastName = parts[0].trim();
               firstName = parts[1].trim();
               license = parts[2].trim();
               month = Integer.parseInt(parts[3].trim());
               year = Integer.parseInt(parts[4].trim());
               
               inArray[element] = new CarOwner(firstName, lastName, license, month, year);
               
               element++;
           }
       }
       
       inputStream.close();
   }
   
   /**
    * Prints a message header and a CarOwner array to the output file. The FileWriter is set to append so multiple lists can be written to the same output file.
    * 
    * @param inMsg the message header to print
    * @param inArray The CarOwner array to print
    * @throws IOException when the output file cannot be written
    */
   
   public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
   {
       //Objects
       FileWriter fileWriter = new FileWriter(outputFileName, true);
       PrintWriter outputFile = new PrintWriter(fileWriter);
       
       // Output
       outputFile.println(inMsg);
       outputFile.println("------------------------------------------------------------");
       outputFile.println("Name                  \tLicense     \tRegistration");
       outputFile.println("------------------------------------------------------------");
       
       for (int index = 0; index < inArray.length; index++)
   {
       outputFile.println(inArray[index]);
   }
   
   outputFile.println();
   outputFile.close();
   }
   
    /**
    * Calculates how many months old a registration is based on the current registration month and year.
    *
    * @param owner The CarOwner object to check
    * @return Tpublic CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)he age of the registration in months
    */

   private int getMonthsOld(CarOwner owner)
   {
      // Variables
      int monthsOld;

      // Operations
      monthsOld = (REG_YEAR - owner.getYear()) * 12;
      monthsOld = monthsOld + (REG_MONTH - owner.getMonth());

      return monthsOld;
   }
   
   /**
    * Crates and returns an array of car owners whose registrations are more than twelve months old.
    * 
    * @param inArray The CarOwner array to search
    * @return An array of owners with expired registration
    */
   
   public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
   {
       // Variables
       int count = 0;
       int element = 0;
       int monthsOld;
       CarOwner[] overdue;
       
       // First Pass
       for (int index = 0; index < inArray.length; index++)
       {
           monthsOld = getMonthsOld(inArray[index]);
           
           if (monthsOld > 12)
           {
               count++;
           }
       }
       
       //Create Array
       overdue = new CarOwner[count];
       
       //Second Pass
       for (int index = 0; index < inArray.length; index++)
       {
           monthsOld = getMonthsOld(inArray[index]);
           
           if (monthsOld > 12)
           {
               overdue[element] = inArray[index];
               element++;
           }
       }
       return overdue;
   }
   
   /**
    * Returns the output file name.
    * 
    * @return The output file path
    */
   public String getOutputFileName()
   {
       return outputFileName;
   }
   
   /**
    * Calculates how many months old a registration is based on the current registration month and year.
    * 
    * @param owner The CarOwner object to check
    * @return The age of the registration in months
    */
   private int getMonthsold(CarOwner owner)
   {
       //Variables
       int monthsOld;
       
       //Operations
       monthsOld = (REG_YEAR - owner.getYear()) * 12;
       monthsOld = monthsOld + (REG_MONTH - owner.getMonth());
       
       return monthsOld;
   }
   
   /**
    * Creates and returns an array of car owners whose registrations are ten to twelve months old. These owners are almost due but not yet over one year old.
    *
    * @param inArray The CarOwner array to search
    * @return An array of owners whose registration is almost due
    */

   public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
   {
      // Variables
      int count = 0;
      int element = 0;
      int monthsOld;
      CarOwner[] almostDue;

      // First Pass
      for (int index = 0; index < inArray.length; index++)
      {
         monthsOld = getMonthsOld(inArray[index]);

         if (monthsOld >= 10 && monthsOld <= 12)
         {
            count++;
         }
      }

      // Create Array
      almostDue = new CarOwner[count];

      // Second Pass
      for (int index = 0; index < inArray.length; index++)
      {
         monthsOld = getMonthsOld(inArray[index]);

         if (monthsOld >= 10 && monthsOld <= 12)
         {
            almostDue[element] = inArray[index];
            element++;
         }
      }

      return almostDue;
   }
}