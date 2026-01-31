import java.net.*;
import java.io.*;
class ChotaClient
{
public static void main(String args[])
{
try
{
String serverIP="127.0.0.1";
// or you can also write localhost in place
// of 127.0.0.1
String requestData=args[0]+"#";
Socket socket=new Socket(serverIP,5050);
OutputStream os=socket.getOutputStream(); OutputStreamWriter osw=new OutputStreamWriter(os);
osw.write(requestData);
osw.flush();
InputStream is=socket.getInputStream();
InputStreamReader isr=new InputStreamReader(is);
StringBuffer sb=new StringBuffer();
int i;
while(true)
{
i=isr.read();
if(i==-1) break; // this not required in our case
if(i=='#') break;
sb.append((char)i);
}
String responseData=sb.toString();
System.out.println(responseData);
is.close();
os.close();
socket.close();
// local
}catch(Exception e)
{
System.out.println(e);
}
}
}	