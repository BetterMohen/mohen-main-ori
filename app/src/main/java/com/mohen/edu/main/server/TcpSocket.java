package com.mohen.edu.main.server;

import android.os.StrictMode;
import com.mohen.edu.main.util.TcpUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class TcpSocket {
    private static List<TcpSocket> instanceList = new ArrayList();
    private Socket clientSocket;
    private String ip;
    private int port;
    private byte[] dataCache = null;
    private List<byte[]> buffList = new ArrayList();

    public TcpSocket(String str, int i) throws IOException {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectDiskReads().detectDiskWrites().detectNetwork().build());
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectLeakedSqlLiteObjects().penaltyDeath().build());
        if (this.clientSocket == null) {
            this.clientSocket = new Socket();
            this.clientSocket.connect(new InetSocketAddress(str, i), 5000);
            this.clientSocket.setTcpNoDelay(true);
            this.ip = str;
            this.port = i;
            this.clientSocket.setKeepAlive(true);
        }
    }

    public void addDataToTCPSendDataQueue(byte[] bArr) throws SocketException, IOException {
        sendData(bArr);
    }

    public void sendData(byte[] bArr) throws SocketException, IOException {
        Socket socket = this.clientSocket;
        if (socket != null) {
            OutputStream outputStream = socket.getOutputStream();
            if (bArr == null) {
                return;
            }
            outputStream.write(TcpUtil.encode(bArr));
            outputStream.flush();
        }
    }

    public List<byte[]> decodeData() throws SocketException, IOException {
        int iIntValue;
        byte[] data = readData();
        this.buffList.clear();
        int i = 0;
        while (data != null && i < data.length) {
            Vector<Object> vectorDecode = TcpUtil.decode(data, i);
            if (vectorDecode == null || vectorDecode.size() <= 2 || (iIntValue = ((Integer) vectorDecode.get(2)).intValue()) == 0) {
                return null;
            }
            i += iIntValue;
            if (i > data.length) {
                int length = data.length;
            } else {
                this.buffList.add((byte[]) vectorDecode.get(1));
            }
        }
        return this.buffList;
    }

    private byte[] readData() throws SocketException, IOException {
        byte[] bArr = new byte[2048];
        Socket socket = this.clientSocket;
        if (socket == null) {
            throw new SocketException("");
        }
        socket.setSoTimeout(30000);
        InputStream inputStream = this.clientSocket.getInputStream();
        if (inputStream == null) {
            throw new SocketException("socket inputstream is null");
        }
        int i = inputStream.read(bArr, 0, 2048);
        if (i <= 0) {
            throw new SocketException("读取字节");
        }
        return Arrays.copyOfRange(bArr, 0, i);
    }

    public void onDestory() {
        Socket socket = this.clientSocket;
        if (socket != null) {
            try {
                socket.shutdownInput();
                this.clientSocket.shutdownOutput();
                this.clientSocket.close();
                this.clientSocket = null;
            } catch (IOException unused) {
            } finally {
                instanceList.remove(this);
            }
        }
    }

    public void sendDataJson(String str) {
        try {
            new PrintWriter(this.clientSocket.getOutputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
