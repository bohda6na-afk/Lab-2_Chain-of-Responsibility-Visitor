package ua.edu.ucu.apps.visitor;
import java.util.Stack;

public class GroupStampingVisitor implements StampingVisitor {
    private Stack<String> groupStack = new Stack<>();
    
    @Override
    public void visitGroup(Group<?> group) {
        groupStack.push(group.groupUuid);
        
        for (Task<?> task : group.getTasks()) {
            if (task instanceof Signature) {
                visitSignature((Signature<?>) task);
            } else if (task instanceof Group) {
                visitGroup((Group<?>) task);
            }
        }
        
        groupStack.pop();
    }
    
    @Override
    public void visitSignature(Signature<?> signature) {
        if (!groupStack.isEmpty()) {
            signature.setHeader("group_id", groupStack.peek());
        }
    }
}