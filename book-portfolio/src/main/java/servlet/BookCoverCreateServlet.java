package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import books.BookStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet(urlPatterns = {"/books/new-cover"})
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 2 * 1024 * 1024, maxRequestSize = 5 * 1024 * 1024)
public class BookCoverCreateServlet extends HttpServlet{
    // 이미지 커버 받기 추가
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.getRequestDispatcher("/WEB-INF/views/board/bookCoverForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        // post 방식은 getParameter 전에 문자열 인코딩이 필요함
        request.setCharacterEncoding("UTF-8");
        String createTitle = request.getParameter("createTitle");
        String createAuthor = request.getParameter("createAuthor");
        String createPublisher = request.getParameter("createPublisher");
        String createPrice = request.getParameter("createPrice");
        Integer createIntPrice = null;
        String createDescription = request.getParameter("createDescription");
        Part part;
        String originFilename = null;
        String storedFileName = null;

        try {
            part = request.getPart("coverImage");
        } catch (IllegalStateException | ServletException e) {
            request.setAttribute("errMsg", "파일은 2MB 이하만 올릴 수 있습니다");
            request.getRequestDispatcher("/WEB-INF/views/board/bookCoverForm.jsp").forward(request, response);
            return;
        }
        
        if(createTitle == null || createTitle.isBlank() || createAuthor == null || createAuthor.isBlank()){
            request.setAttribute("errMsg", "도서명과 저자를 입력해주세요");
            // request에 createTitle createAuthor createPublisher createPrice createDescription를 다시 담아야하는지?
            request.getRequestDispatcher("/WEB-INF/views/board/bookCoverForm.jsp").forward(request, response);
            return;
        }
        if(createPrice != null && !createPrice.isBlank()){
            try {
                createIntPrice = Integer.parseInt(createPrice);
                if (createIntPrice<0){
                    request.setAttribute("errMsg", "가격은 0이상의 양수로 입력해주세요");
                    request.setAttribute("createPrice", "");
                    request.getRequestDispatcher("/WEB-INF/views/board/bookCoverForm.jsp").forward(request, response);
                    return;
                }
            } catch (NumberFormatException e) {
                request.setAttribute("errMsg", "가격은 정수로 입력해주세요");
                request.setAttribute("createPrice", "");
                request.getRequestDispatcher("/WEB-INF/views/board/bookCoverForm.jsp").forward(request, response);
                return;
            }
        }
        
        // 파일 저장 로직
        if(part == null || part.getSize() == 0){
            // 업로드가 없다면 기본 커버 선택 (아직 기본 커버를 안넣음 추후 예정)
            // originFilename = getServletContext().getInitParameter("basicCover");
            // storedFileName = getServletContext().getInitParameter("basicCover");
        }else{
            String ext = imageExtension(part);
            if(ext == null){
                request.setAttribute("errMsg", "PNG 또는 JPG 이미지만 올릴 수 있습니다");
                request.getRequestDispatcher("/WEB-INF/views/board/bookCoverForm.jsp").forward(request, response);
                return;
            }
            // UUID 사용 저장 파일명
            storedFileName = UUID.randomUUID() + ext;
            // Path 타입의 경로와 inputSteam으로 커버 저장
            try(InputStream in = part.getInputStream()){
                Path savedPath = Path.of(getServletContext().getInitParameter("uploadDir")).resolve(storedFileName);
                Files.copy(in, savedPath);
            }
            // 원본 파일명
            originFilename = part.getSubmittedFileName();
            originFilename = originFilename.substring(Math.max(originFilename.lastIndexOf('/'), originFilename.lastIndexOf('\\')) + 1);
        }

        store().add(createTitle.trim(), createAuthor.trim(), createPublisher == null ? "" : createPublisher.trim(), 
            createIntPrice, createDescription == null ? "" : createDescription.trim(), originFilename, storedFileName);
        request.getSession().setAttribute("successMsg", "등록되었습니다.");
        response.sendRedirect(request.getContextPath()+"/books");
        // response.sendRedirect(request.getContextPath()+"/books/new"); < request를 초기화시켜서 폼으로 
    }
    // 파일 내용에서 확장자 읽어오기
     private String imageExtension(Part part) throws IOException {
        byte[] head = new byte[8];
        int n;
        try (InputStream in = part.getInputStream()) {
            n = in.readNBytes(head, 0, 8);
        }
        if (n >= 8 && head[0] == (byte) 0x89 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G') {
            return ".png";
        }
        if (n >= 3 && head[0] == (byte) 0xFF && head[1] == (byte) 0xD8 && head[2] == (byte) 0xFF) {
            return ".jpg";
        }
        return null;
    }
    // context의 bookstore객체 참조
    private BookStore store(){
        return (BookStore) getServletContext().getAttribute("bookStore");
    }
}
