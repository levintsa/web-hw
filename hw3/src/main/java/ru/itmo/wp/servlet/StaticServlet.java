package ru.itmo.wp.servlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;

public class StaticServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String uri = request.getRequestURI();
        String[] uris = uri.split("\\+");

        for (String u: uris) {
            File file = getFile(u);
            if (!file.isFile()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
        }
        for (String u : uris) {
            File file = getFile(u);
            if (u.equals(uris[0])) {
                response.setContentType(getServletContext().getMimeType(file.getName()));
            }
            try (OutputStream outputStream = response.getOutputStream()) {
                Files.copy(file.toPath(), outputStream);
            }
        }
    }

    private File getFile (String uri) {
        File localFile = new File("/Users/Owner/Desktop/hw3/src/main/webapp/static", uri);
        return localFile.isFile() ? localFile : new File(getServletContext().getRealPath("/static" + uri));
    }
}
