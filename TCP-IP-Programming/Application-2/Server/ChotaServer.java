import java.io.*;
import java.net.*;
class RequestProcessor extends Thread
{
private Socket socket;
RequestProcessor(Socket socket)
{
this.socket=socket;
start();
}
public void run()
{
try
{
int i;
//code to get request data
// our application protocol is that the request data ends with #(our rule)
InputStream inputStream = socket.getInputStream();
InputStreamReader inputStreamReader =new InputStreamReader(inputStream);
StringBuffer stringBuffer=new StringBuffer();  

while(true)
{
i=inputStreamReader.read(); //reads an int from input stream and return it
if(1==-1) break;// won't happen!!!!
if(i=='#') break;
stringBuffer.append((char)i);
}// inner(reader) infinite loop ends

String requestData;
requestData=stringBuffer.toString(); //code to process request data
System.out.println(requestData);
String responseData;
responseData="Thank You#"; //code to process response data

OutputStream outputStream = socket.getOutputStream(); //code to send back response data.
OutputStreamWriter outputStreamWritter = new OutputStreamWriter(outputStream);
outputStreamWritter.write(responseData); //send the response
outputStreamWritter.flush(); //force the data to send immediately
outputStream.close();
inputStream.close();
socket.close();
}catch(Exception e)
{
System.out.println(e);
}
}
}
class ChotaServer
{
private ServerSocket serverSocket;
private int port;
ChotaServer(int port)
{
try
{
this.port=port;
this.serverSocket=new ServerSocket(port);
//we have binded the server socket with a specific port
//it is not ready to accept client connections
}catch(Exception e)
{
System.out.println(e);
System.exit(0);
}
}
public void startServer()
{
int tryCount=0;
Socket socket;
System.out.println("Server ready to accept connection on port:" +this.port);
while(true)
{
try
{
socket=this.serverSocket.accept();
RequestProcessor requestProcessor;
requestProcessor=new RequestProcessor(socket);
}
catch(Exception eee)
{
tryCount++;
System.out.println(eee);
if(tryCount==100) System.exit(0);
}
}
}
public static void main(String gg[])
{
ChotaServer cs=new ChotaServer(5050); //Server socket binding done
cs.startServer();
}
}