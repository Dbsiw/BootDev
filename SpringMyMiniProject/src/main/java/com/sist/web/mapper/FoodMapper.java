package com.sist.web.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.sist.web.vo.FoodVO;

/*
	public class FoodVO {
	private int fno,hit;
	private String name,type,phone,address,theme,price,poster,images,content;
	private double score;
 */
@Mapper
public interface FoodMapper {

	@Select("SELECT fno, name, address, poster "
	      + "FROM (SELECT fno, name, address, poster "
	      + "FROM menupan_food ORDER BY fno ASC) "
	      + "WHERE rownum <= 3")
	public List<FoodVO> foodListData();
	
	@Select("SELECT * FROM menupan_food "
			+"WHERE fno=#{fno}")
	public FoodVO foodDetailData(int fno);

	
}
