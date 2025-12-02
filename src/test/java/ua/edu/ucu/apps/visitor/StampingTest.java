package ua.edu.ucu.apps.visitor;
import org.junit.jupiter.api.Test;

import ua.edu.ucu.apps.visitor.Group;
import ua.edu.ucu.apps.visitor.Signature;

import static org.junit.jupiter.api.Assertions.*;

public class StampingTest {
    
    /**
     * 
     */
    @Test
    public void testGroupStamping() {
        Group<Integer> group = new Group<>();
        Signature<Integer> sig1 = new Signature<>(System.out::println);
        Signature<Integer> sig2 = new Signature<>(x -> System.out.println(x * 2));
        
        group.addTask(sig1).addTask(sig2);
        group.apply(10);
        
        assertNotNull(sig1.getHeader("group_id"));
        assertNotNull(sig2.getHeader("group_id"));
        assertEquals(sig1.getHeader("group_id"), sig2.getHeader("group_id"));
        assertEquals(group.groupUuid, sig1.getHeader("group_id"));
    }
    

    @Test
    public void testNestedGroupStamping() {
        Group<Integer> innerGroup = new Group<>();
        Signature<Integer> sig1 = new Signature<>(System.out::println);
        innerGroup.addTask(sig1);
        
        Group<Integer> outerGroup = new Group<>();
        Signature<Integer> sig2 = new Signature<>(x -> System.out.println(x * 2));
        outerGroup.addTask(innerGroup).addTask(sig2);
        
        outerGroup.apply(10);
        
        assertNotNull(sig1.getHeader("group_id"));
        assertNotNull(sig2.getHeader("group_id"));
        assertEquals(innerGroup.groupUuid, sig1.getHeader("group_id"));
        assertEquals(outerGroup.groupUuid, sig2.getHeader("group_id"));
    }
}