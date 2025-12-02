package ua.edu.ucu.apps.atm;

public class ATM {
    private DenominationHandler chain;

    public ATM(int[] denominations) {
        DenominationHandler first = null;
        DenominationHandler prev = null;
        
        for (int i = 0; i < denominations.length; i++) {
            DenominationHandler handler = new DenominationHandler(denominations[i]);
            if (first == null) {
                first = handler;
            }
            if (prev != null) {
                prev.setNext(handler);
            }
            prev = handler;
        }
        this.chain = first;
    }

    public String withdraw(int amount) {
        if (amount <= 0) {
            return "Invalid amount";
        }
        
        WithdrawalRequest request = new WithdrawalRequest(amount);
        
        if (chain != null) {
            chain.handle(request);
        }
        
        if (request.getRemainingAmount() > 0) {
            return "Cannot dispense exact  amount. Remaining: " + request.getRemainingAmount();
        }
        
        return request.getResult();
    }
}
