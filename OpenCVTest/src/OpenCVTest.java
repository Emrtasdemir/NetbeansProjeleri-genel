
import org.opencv.core.Core;


public class OpenCVTest {
    static {
        System.load("C:\\opencv\\build\\x64\\vc16\\bin\\opencv_java4110.dll"); // DLL dosyanın tam yolu
    }

    public static void main(String[] args) {
        System.out.println("OpenCV version: " + Core.VERSION);
    }
}

