package ua.edu.ucu.apps.visitor;

public interface StampingVisitor {
    void visitSignature(Signature<?> signature);
    void visitGroup(Group<?> group);
}