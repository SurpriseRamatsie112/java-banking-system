package za.co.wethimkcode.io;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FakeIo implements Io {

    private final Queue<String> inputs = new LinkedList<>();
    private final List<String> outputs = new LinkedList<>();

    public void addInput(String input) {
        inputs.add(input);
    }

    public List<String> getOutputs() {
        return outputs;
    }

    @Override
    public void print(String message) {
        outputs.add(message);
    }

    @Override
    public void println(String message) {
        outputs.add(message + "\n");
    }

    @Override
    public String anyString(String prompt) {
        print(prompt);
        return inputs.poll();
    }

    @Override
    public int anyInteger(String prompt) {
        print(prompt);
        return Integer.parseInt(inputs.poll());
    }

    @Override
    public float anyFloat(String prompt) {
        print(prompt);
        return Float.parseFloat(inputs.poll());
    }
}
