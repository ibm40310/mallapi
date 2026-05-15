package org.zerock.mallapi.dto;

import lombok.Data;

@Data
public class CartItemDTO {

  private String email; //장바구니에 상품을 넣는 사용자 이메일

  private Long pno; //장바구니에 넣는 상품 번호

  private int qty; //장바구니에 넣는 상품 수량

  private Long cino; //장바구니아이템의 번호 

}