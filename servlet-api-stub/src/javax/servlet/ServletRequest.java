package javax.servlet;

public interface ServletRequest {
    RequestDispatcher getRequestDispatcher(String path);
    Object getAttribute(String name);
    void setAttribute(String name, Object value);
}
