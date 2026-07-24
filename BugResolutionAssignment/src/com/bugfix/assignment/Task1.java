public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Initialize result list to avoid NullPointerException.
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Handle null input list safely.
        if (accounts == null) {
            return result;
        }

        Date today = new Date();

        for (LoanAccount account : accounts) {

            // FIX: Skip null accounts and null due dates to avoid NullPointerException.
            if (account != null
                    && account.getDueDate() != null
                    && account.getDueDate().before(today)) {

                // FIX: Only accounts with outstanding balance greater than zero are overdue.
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }
}