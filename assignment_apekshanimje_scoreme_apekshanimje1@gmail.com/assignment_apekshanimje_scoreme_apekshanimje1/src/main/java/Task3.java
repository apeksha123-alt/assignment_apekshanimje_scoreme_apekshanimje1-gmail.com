import java.util.List;                          // FIX: Required for List
import java.util.concurrent.ExecutorService;    // FIX: Required for thread pool
import java.util.concurrent.Executors;          // FIX: For creating fixed thread pool
import java.util.concurrent.TimeUnit;           // FIX: For awaitTermination
import java.util.concurrent.atomic.AtomicInteger; // FIX: Thread-safe counter

class BankStatementBatchProcessor {

    // FIX: Replaced int with AtomicInteger to make counter thread-safe
    // Reason: processedCount++ is not atomic and causes race conditions in multi-threading
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) {

        // FIX: No change (as per constraint) – thread pool remains same
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);

                // FIX: Replaced processedCount++ with atomic operation
                // Reason: incrementAndGet() ensures thread-safe increment
                processedCount.incrementAndGet();
            });
        }

        executor.shutdown();

        try {
            // FIX: Properly wait for all threads to complete
            executor.awaitTermination(5, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            // FIX: Restore interrupt status (best practice)
            Thread.currentThread().interrupt();
        }
    }

    public int getProcessedCount() {
        // FIX: Use get() to retrieve value from AtomicInteger
        return processedCount.get();
    }

    // Dummy method placeholder (already exists in your codebase)
    private void processRecord(StatementRecord record) {
        // business logic
    }
}