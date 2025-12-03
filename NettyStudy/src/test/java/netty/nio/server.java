package netty.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.List;

/**
 * @author jun.fu
 * @create 2025-12-03 21:08
 */

public class server {
    public static void main(String[] args) throws IOException {
        // 使用nio来理解阻塞模式，单线程
        // 0.ByteBuffer
        ByteBuffer buffer = ByteBuffer.allocate(16);

        // 1.创建了服务器
        ServerSocketChannel ssc = ServerSocketChannel.open();

        // 2.绑定监听窗口
        ssc.bind(new InetSocketAddress(8080));

        // 3.连接集合
        List<SocketChannel> channels = new ArrayList<>();
        while (true) {
            // 4.accept 建立与客户端连接
            System.out.println("connecting...");
            SocketChannel sc = ssc.accept(); // 阻塞方法，线程停止运行
            System.out.println("connected...");
            channels.add(sc);

            for (SocketChannel channel : channels) {
                // 5.接收客户端的数据
                System.out.println("before read...." + channel);
                channel.read(buffer); // 阻塞方法，线程停止运行
                buffer.flip();
                buffer.clear();
                System.out.println("after read...." + channel);
            }
        }
    }
}
