package com.ll.wiseSaying;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Rq {

    private String action;
    private Map<String, String> paramMap;

    public Rq(String cmd) {

        paramMap = new HashMap<>();
        String[] cmdBits = cmd.split("\\?");       // ["삭제", "id=1"] 분리
        action = cmdBits[0];
        String params = cmdBits.length > 1 ? cmdBits[1] : "";

        String[] paramsBits = params.split("&");
/*        for(String param : paramsBits) {
            String[] paramBits = param.split("=");
            String key = paramBits[0];
            String value = paramBits.length > 1 ? paramBits[1] : "";

            paramMap.put(key, value);
        }*/

        // stream
        Arrays.stream(paramsBits)   // 가정 ["id=1", "name=aaa", "age=20"]
                .map((param) -> param.split("="))   // "id=1"
                .filter((paramBits) -> paramBits.length == 2
                        && paramBits[0] != null && paramBits[1] != null)    // ["id", "1"]
                .collect(Collectors.toMap(               // 여기는 그냥 gpt에게 물어봐도 됨 ex) 위 코드 복사 후 최종 맵으로 바꿔죠
                        bits -> bits[0],       // 물론 공부할때는 힘겹게 쳐봐야함. 딸깍 금지
                        bits -> bits[1]
                ));
    }

    public String getAction() {
        return action;
    }

    public String getPararm(String key, String defaultvalue) {

        if(paramMap.containsKey(key)) {
            return paramMap.get(key);  // 고객이 넘긴 파라미터 줘
        }
        return defaultvalue;
    }

    public int getParamAsInt(String key, int defaultValue) {

        try {
            return Integer.parseInt(paramMap.get(key));  // 고객이 넘긴 파라미터 숫자로 줘
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}

// 행위?파라미터
// 수정?id=1&title=aaa&body=bbb  (cnd 모양)
// id=1 & title=aaa & body=bbb   (파라미터가 3개 -> 값 3개 -> 여러개의 값을 이름 붙여서 저장 -> Map)
// id = 1
// title = aaa
// body = bbb
// (키) = (value)