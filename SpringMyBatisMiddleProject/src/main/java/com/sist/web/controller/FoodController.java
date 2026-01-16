package com.sist.web.controller;
import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.sist.web.service.*;
import com.sist.web.vo.*;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class FoodController {
    public final FoodService fService;
    
    // 페이지 이동 시 검색 조건 유지를 위한 변수 (필요 시)
    private String[] fa;
    private String s;

    @GetMapping("/list")
    public String food_list(@RequestParam(name="page", required = false) String page, Model model) {
        if(page == null) page = "1";
        int curpage = Integer.parseInt(page);
        
        Map map = new HashMap();
        map.put("pStart", (curpage - 1) * 12);
        
        List<FoodVO> list = fService.foodListData(map);
        int totalpage = fService.foodTotalPage();
        
        model.addAttribute("list", list);
        model.addAttribute("totalpage", totalpage);
        model.addAttribute("curpage", curpage);
        
        return "list";
    }

    @GetMapping("/detail")
    public String food_detail(@RequestParam("fno") int fno, Model model) {
        Map map = new HashMap();
        map.put("pNo", fno);
        FoodVO vo = fService.foodDetailData(map);
        model.addAttribute("vo", vo);
        return "detail";
    }

    @RequestMapping("/find")
    public String food_find(
        @RequestParam(name="fs", required = false) String[] fsArr, // 체크박스 (배열)
        @RequestParam(name="ss", required = false) String ss,      // 검색어 (단일 문자열로 수정됨)
        @RequestParam(name="page", required = false) String page, 
        Model model) 
    {
        // 검색 버튼을 눌렀을 때 (파라미터가 들어올 때) 유효성 체크
        if(fsArr != null && ss != null) {
            fa = fsArr;
            s = ss;
        }
        
        if(page == null) page = "1";
        int curpage = Integer.parseInt(page);
        
        Map map = new HashMap();
        map.put("fsArr", fa); // 이전에 저장된 검색 필드 사용
        map.put("ss", s);     // 이전에 저장된 검색어 사용
        map.put("start", (curpage - 1) * 12);
        
        // 검색 데이터 가져오기
        List<FoodVO> list = fService.foodFindData(map);
        int totalpage = fService.foodFindTotalPage(map);
        
        model.addAttribute("list", list);
        model.addAttribute("curpage", curpage);
        model.addAttribute("totalpage", totalpage);
        model.addAttribute("ss", s);
        model.addAttribute("fs", fa);
        
        return "find";
    }
}