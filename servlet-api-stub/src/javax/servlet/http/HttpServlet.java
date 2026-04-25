package javax.servlet.http;

import javax.servlet.*;
import java.io.IOException;

public abstract class HttpServlet implements Servlet {
    private ServletConfig config;

    public void init(ServletConfig config) throws ServletException {
        this.config = config;
    }

    public ServletConfig getServletConfig() {
        return config;
    }

    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        if (req instanceof HttpServletRequest && res instanceof HttpServletResponse) {
            doGet((HttpServletRequest) req, (HttpServletResponse) res);
        } else {
            throw new ServletException("Non-HTTP request or response");
        }
    }

    public String getServletInfo() {
        return null;
    }

    public void destroy() {
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
