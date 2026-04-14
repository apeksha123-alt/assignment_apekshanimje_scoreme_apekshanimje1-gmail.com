import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class Task1Test {

    @Test
    void shouldReturnOnlyOverdueLoans() {
        Task1 service = new Task1();

        LoanAccount pastDue = new LoanAccount(new Date(System.currentTimeMillis() - 100000), 1000);
        LoanAccount futureDue = new LoanAccount(new Date(System.currentTimeMillis() + 100000), 1000);
        LoanAccount noDueDate = new LoanAccount(null, 1000);
        LoanAccount zeroBalance = new LoanAccount(new Date(System.currentTimeMillis() - 100000), 0);

        List<LoanAccount> accounts = Arrays.asList(pastDue, futureDue, noDueDate, zeroBalance);

        List<LoanAccount> result = service.getOverdueLoans(accounts);

        // ✅ Only pastDue should be included
        assertEquals(1, result.size());
        assertTrue(result.contains(pastDue));
    }
}