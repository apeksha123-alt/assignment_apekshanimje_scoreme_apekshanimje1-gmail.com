import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class Task3Test {

    @Test
    void shouldCountAllProcessedRecords() {
        BankStatementBatchProcessor processor = new BankStatementBatchProcessor();

        List<StatementRecord> records = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            records.add(new StatementRecord());
        }

        processor.process(records);

        // Old code: inconsistent (less than 1000)
        // Fixed code: always exact
        assertEquals(1000, processor.getProcessedCount());
    }
}