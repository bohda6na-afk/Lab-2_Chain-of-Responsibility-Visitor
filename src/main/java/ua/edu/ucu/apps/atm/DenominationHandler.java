package ua.edu.ucu.apps.atm;

public class DenominationHandler {
    private int denomination;
    private DenominationHandler next;

    public DenominationHandler(int denomination) {
        this.denomination = denomination;
    }

    public void setNext(DenominationHandler next) {
        this.next = next;
    }

    public void handle(WithdrawalRequest request) {
        int amount = request.getRemainingAmount();
        if (amount >= denomination) {
            int count = amount / denomination;
            request.addBills(denomination, count);
            request.setRemainingAmount(amount % denomination);
        }
        
        if (next != null && request.getRemainingAmount() > 0) {
            next.handle(request);
        }
    }
}