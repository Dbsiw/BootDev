package com.sist.web.vo;

import lombok.Data;

@Data
public class FoodVO {
/*
 FNO                                       NOT NULL NUMBER
 NAME                                      NOT NULL VARCHAR2(200)
 TYPE                                      NOT NULL VARCHAR2(100)
 PHONE                                              VARCHAR2(20)
 ADDRESS                                   NOT NULL VARCHAR2(500)
 SCORE                                              NUMBER(2,1)
 THEME                                              CLOB
 PRICE                                              VARCHAR2(50)
 POSTER                                    NOT NULL VARCHAR2(260)
 IMAGES                                             CLOB
 CONTENT                                            CLOB
 HIT                                                NUMBER
 */
private int fno,hit;
private String name,type,phone,address,theme,price,poster,content;
private double score;
}
