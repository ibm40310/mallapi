package org.zerock.mallapi.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
public class CartItemListDTO {
  
  private Long cino; //장바구니 아이템의 번호

  private int qty; //장바구니에 등록된 상품의 수량

  private Long pno; //장바구니에 등록된 상품 번호

  private String pname; //장바구니에 등록된 상품 이름

  private int price; //장바구니에 등록된 상품 가격

  private String imageFile; //장바구니에 등록된 상품 이미지

  public CartItemListDTO(Long cino, int qty, Long pno, String pname, int price, String imageFile){
    this.cino = cino;
    this.qty = qty;
    this.pno = pno;
    this.pname = pname;
    this.price = price;
    this.imageFile = imageFile;
  }

}