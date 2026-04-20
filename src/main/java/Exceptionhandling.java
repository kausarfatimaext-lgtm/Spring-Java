import java.io.*;

static class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}
static void processFile(String path) throws MyException {
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
        String line = br.readLine();
        if (line == null) {
            throw new MyException("File is empty");
        }
        System.out.println(line);
    } catch (IOException e) {
        throw new MyException("File error: " + e.getMessage());
    }
}
class MyResource implements AutoCloseable {
    public void close() {
        throw new RuntimeException("Close failed");
    }
}

void main() {
    try {
        processFile("test.txt");
    } catch (MyException e) {
        System.out.println(e.getMessage());
    }

    try (MyResource r = new MyResource()) {
        throw new RuntimeException("Main exception");
    } catch (Exception e) {
        System.out.println(e.getMessage());

        for (Throwable t : e.getSuppressed()) {
            System.out.println("Suppressed: " + t.getMessage());
        }
    }
}