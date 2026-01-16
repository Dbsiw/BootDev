package com.sist.web.controller;

import java.util.List;

import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sist.web.mapper.FoodMapper;
import com.sist.web.service.FoodService;
import com.sist.web.vo.FoodVO;

import lombok.RequiredArgsConstructor;
/*
@Select("SELECT fno, name, address, poster, content "
	   + "FROM (SELECT fno, name, address, poster, content "
	   + "FROM menupan_food ORDER BY fno ASC) "
	   + "WHERE rownum <= 3")
	public List<FoodVO> foodListData();
 */
@Controller
@RequiredArgsConstructor
public class FoodController {
	
	private final FoodService fService;
	
	@GetMapping("/")
	public String FoodList(Model model)
	{	
		
		List<FoodVO> fList=fService.foodListData();
		
		model.addAttribute("fList", fList);
		model.addAttribute("main_html","main/home");
		return "main/main";
	}
	@GetMapping("/food/detail")
	public String FoodDetail(@RequestParam("fno")int fno,Model model)
	{
		FoodVO fDetail=fService.foodDetailData(fno);
		
		model.addAttribute("fvo", fDetail);
		model.addAttribute("main_html", "food/detail");
		return "main/main";
	}
	
	
	
}
