public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

    // FIX: Initialize list to avoid NullPointerException
    List<LoanAccount> result = new ArrayList<>();

    // FIX: Handle null input list
    if (accounts == null) {
        return result;
    }

    for (LoanAccount account : accounts) {

        // FIX: dueDate can be null ; avoid NullPointerException
        if (account.getDueDate() != null &&
            account.getDueDate().before(new Date())) {

            // FIX: Only include accounts with positive outstanding balance
            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }
    }

    return result;
}