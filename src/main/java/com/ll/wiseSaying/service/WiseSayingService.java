package com.ll.wiseSaying.service;

import com.ll.wiseSaying.entity.WiseSaying;
import com.ll.wiseSaying.repository.WiseSayingRepository;

import java.util.List;

// wiseSaying -> 재료 저장소, Controller의 역활 x
// Service 에는 System.out 단 하나라도 들어가면 안된다
// Service는 요리사 >> 저장 창고에 관심 없음

public class WiseSayingService {
    WiseSayingRepository wiseSayingRepository = new WiseSayingRepository();

    public WiseSaying findById(int id) {
        return wiseSayingRepository.findById(id);
    }

    public List<WiseSaying> findList() {
        return wiseSayingRepository.findList();
    }

    public void modify(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.setContent(content);
        wiseSaying.setAuthor(author);

        wiseSayingRepository.save(wiseSaying);
    }

    public boolean delete(int deleteTarget) {
        return wiseSayingRepository.delete(deleteTarget);
    }

    public WiseSaying write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying(0, content, author);
        return wiseSayingRepository.save(wiseSaying);
    }
}

// 객체의 모양을 결정하는 것 까지 서비스가 한다
// 그리고 저장하고 삭제하고 불러오고 이런걸 리포지토리가 한다

// 31강
// 최초 생성 날짜 -> 등록할때 만들어짐
// 최근 수정 날짜 -> modify 동작할때
// 수정 날짜의 초기값은 생성날짜
