package com.ll.wiseSaying.repository;

import com.ll.wiseSaying.entity.WiseSaying;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class WiseSayingRepository {
    private List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;

    public WiseSaying findById(int id) {

        int foundedIndex = findIndexById(id);

        if (foundedIndex == -1) {
            return null;
        }

        return wiseSayings.get(foundedIndex);
    }

    private int findIndexById(int id) {
        return IntStream
                .range(0, wiseSayings.size())
                .filter((i) -> wiseSayings.get(i).getId() == id)
                .findFirst()
                .orElse(-1);
    }

    public List<WiseSaying> findList() {

        List<WiseSaying> foundedWiseSayings = new ArrayList<>();

        for (WiseSaying wiseSaying : wiseSayings.reversed()) {
            foundedWiseSayings.add(wiseSaying);
        }

        return foundedWiseSayings;
    }

    public boolean delete(int id) {
        return wiseSayings.removeIf((wiseSaying) -> wiseSaying.getId() == id);
    }

    public WiseSaying save(WiseSaying wiseSaying) {

        if(wiseSaying.getId() == 0) {
            wiseSaying.setId(++lastId);
            wiseSayings.add(wiseSaying);

            wiseSaying.setCreateDate(LocalDateTime.now());
            wiseSaying.setModifyDate(LocalDateTime.now());
        }
        else {
            wiseSaying.setModifyDate(LocalDateTime.now());
        }

        // 수정 코드가 필요하다면 작성. 지금은 필요 X
        return wiseSaying;
    }
}

// 31강
// 생성 날짜와 수정날짜 저장 순간에 등록
// 시간을 신경쓸 필요 가 없음