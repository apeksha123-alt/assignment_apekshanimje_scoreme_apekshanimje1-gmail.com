import java.util.List;        // FIX: Required for List interface
import java.util.ArrayList;   // FIX: Required for ArrayList implementation
import java.util.Date;        // FIX: Required for Date comparison

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Added result list initialization (was missing earlier)
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Store current date once to avoid multiple object creation
        Date today = new Date();

        for (LoanAccount account : accounts) {

            // FIX 1: Added null check for dueDate to avoid NullPointerException
            // FIX 2: Changed logic to use .before() (overdue = past date)
            // FIX 3: Added outstandingBalance > 0 condition (only unpaid loans)
            if (account.getDueDate() != null &&
                    account.getDueDate().before(today) &&
                    account.getOutstandingBalance() > 0) {

                result.add(account);
            }
        }

        // FIX: Return filtered overdue loan accounts
        return result;
    }

    // LoanAccount fields:
    // Date dueDate — may be null for restructured accounts
    // double outstandingBalance
    // String accountId — always non-null
}