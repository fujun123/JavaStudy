package org.example;

import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/**
 * @author jun.fu
 * @create ${YEAR}-${MONTH}-${DAY} ${TIME}
 */

public class Main {
    public static void main(String[] args) {

        // 1.输入输出六
        try (FileChannel channel = new FileInputStream("D:\\WorkPlace\\JavaWorkPlace\\JavaStudy\\JavaStudy\\NettyStudy\\src\\main\\resources\\aaa.txt").getChannel()){

            // 2.准备缓冲区
            ByteBuffer buffer = ByteBuffer.allocate(10);
            while (true){
                // 从channel读取数据，向buffer写入
                int len = channel.read(buffer);

                if (len == -1){
                    break;
                }

                // 打印buffer内容
                buffer.flip();
                while (buffer.hasRemaining()){
                    byte b = buffer.get();
                    System.out.println((char)b);
                }
                buffer.clear();
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}