package gate;

import java.io.IOException;
import java.util.List;

// Provided by the agent. Do not edit.
// Simulates a file: returns lines, or fails with IOException. Remembers if it was closed.
public class FakeFileReader implements AutoCloseable {
    private final List<String> lines;
    private final boolean fail;
    private boolean closed = false;

    public FakeFileReader(List<String> lines, boolean fail) {
        this.lines = lines;
        this.fail = fail;
    }

    public List<String> readLines() throws IOException {
        if (fail) {
            throw new IOException("disk error");
        }
        return lines;
    }

    @Override
    public void close() {
        closed = true;
    }

    public boolean isClosed() {
        return closed;
    }
}
