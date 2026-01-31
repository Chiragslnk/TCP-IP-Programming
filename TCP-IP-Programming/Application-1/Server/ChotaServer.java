import java.io.*;
import java.net.*;
class ChotaServer
{
    private ServerSocket serverSocket;
    private int port;
    ChotaServer()
    {
        try
        {
            this.port=port;
            this.serverSocket=new ServerSocket(port);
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
        int i;
        System.out.println("Server ready to accept connection on port:" +this.port);
        while(true)
        {
            try
            {
                socket=this.serverSocket.accept();

                InputStream inputStream = socket.getInputStream();
                InputStreamReader inputStreamBuffer =new InputStreamReader(inputStream);
                StringBuffer stringBuffer=new StringBuffer();
            
                while(true)
                {
                    i=inputStreamBuffer.read();
                    if(1==-1) break;
                    if(i=='#') break;
                    stringBuffer.append((char)i);
                }
                String requestData;
                requestData=stringBuffer.toString();
                System.out.println(requestData);

                String responseData;
                responseData="Thank You#";

                OutputStream outputStream = socket.getOutputStream();
                OutputStreamWriter outputStreamWritter = new OutputStreamWriter(outputStream);
                outputStreamWritter.write(responseData);
                outputStreamWritter.flush();
                outputStream.close();
                inputStream.close();
                socket.close();
            }
            catch(Exception eee)
            {
                tryCount++;
                System.out.println(eee);
                if(tryCount==100) System.exit(0);
            }
        }
    }
}