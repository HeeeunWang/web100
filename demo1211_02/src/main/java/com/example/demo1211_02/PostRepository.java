package com.example.demo1211_02;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class PostRepository {
    private static final List<Post> POSTS = List.of(
        new Post(1, "게시판 이용 안내", "관리자", "욕설과 광고 글은 삭제됩니다. \n문의는 관리자에게", 1520, true, LocalDateTime.of(2026,11,2,9,0)),
        new Post(2, "JSP에서 EL을 쓰면 편합니다.", "kim", "${} 하나로 속성을 꺼냅니다.", 87, false, LocalDateTime.of(2026,11,20,14,30)),
        new Post(3, "JSTL forEach로 목록 만들기", "lee", "varStatus로 번호를 붙입니다.", 132, false, LocalDateTime.of(2026,11,21,10,5)),
        new Post(4, "<script>alert('XSS')</script>이벤트 당첨!", "guest", "이스케이프하지 않으면 스크립트가 실행됩니다.", 3, false, LocalDateTime.of(2026,11,22,18,45)),
        new Post(5, "날짜와 숫자 형식은 fmt 라이브러리로 처리하면 화면마다 같은 모양을 유지할 수 있습니다.", "park", "fmt:formatNumber", 12034, false, LocalDateTime.of(2026,11,25,8,15))
    );

    private PostRepository(){}

    public static List<Post> findAll(String keyword){
        List<Post> result = new ArrayList<>();
        for(Post p: POSTS){
            if(keyword==null||keyword.isBlank()||p.getTitle().contains(keyword)){
                result.add(p);
            }
        }
        return result;
    }

    public static Post findById(int id){
        for (Post p: POSTS){
            if(p.getId()==id){
                return p;
            }
        }
        return null;
    }
}
