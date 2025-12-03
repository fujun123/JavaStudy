package netty;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/**
 * @author jun.fu
 * @create 2025-12-01 18:51
 */

public class TestFileChannnelTransferTo {

    public static void main(String[] args) {

        try (FileChannel form = new FileInputStream("D:\\WorkPlace\\JavaWorkPlace\\JavaStudy\\JavaStudy\\NettyStudy\\src\\test.txt").getChannel();
             FileChannel to = new FileOutputStream("D:\\WorkPlace\\JavaWorkPlace\\JavaStudy\\JavaStudy\\NettyStudy\\src\\out.txt").getChannel();
        ) {
            long size = form.size();
            for(long left = size; left >0; ){
                left -= form.transferTo((size - left), left, to);
            }

        } catch (IOException e) {
        }
    }
}
