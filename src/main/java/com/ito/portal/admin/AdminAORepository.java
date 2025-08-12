package com.ito.portal.admin;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminAORepository {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	private String ALL_QUERY = 
			"select A0.name as menuname1, A1.menu_id, A1.name as menuname2 , B.name as menuname3, B.etc, C.doc_name, C.doc_type, C.down_link,  C.status"
			+ " from (select *from TBL_AO_MENU where level='0')  A0,"
			+ " (select *from TBL_AO_MENU where level='1')  A1,"
			+ " TBL_AO_CONTENT B,"
			+ " TBL_AO_DOCUMENT C"
			+" where A0.menu_id = A1.parent_id"
			+" and A1.menu_id = B.menu_id"
			+" and B.content_id = C.content_id";
	private String documentList = 
			"select A0.name as menuname1,"
			+ " A0.menu_id as menuid1,"
			+ " A1.name as menuname2,"
			+ " A1.menu_id as menuid2,"
			+ " B.name as menuname3,"
			+ " B.content_id,"
			+ " B.etc,"
			+ " C.doc_name,"
			+ " C.doc_id,"
			+ " C.doc_type,"
			+ " C.down_link,  "
			+ " C.status"
			+ " from "
			+ " (select *from TBL_AO_MENU where level='0')  A0,"
			+ " (select *from TBL_AO_MENU where level='1')  A1,"
			+ " TBL_AO_CONTENT B,"
			+ " TBL_AO_DOCUMENT C"
			+ " where A0.menu_id = A1.parent_id"
			+ " and A1.menu_id = B.menu_id"
			+ " and B.content_id = C.content_id"
			+ " and A0.menu_id='1'"
			+ " and B.menu_id='5'";
	// 중분류 조회
	private String selectLevel1List = 
			"select menu_id,  name, parent_id"
			+ " from TBL_AO_MENU"
			+ " where parent_id = ?";
	// 소분류(세부내용) 조회
	private String selectContentList = 
			"select D.name as menuname1, C.*"
			+" from (select A.parent_id, A.menu_id, A.name as menuname2, B.name as menuname3, B.content_id, B.etc"
			+ " from TBL_AO_MENU A,"
			+ " TBL_AO_CONTENT B"
			+ " where A.menu_id = B.menu_id"
			+ " and B.menu_id = ?) C,"
			+ " TBL_AO_MENU D"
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
			+" from  (select *from TBL_AO_MENU where level='0')  A0,"
			+" (select *from TBL_AO_MENU where level='1')  A1,"
			+" TBL_AO_CONTENT B,"
			+" TBL_AO_DOCUMENT C"
			+" where A0.menu_id = A1.parent_id"
			+" and A1.menu_id = B.menu_id"
			+" and B.content_id = C.content_id"
			+" and A0.menu_id= ?"
			+" and B.menu_id= ?"
			+" and C.status ='A'";
	private String insertData = 
			"insert into TBL_AO_DOCUMENT(content_id, doc_name, doc_type, down_link, status) values(?,?,?,?,'A')";
	private String modifyData = 
			"update TBL_AO_DOCUMENT set doc_name = ?, down_link = ?, update_dt = current_timestamp where doc_id = ?";
	private String deleteData = 
			"update TBL_AO_DOCUMENT set status = ?, update_dt = current_timestamp where doc_id = ?";
	private String insertHistory = 
			"insert into TBL_AO_HISTORY(MENU1, MENU2, MENU3, DOC_ID, GUBUN, IP, HISTORY_DATE) values (?,?,?,?,?,?,current_timestamp)";
	// 해당 대메뉴 > 중메뉴  출력
		public List<AdminDto> selectLevel1(int parentId) {
			return jdbcTemplate.query(selectLevel1List, (rs, row) -> {
				return AdminDto.level1Dto(
							rs.getInt("menu_id")
						   ,rs.getInt("parent_id")
						   ,rs.getString("name")
						);
					},parentId);
			}
		
	// 해당 대메뉴 > 중메뉴 > 소메뉴 출력
	public List<AdminDto> selectMenu(int menuId1) {
		return jdbcTemplate.query(selectContentList, (rs, row) -> {
			return AdminDto.contentDto(
						rs.getInt("menu_id")
					   ,rs.getInt("parent_id")
					   ,rs.getString("menuname1")
					   ,rs.getString("menuname2")
					   ,rs.getString("menuname3")
					   ,rs.getInt("content_id")
					   ,rs.getString("etc")
					);
				},menuId1);
		}
	// 해당 대메뉴 > 중메뉴 > 소메뉴 > 문서 목록 출력
		public List<AdminDto> selectDocument(int menuId1,int menuId2) {
			return jdbcTemplate.query(selectDocList, (rs, row) -> {
				return AdminDto.documentDto(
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
		public void registData(int contentId, String docName, int docType, String downLink) {
			jdbcTemplate.update(insertData, contentId, docName, docType, downLink);
		}
		
		public void modifyData(int docId, String docName, String downLink) {
			jdbcTemplate.update(modifyData, docName, downLink,docId);
		}
		
		public void deleteData(int docId) {
			jdbcTemplate.update(deleteData, 'B', docId); // 삭제하면 delete 되는 게 아니라, status = B로 update
		}
		public void insertHistory(String menu1, String menu2, String menu3, int docId, String gubun, String ip) {
			jdbcTemplate.update(insertHistory, menu1, menu2, menu3, docId, gubun, ip); // 삭제하면 delete 되는 게 아니라, status = B로 update
		}
}