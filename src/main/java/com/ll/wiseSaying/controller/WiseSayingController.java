package com.ll.wiseSaying.controller;

import com.ll.wiseSaying.Rq;
import com.ll.wiseSaying.entity.WiseSaying;
import com.ll.wiseSaying.service.WiseSayingService;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

// controller는 서비스에게 부탁할 수 만 있으면 된다.
// findById : 요리를 부탁하면 service가 해줌

public class WiseSayingController {

    private Scanner sc = new Scanner(System.in);
    private WiseSayingService wiseSayingService = new WiseSayingService();

    public void actionModify(Rq rq) {
        int id = rq.getParamAsInt("id", -1);

        if(id == -1) {
            System.out.println("id를 제대로 입력해주세요.");
            return;
        }

        WiseSaying wiseSaying = wiseSayingService.findById(id);

        if (wiseSaying == null) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        System.out.print("명언(기존) : %s\n".formatted(wiseSaying.getContent()));
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가(기존) : %s\n".formatted(wiseSaying.getAuthor()));
        System.out.print("작가 : ");
        String author = sc.nextLine();

        wiseSayingService.modify(wiseSaying, content, author);
    }

    public void actionDelete(Rq rq) {

        int id = rq.getParamAsInt("id", -1);

        if(id == -1) {
            System.out.println("id를 제대로 입력해주세요.");
            return;
        }

        boolean rst = wiseSayingService.delete(id);

        if (!rst) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        System.out.println("%d번 명언이 삭제되었습니다.".formatted(id));
    }

    public void actionList() {
        System.out.println("번호 / 작가 / 명언 / 작성일 / 수정일");
        System.out.println("----------------------");
        List<WiseSaying> foundedWiseSayings = wiseSayingService.findList();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy년 MM월 dd일 H시 mm분 ss초");

        for (WiseSaying wiseSaying : foundedWiseSayings) {
            System.out.printf("%d / %s / %s / %s / %s\n", wiseSaying.getId(),
                    wiseSaying.getAuthor(), wiseSaying.getContent(),
                    wiseSaying.getCreateDate().format(formatter),
                    wiseSaying.getModifyDate().format(formatter));
        }
    }

    public void actionWrite() {
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();

        WiseSaying wiseSaying = wiseSayingService.write(content, author);
        System.out.println(wiseSaying.getId() + "번 명언이 등록되었습니다.");
    }
}

// 31강
// 시간 포멧 바꾸는 것 -> gpt한테 물어봐!

// WiseSayingController 객체를 한번만 만든다. -> 두개 이상 만들면 저장공간이 이원화 될 가능성 존재
// 반면 WiseSaying 객체는 여러개 만들어서 쓴다
// 즉, 객체를 하나만 쓰는지 여러개 사용하느냐가 다르다
// 한번만 쓰는걸 싱귤텀 객체?