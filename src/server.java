import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) throws IOException{
        //Flag to keep connection open
        boolean t = true;
        //Socket that receives the initial request from the client
        ServerSocket sWelcome = new ServerSocket(Integer.parseInt(args[0]));

        //Allows for messages to come from client
        BufferedReader inFromClient;

        //Allows for messages to go out to client
        BufferedWriter outToClient;

        //Allows for sending file data out to client
        DataOutputStream fileOutToClient;

        //Initialize all joke files
        File file1 = new File("./Joke1.txt");
        File file2 = new File("./Joke2.txt");
        File file3 = new File("./Joke3.txt");

        //Initialize file input stream to read file contents
        FileInputStream f;

        //Keeps server on, allows for multiple request from the client
        while (t)
        {
            try {
                //Initialize client socket and buffers
                /*This is the connection socket responsible
                  for the data transmission between the client and the server
                */
                Socket sConnect = sWelcome.accept();
                inFromClient = new BufferedReader(new InputStreamReader(sConnect.getInputStream()));
                outToClient = new BufferedWriter(new OutputStreamWriter(sConnect.getOutputStream()));
                fileOutToClient = new DataOutputStream(sConnect.getOutputStream());

                //Initial message
                outToClient.write("Server: Hello!");
                /*New line ('\n') and flush are used in order to get the buffers to
                  print out the messages without having to fill up
                 */
                outToClient.newLine();
                outToClient.flush();

                //This is responsible for processing client messages until client send "bye" message
                while (t)
                {
                    String clientMSG = inFromClient.readLine();
                    System.out.println("Client: " + clientMSG);

                    //Joke 1
                    if (clientMSG.equalsIgnoreCase("Joke 1"))
                    {
                        //Set up file 1 reading
                        f = new FileInputStream(file1.getAbsolutePath());

                        //Get file name bytes
                        byte[] fileNameBytes = file1.getName().getBytes();

                        //Get file data bytes initialize with length of file
                        byte[] fileDataBytes = new byte[(int) file1.length()];

                        //Populate byte array
                        f.read(fileDataBytes);

                        //Send over to client
                        fileOutToClient.writeInt(fileNameBytes.length);
                        fileOutToClient.write(fileNameBytes);
                        fileOutToClient.writeInt(fileDataBytes.length);
                        fileOutToClient.write(fileDataBytes);
                    }
                    //Joke 2
                    else if (clientMSG.equalsIgnoreCase("Joke 2"))
                    {
                        //Set up file 1 reading
                        f = new FileInputStream(file2.getAbsolutePath());

                        //Get file name bytes
                        byte[] fileNameBytes = file2.getName().getBytes();

                        //Get file data bytes initialize with length of file
                        byte[] fileDataBytes = new byte[(int) file2.length()];

                        //Populate byte array
                        f.read(fileDataBytes);

                        //Send over to client
                        fileOutToClient.writeInt(fileNameBytes.length);
                        fileOutToClient.write(fileNameBytes);
                        fileOutToClient.writeInt(fileDataBytes.length);
                        fileOutToClient.write(fileDataBytes);
                    }
                    //Joke 3
                    else if (clientMSG.equalsIgnoreCase("Joke 3"))
                    {
                        //Set up file 1 reading
                        f = new FileInputStream(file3.getAbsolutePath());

                        //Get file name bytes
                        byte[] fileNameBytes = file3.getName().getBytes();

                        //Get file data bytes initialize with length of file
                        byte[] fileDataBytes = new byte[(int) file3.length()];

                        //Populate byte array
                        f.read(fileDataBytes);

                        //Send over to client
                        fileOutToClient.writeInt(fileNameBytes.length);
                        fileOutToClient.write(fileNameBytes);
                        fileOutToClient.writeInt(fileDataBytes.length);
                        fileOutToClient.write(fileDataBytes);
                    }
                    //Termination case
                    else if (clientMSG.equalsIgnoreCase("bye"))
                    {
                        outToClient.write("Server: disconnected");
                        outToClient.newLine();
                        outToClient.flush();
                        break;
                    }
                    //Error case
                    else
                    {
                        outToClient.write("Server: INVALID INPUT, PLEASE TRY AGAIN!");
                        outToClient.newLine();
                        outToClient.flush();
                    }
                }

                //Takes care of all runaway processes
                sConnect.close();
                inFromClient.close();
                outToClient.close();
                fileOutToClient.close();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
