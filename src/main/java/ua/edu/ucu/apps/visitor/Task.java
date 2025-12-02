package ua.edu.ucu.apps.visitor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class Task<T> {
    private String id;
    private Map<String, String> headers;

    public abstract void apply(T arg);

    public void freeze() {
        id = UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }

    protected void setHeader(String header, String headerValue) {
        if (headers == null) {
            headers = new HashMap<>();
        }
        headers.put(header, headerValue);
    }

    public String getHeader(String header) {
        if (headers == null) {
            return null;
        }
        return headers.get(header);
    }
    
    public void stamp(StampingVisitor visitor) {
        if (this instanceof Signature) {
            visitor.visitSignature((Signature<T>) this);
        } else if (this instanceof Group) {
            visitor.visitGroup((Group<T>) this);
        }
    }
}