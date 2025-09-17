package za.co.wethimkcode.io;

public interface Io {
    void print(String message);
    void println(String message);

    String anyString(String prompt);
    int anyInteger(String prompt);
    float anyFloat(String prompt);
}
