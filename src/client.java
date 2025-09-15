import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.Scanner;

public class client {
    public static void main(String[] args) throws IOException{
        //Flag to keep connection open
        boolean t = true;

        //Scanner to read input from client
        Scanner scanner = new Scanner(System.in);

        //Client socket connects to server welcome socket
        Socket s = null;

        //Allows for messages to come from server
        BufferedReader inFromServer = null;

        //Allows for messages to go out to server
        BufferedWriter outToServer = null;

        //Allows for receiving file data from server
        DataInputStream fileInFromServer = null;

        try
        {
            //Initialize client socket and buffers
            s = new Socket("localhost", Integer.parseInt(args[1]));
            inFromServer = new BufferedReader(new InputStreamReader(s.getInputStream()));
            outToServer = new BufferedWriter(new OutputStreamWriter(s.getOutputStream()));
            fileInFromServer = new DataInputStream(s.getInputStream());

            //Print out initial server contact message
            System.out.println(inFromServer.readLine());

            //Keeps client on, allows for sending multiple request
            while (t)
            {
                System.out.print("Client: ");
                //Gets command from user and sends it to server
                String userInput = scanner.nextLine();
                outToServer.write(userInput);
                /*New line ('\n') and flush are used in order to get the buffers to
                  print out the messages without having to fill up
                */
                outToServer.newLine();
                outToServer.flush();

                //Termination case
                if (userInput.equalsIgnoreCase("bye"))
                {
                    System.out.println(inFromServer.readLine());
                    System.out.println("Client: exit");
                    break;
                }
                //Jokes case
                else if (userInput.equalsIgnoreCase("Joke 1") || userInput.equalsIgnoreCase("Joke 2") || userInput.equalsIgnoreCase("Joke 3"))
                {
                    //Reads and saves first thing sent back from the server which is
                    //the file name byte length
                    int lengthName = fileInFromServer.readInt();
                    //Checks to see if the length was received
                    if (lengthName > 0)
                    {
                        //Initializes byte array with size lengthName and then reads the second thing
                        //sent from the server which is the name bytes themselves
                        byte[] fileNameBytes = new byte[lengthName];
                        fileInFromServer.readFully(fileNameBytes, 0, lengthName);
                        //Converts the bytes into the name of the file
                        String name = new String(fileNameBytes);

                        //Reads and saves third thing sent back from server which is
                        //the file data byte length
                        int lengthData = fileInFromServer.readInt();
                        //Checks to see if the length was received
                        if (lengthData > 0)
                        {
                            //Initializes byte array with size lengthName and then reads the fourth thing
                            //sent from the server which is the data bytes themselves
                            byte[] fileDataBytes = new byte[lengthData];
                            fileInFromServer.readFully(fileDataBytes, 0, lengthData);
                            //Converts the bytes into the text in the file
                            String jokeText = new String(fileDataBytes);
                            //Writes data to root directory
                            FileWriter fw = new FileWriter(name);
                            fw.write(jokeText);
                            fw.close();
                            //Prints out if everything went smoothly
                            System.out.println("Client: " + name + " received successfully!");
                        }
                    }
                }
                //Error case
                else
                {
                    System.out.println(inFromServer.readLine());
                }
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
        finally
        {
            //Takes care of all runaway processes
            if (s != null)
                s.close();
            if (inFromServer != null)
                inFromServer.close();
            if (outToServer != null)
                outToServer.close();
            if (fileInFromServer != null)
                fileInFromServer.close();
        }

    }
}
