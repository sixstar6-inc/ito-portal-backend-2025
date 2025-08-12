package com.ito.mobile.Dto;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MobileIORepository {

	@Autowired
	JdbcTemplate jdbcTemplate;
	// 대분류 조회
		private String selectLevel0List = 
				"select menu_id,  name, parent_id"
				+ " from TBL_IO_MENU"
				+ " where parent_id is null";
	// 중분류 조회
	private String selectLevel1List = 
			"select menu_id,  name, parent_id"
			+ " from TBL_IO_MENU"
			+ " where parent_id is not null";
	// 중분류 조회 - 조건 추가
		private String selectLevel1List2 = 
				"select menu_id,  name, parent_id"
				+ " from TBL_IO_MENU"
				+ " where parent_id = ?";
	// 소분류(세부내용) 조회
		private String selectContentList = 
				"select D.name as menuname1, C.*"
				+" from (select A.parent_id, A.menu_id, A.name as menuname2, B.name as menuname3, B.content_id, B.etc"
				+ " from TBL_IO_MENU A,"
				+ " TBL_IO_CONTENT B"
				+ " where A.menu_id = B.menu_id"
				+ " ) C,"
				+ " TBL_IO_MENU D"
				+" where D.menu_id = C.parent_id";
		// 소분류(세부내용) 조회 - 조건 추가
		private String selectContentList2 = 
				"select D.name as menuname1, C.*"
				+" from (select A.parent_id, A.menu_id, A.name as menuname2, B.name as menuname3, B.content_id, B.etc"
				+ " from TBL_IO_MENU A,"
				+ " TBL_IO_CONTENT B"
				+ " where A.menu_id = B.menu_id"
				+ " and B.menu_id = ?) C,"
				+ " TBL_IO_MENU D"
				+" where D.menu_id = C.parent_id";
		// 문서 조회
		private String selectDocList = 
				"select A0.name as menuname1,"
				+" A0.menu_id as menuid1,"
				+" A1.name as menuname2,"
				+" A1.menu_id as menuid2,"
				+" B.name as menuname3,"
				+" B.content_id,"
				+" B.etc,"
				+" C.doc_name,"
				+" C.doc_id,"
				+" C.doc_type,"
				+" C.down_link,"
				+" C.status"
				+" from  (select *from TBL_IO_MENU where level='0')  A0,"
				+" (select *from TBL_IO_MENU where level='1')  A1,"
				+" TBL_IO_CONTENT B,"
				+" TBL_IO_DOCUMENT C"
				+" where A0.menu_id = A1.parent_id"
				+" and A1.menu_id = B.menu_id"
				+" and B.content_id = C.content_id"
				+" and C.status ='A'";
		
		// 문서 조회 - 조건 추가
		private String selectDocList2 = 
				"select A0.name as menuname1,"
				+" A0.menu_id as menuid1,"
				+" A1.name as menuname2,"
				+" A1.menu_id as menuid2,"
				+" B.name as menuname3,"
				+" B.content_id,"
				+" B.etc,"
				+" C.doc_name,"
				+" C.doc_id,"
				+" C.doc_type,"
				+" C.down_link,"
				+" C.status"
				+" from  (select *from TBL_IO_MENU where level='0')  A0,"
				+" (select *from TBL_IO_MENU where level='1')  A1,"
				+" TBL_IO_CONTENT B,"
				+" TBL_IO_DOCUMENT C"
				+" where A0.menu_id = A1.parent_id"
				+" and A1.menu_id = B.menu_id"
				+" and B.content_id = C.content_id"
				+" and A0.menu_id= ?"
				+" and B.menu_id= ?"
				+" and C.status ='A'";
	// 대메뉴 출력
	public List<MobileDto> selectLevel0() {
		return jdbcTemplate.query(selectLevel0List, (rs, row) -> {
			return MobileDto.level0Dto(
						rs.getInt("menu_id")
					   ,rs.getInt("parent_id")
					   ,rs.getString("name")
					);
				});
		}
		// 해당 대메뉴 > 중메뉴  출력
		public List<MobileDto> selectLevel1() {
			return jdbcTemplate.query(selectLevel1List, (rs, row) -> {
				return MobileDto.level1Dto(
							rs.getInt("menu_id")
						   ,rs.getInt("parent_id")
						   ,rs.getString("name")
						);
					});
			}
		// 해당 대메뉴 > 중메뉴  출력(조건 추가)
			public List<MobileDto> selectLevel1(int parentId) {
				return jdbcTemplate.query(selectLevel1List2, (rs, row) -> {
					return MobileDto.level1Dto(
								rs.getInt("menu_id")
							   ,rs.getInt("parent_id")
							   ,rs.getString("name")
							);
						},parentId);
				}
			
		// 해당 대메뉴 > 중메뉴 > 소메뉴 출력
		public List<MobileDto> selectMenu() {
			return jdbcTemplate.query(selectContentList, (rs, row) -> {
				return MobileDto.contentDto(
							rs.getInt("menu_id")
						   ,rs.getInt("parent_id")
						   ,rs.getString("menuname1")
						   ,rs.getString("menuname2")
						   ,rs.getString("menuname3")
						   ,rs.getInt("content_id")
						   ,rs.getString("etc")
						);
					});
			}
		// 해당 대메뉴 > 중메뉴 > 소메뉴 출력 (조건 추가)
				public List<MobileDto> selectMenu(int menuId) {
					return jdbcTemplate.query(selectContentList2, (rs, row) -> {
						return MobileDto.contentDto(
									rs.getInt("menu_id")
								   ,rs.getInt("parent_id")
								   ,rs.getString("menuname1")
								   ,rs.getString("menuname2")
								   ,rs.getString("menuname3")
								   ,rs.getInt("content_id")
								   ,rs.getString("etc")
								);
							},menuId);
					}
		// 해당 대메뉴 > 중메뉴 > 소메뉴 > 문서 목록 출력
			public List<MobileDto> selectDocument() {
				return jdbcTemplate.query(selectDocList, (rs, row) -> {
					return MobileDto.documentDto(
								rs.getInt("menu_id")
							   ,rs.getString("menuname2")
							   ,rs.getString("menuname3")
							   ,rs.getInt("content_id")
							   ,rs.getInt("doc_id")
							   ,rs.getString("doc_name")
							   ,rs.getString("doc_type")
							   ,rs.getString("down_link")
							   ,rs.getString("status")
							);
						});
				}
			// 해당 대메뉴 > 중메뉴 > 소메뉴 > 문서 목록 출력 (조건 추가)
						public List<MobileDto> selectDocument(int menuId1,int menuId2) {
							return jdbcTemplate.query(selectDocList2, (rs, row) -> {
								return MobileDto.documentDto(
											rs.getInt("menu_id")
										   ,rs.getString("menuname2")
										   ,rs.getString("menuname3")
										   ,rs.getInt("content_id")
										   ,rs.getInt("doc_id")
										   ,rs.getString("doc_name")
										   ,rs.getString("doc_type")
										   ,rs.getString("down_link")
										   ,rs.getString("status")
										);
									},menuId1,menuId2);
							}
}