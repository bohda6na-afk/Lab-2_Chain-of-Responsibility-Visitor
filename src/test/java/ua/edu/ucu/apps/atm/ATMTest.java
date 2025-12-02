package ua.edu.ucu.apps.atm;

import org.junit.jupiter.api.Test;

import ua.edu.ucu.apps.atm.ATM;

import static org.junit.jupiter.api.Assertions.*;

public class ATMTest {
    
    @Test
    public void testValidWithdrawal() {
        ATM atm = new ATM(new int[]{100, 50, 20, 10, 5, 1});
        String result = atm.withdraw(287);
        assertTrue(result.contains("100 x 2"));
        assertTrue(result.contains("50 x 1"));
        assertTrue(result.contains("20 x 1"));
        assertTrue(result.contains("10 x 1"));
        assertTrue(result.contains("5 x 1"));
        assertTrue(result.contains("1 x 2"));
    }
    

    @Test
    public void testExactAmount() {
        ATM atm = new ATM(new int[]{50, 20, 10});
        String result = atm.withdraw(80);
        assertTrue(result.contains("50 x 1"));
        assertTrue(result.contains("20 x 1"));
        assertTrue(result.contains("10 x 1"));
    }
    
    @Test
    public void testInvalidAmount() {
        ATM atm = new ATM(new int[]{50, 20});
        String result = atm.withdraw(0);
        assertEquals("Invalid amount", result);
    }
    
    @Test
    public void testCannotDispenseExact() {
        ATM atm = new ATM(new int[]{50, 20});
        String result = atm.withdraw(35);
        assertTrue(result.contains("Cannot dispense exact amount"));
    }
}