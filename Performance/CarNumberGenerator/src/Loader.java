import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Loader {

    private static final char[] LETTERS = {'У', 'К', 'Е', 'Н', 'Х', 'В', 'А', 'Р', 'О', 'С', 'М', 'Т'};
    private static final int REGION_CODE = 199;
    private static final int NUM_THREADS = 2;
    private static final int NUM_FILES = 2;

    public static void main(String[] args) throws Exception {
        long start = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        List<Future<?>> futures = new ArrayList<>();

        for (int fileIndex = 0; fileIndex < NUM_FILES; fileIndex++) {
            final int threadFileIndex = fileIndex;
            Callable<Void> task = () -> {
                try {
                    generateNumbersForFile(threadFileIndex);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return null;
            };
            futures.add(executor.submit(task));
        }

        for (Future<?> future : futures) {
            future.get();
        }

        executor.shutdown();

        System.out.println("Total time: " + (System.currentTimeMillis() - start) + " ms");
    }

    private static void generateNumbersForFile(int fileIndex) throws IOException {
        String filename = "res/numbers_" + fileIndex + ".txt";
        try (FileOutputStream writer = new FileOutputStream(filename)) {


            int numbersPerFile = 999 / NUM_FILES;
            int startNumber = fileIndex * numbersPerFile + 1;
            int endNumber = (fileIndex == NUM_FILES - 1) ? 999 : (fileIndex + 1) * numbersPerFile;

            for (int number = startNumber; number <= endNumber; number++) {
                String paddedNumber = padNumberOptimized(number, 3);
                String paddedRegion = padNumberOptimized(REGION_CODE, 2);

                for (char firstLetter : LETTERS) {
                    for (char secondLetter : LETTERS) {
                        for (char thirdLetter : LETTERS) {
                            String carNumber = firstLetter + paddedNumber +
                                    secondLetter + thirdLetter + paddedRegion + "\n";
                            writer.write(carNumber.getBytes());
                        }
                    }
                }
            }
        }
    }

    private static String padNumberOptimized(int number, int numberLength) {
        String numberStr = Integer.toString(number);
        int padSize = numberLength - numberStr.length();

        if (padSize <= 0) {
            return numberStr;
        }

        StringBuilder sb = new StringBuilder(numberLength);
        for (int i = 0; i < padSize; i++) {
            sb.append('0');
        }
        sb.append(numberStr);

        return sb.toString();
    }

    private static String padNumber(int number, int numberLength) {
        String numberStr = Integer.toString(number);
        int padSize = numberLength - numberStr.length();

        for (int i = 0; i < padSize; i++) {
            numberStr = '0' + numberStr;
        }

        return numberStr;
    }
}