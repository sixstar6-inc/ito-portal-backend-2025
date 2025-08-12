package com.ito.mobile.Dto;

import java.time.LocalDateTime;

import com.ito.common.GoogleDriveUtil;
import com.ito.portal.admin.AdminDto;

public class MobileDto {
	
	private int menuId; // 메뉴 아이디
	private String menuName1; // 메뉴 이름
	private String menuName2; // 메뉴 이름
	private int level; // 메뉴 레벨
	private int parentId; // 상위 메뉴 아이디
	//private String useYn; // 사용 여부
	
	private int contentId; // 컨텐츠 아이디
	private String menuName3; // 세부내용명
	private String etc; // 비고
	
	private int docId; // 문서 아이디
	private String docName; // 문서명
	private String docType; // 문서 타입
	private String downLink; // 다운로드 링크
	private String status; // 상태
	private LocalDateTime createDt; // 생성 날짜
	private LocalDateTime updateDt; // 수정 날짜
	
	public String getThumbnailUrl() {
		return thumbnailUrl;
	}
	
	private String thumbnailUrl; //썸네일링크
	
	public MobileDto(int menuId, int parentId, String menuName1, String menuName2, int contentId, String menuName3, String etc, int docId, String docName, String docType, String downLink, String status) {
		this.menuId = menuId;
		this.parentId = parentId;
		this.menuName1 = menuName1;
		this.menuName2 = menuName2;
		this.contentId =contentId;
		this.menuName3 = menuName3;
		this.etc = etc; // 비고
		this.docId = docId; // 문서 ID
		this.docName = docName; // 문서명
		this.docType = docType; // 문서 타입
		this.downLink = downLink; // 다운로드 링크
		this.status = status; // 상태
		this.thumbnailUrl = GoogleDriveUtil.generateThumbnailUrl(this.downLink);
	}
	
	public static MobileDto level0Dto(int menuId, int parentId, String menuName2) {
		return new MobileDto(menuId,parentId,null,menuName2,' ',null,null,' ',null,null,null,null);
	}
	public static MobileDto level1Dto(int menuId, int parentId, String menuName2) {
		return new MobileDto(menuId,parentId,null,menuName2,' ',null,null,' ',null,null,null,null);
	}
	public static MobileDto contentDto(int menuId, int parentId, String menuName1, String menuName2, String menuName3, int contentId, String etc) {
		return new MobileDto(menuId,parentId,menuName1,menuName2,contentId,menuName3,etc,' ',null,null,null,null);
	}
	public static MobileDto documentDto(int menuId, String menuName2, String menuName3, int contentId,int docId, String docName, String docType, String downLink, String status) {
		return new MobileDto(menuId,' ',null,menuName2,contentId,menuName3,null,docId,docName,docType,downLink,status);
	}
	/* 메뉴ID (TBL_MENU, TBL_CONTENT 테이블) */
	public int getMenuId() {
		return menuId;
	}
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	/* 메뉴명 (TBL_MENU 테이블) */
	public String getMenuName1() {
		return menuName1;
	}
	public void setMenuName1(String menuName1) {
		this.menuName1 = menuName1;
	}
	public String getMenuName2() {
		return menuName2;
	}
	public void setMenuName2(String menuName2) {
		this.menuName2 = menuName2;
	}
	/* 메뉴레벨 (TBL_MENU 테이블) */
	public int getLevel() {
		return level;
	}
	public void setLevel(int level) {
		this.level = level;
	}
	/* 상위 메뉴 ID (TBL_MENU 테이블) */
	public int getParentId() {
		return parentId;
	}
	public void setParentId(int parentId) {
		this.parentId = parentId;
	}
	/* 사용여부 (TBL_MENU 테이블) */
	/*public String getUseYn() {
		return useYn;
	}
	public void setUseYn(String useYn) {
		this.useYn = useYn;
	}*/
	/* 컨텐츠 ID (TBL_CONTENT, TBL_DOCUMENT 테이블) */
	public int getContentId() {
		return contentId;
	}
	public void setContentId(int contentId) {
		this.contentId = contentId;
	}
	/* 세부내용명 (TBL_CONTENT 테이블) */
	public String getMenuName3() {
		return menuName3;
	}
	public void setMenuName3(String menuName3) {
		this.menuName3 = menuName3;
	}
	/* 비고 (TBL_CONTENT 테이블) */
	public String getEtc() {
		return etc;
	}
	public void setEtc(String etc) {
		this.etc = etc;
	}
	/* 문서 ID (TBL_DOCUMENT 테이블) */
	public int getDocId() {
		return docId;
	}
	public void setDocId(int docId) {
		this.docId = docId;
	}
	/* 문서명 (TBL_DOCUMENT 테이블) */
	public String getDocName() {
		return docName;
	}
	public void setDocName(String docName) {
		this.docName = docName;
	}
	/* 문서 타입 (TBL_DOCUMENT 테이블) */
	public String getDocType() {
		return docType;
	}
	public void setDocType(String docType) {
		this.docType = docType;
	}
	/* 다운로드 링크 (TBL_DOCUMENT 테이블) */
	public String getDownLink() {
		return downLink;
	}
	public void setDownLink(String downLink) {
		this.downLink = downLink;
		this.thumbnailUrl = GoogleDriveUtil.generateThumbnailUrl(this.downLink);
	}
	/* 상태 (TBL_DOCUMENT 테이블) */
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	/* 생성날짜 (TBL_MENU, TBL_CONTENT, TBL_DOCUMENT 테이블) */
	public LocalDateTime getCreateDt() {
		return createDt;
	}
	public void setCreateDt(LocalDateTime createDt) {
		this.createDt = createDt;
	}
	/* 생성날짜 (TBL_MENU, TBL_CONTENT, TBL_DOCUMENT 테이블) */
	public LocalDateTime getUpdateDt() {
		return updateDt;
	}
	public void setUpdateDt(LocalDateTime updateDt) {
		this.updateDt = updateDt;
	}
	
	
	
	
	
	/*@Override
	public String toString() {
		return "SampleDto [sampleId=" + sampleId + ", name=" + name + ", useYn=" + useYn + ", amount=" + amount
				+ ", createDt=" + createDt + ", updateDt=" + updateDt + "]";
	}*/
}
