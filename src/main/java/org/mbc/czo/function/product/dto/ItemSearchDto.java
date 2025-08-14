package org.mbc.czo.function.product.dto;

import lombok.Getter;
import lombok.Setter;
import org.mbc.czo.function.product.constant.ItemSellStatus;

@Getter
@Setter
public class ItemSearchDto { // 상품조회 조건 (상품찾는)

    private String searchDateType; //  상품 날짜 검색 조회

    private ItemSellStatus searchSellStatus; // 판매 상태 검색

    private String searchBy; // 검색기준

    private String searchQuery = ""; // 검색 쿼리 검색어를 저장 할 변수
}
