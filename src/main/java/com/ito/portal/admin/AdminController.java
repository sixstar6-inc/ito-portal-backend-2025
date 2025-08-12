/*  DB ITO 지식 포탈 관리자 화면 Controller */
/* [DBLI START] 신제원 | 2024.07.09 | 최초 작성 */

package com.ito.portal.admin;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ito.common.ControllerHelper;

@Controller
@RequestMapping("/admin")


public class AdminController {
	@Autowired AdminAORepository AdminAORepository;
	@Autowired AdminIORepository AdminIORepository;
	@Autowired
	JdbcTemplate jdbcTemplate;
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	String ip = "";
	
	
	/* AO 영역 ============================================================================================ */
	
	/* AO - 프로젝트 계획 메뉴 */
	@GetMapping("/AO/planView")
	public String aoPlanView(Model model, @RequestParam(value="menuId", defaultValue="5") int menuId) {
		List<AdminDto> level1List = AdminAORepository.selectLevel1(1);
		List<AdminDto> menuList = AdminAORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminAORepository.selectDocument(1,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/AO/planView";
	}
	
	/* AO - 프로젝트 계획 등록 */
	@RequestMapping("/AO/planView/regist")
	public String aoPlanViewRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="5") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_AO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		AdminAORepository.registData(contentId, docName, docType, downLink);
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		return "redirect:/admin/AO/planView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 계획 수정 */
	@RequestMapping("/AO/planView/modify")
	public String aoPlanViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="5") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		AdminAORepository.modifyData(docId, docName, downLink);
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		return "redirect:/admin/AO/planView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 계획 삭제 */
	@RequestMapping("/AO/planView/delete")
	public String aoPlanViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="5") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		AdminAORepository.deleteData(docId);
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		return "redirect:/admin/AO/planView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 수행 메뉴 */
	@GetMapping("/AO/executeView")
	public String aoExecuteView(Model model, @RequestParam(value="menuId", defaultValue="10") int menuId) {
		
		List<AdminDto> level1List = AdminAORepository.selectLevel1(2);
		List<AdminDto> menuList = AdminAORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminAORepository.selectDocument(2,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/AO/executeView";
	}
	
	/* AO - 프로젝트 수행 등록 */
	@RequestMapping("/AO/executeView/regist")
	public String aoExecuteViewRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="10") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_AO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminAORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/AO/executeView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 수행 수정 */
	@RequestMapping("/AO/executeView/modify")
	public String aoExecuteViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="10") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		AdminAORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/AO/executeView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 수행 삭제 */
	@RequestMapping("/AO/executeView/delete")
	public String aoExecuteViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="10") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.deleteData(docId);
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		return "redirect:/admin/AO/executeView?menuId="+modMenuId;
	}

	/* AO - 프로젝트 운영 메뉴 */
	@GetMapping("/AO/manageView")
	public String aoManageView(Model model, @RequestParam(value="menuId", defaultValue="18") int menuId) {
		
		List<AdminDto> level1List = AdminAORepository.selectLevel1(3);
		List<AdminDto> menuList = AdminAORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminAORepository.selectDocument(3,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/AO/manageView";
	}
	
	/* AO - 프로젝트 운영 등록 */
	@RequestMapping("/AO/manageView/regist")
	public String aoManageViewRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="18") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_AO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminAORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/AO/manageView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 운영 수정 */
	@RequestMapping("/AO/manageView/modify")
	public String aoManageViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="18") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		
		AdminAORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/AO/manageView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 운영 삭제 */
	@RequestMapping("/AO/manageView/delete")
	public String aoManageViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="18") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		AdminAORepository.deleteData(docId);
		return "redirect:/admin/AO/manageView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 유지보수 메뉴 */
	@GetMapping("/AO/maintView")
	public String aoMaintView(Model model, @RequestParam(value="menuId", defaultValue="19") int menuId) {
		
		List<AdminDto> level1List = AdminAORepository.selectLevel1(4);
		List<AdminDto> menuList = AdminAORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminAORepository.selectDocument(4,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/AO/maintView";
	}
	
	/* AO - 프로젝트 유지보수 등록 */
	@RequestMapping("/AO/maintView/regist")
	public String aoMaintViewwRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="19") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_AO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminAORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/AO/maintView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 유지보수 수정 */
	@RequestMapping("/AO/maintView/modify")
	public String aoMaintViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="19") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		
		AdminAORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/AO/maintView?menuId="+modMenuId;
	}
	
	/* AO - 프로젝트 유지보수 삭제 */
	@RequestMapping("/AO/maintView/delete")
	public String aoMaintViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="19") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminAORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		AdminAORepository.deleteData(docId);
		return "redirect:/admin/AO/maintView?menuId="+modMenuId;
	}
	
	/* IO 영역 ============================================================================================ */
	
	/* IO - 프로젝트 계획 메뉴 */
	@GetMapping("/IO/planView")
	public String ioPlanView(Model model, @RequestParam(value="menuId", defaultValue="5") int menuId) {
		
		List<AdminDto> level1List = AdminIORepository.selectLevel1(1);
		List<AdminDto> menuList = AdminIORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminIORepository.selectDocument(1,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/IO/planView";
	}
	
	/* IO - 프로젝트 계획 등록 */
	@RequestMapping("/IO/planView/regist")
	public String ioPlanViewRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="5") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_IO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminIORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/IO/planView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 계획 수정 */
	@RequestMapping("/IO/planView/modify")
	public String ioPlanViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="5") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		AdminIORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/IO/planView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 계획 삭제 */
	@RequestMapping("/IO/planView/delete")
	public String ioPlanViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="5") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.deleteData(docId);
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		return "redirect:/admin/IO/planView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 수행 메뉴 */
	@GetMapping("/IO/executeView")
	public String ioExecuteView(Model model, @RequestParam(value="menuId", defaultValue="10") int menuId) {
		
		List<AdminDto> level1List = AdminIORepository.selectLevel1(2);
		List<AdminDto> menuList = AdminIORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminIORepository.selectDocument(2,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/IO/executeView";
	}
	
	/* IO - 프로젝트 수행 등록 */
	@RequestMapping("/IO/executeView/regist")
	public String ioExecuteViewRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="10") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_IO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminIORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/IO/executeView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 수행 수정 */
	@RequestMapping("/IO/executeView/modify")
	public String ioExecuteViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="10") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		AdminIORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/IO/executeView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 수행 삭제 */
	@RequestMapping("/IO/executeView/delete")
	public String ioExecuteViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="10") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.deleteData(docId);
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		return "redirect:/admin/IO/executeView?menuId="+modMenuId;
	}

	/* IO - 프로젝트 운영 메뉴 */
	@GetMapping("/IO/manageView")
	public String ioManageView(Model model, @RequestParam(value="menuId", defaultValue="16") int menuId) {
		
		List<AdminDto> level1List = AdminIORepository.selectLevel1(3);
		List<AdminDto> menuList = AdminIORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminIORepository.selectDocument(3,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/IO/manageView";
	}
	
	/* IO - 프로젝트 운영 등록 */
	@RequestMapping("/IO/manageView/regist")
	public String ioManageViewRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="16") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_IO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminIORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/IO/manageView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 운영 수정 */
	@RequestMapping("/IO/manageView/modify")
	public String ioManageViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="16") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		AdminIORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/IO/manageView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 운영 삭제 */
	@RequestMapping("/IO/manageView/delete")
	public String ioManageViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="16") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.deleteData(docId);
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		return "redirect:/admin/IO/manageView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 유지보수 메뉴 */
	@GetMapping("/IO/maintView")
	public String ioMaintView(Model model, @RequestParam(value="menuId", defaultValue="17") int menuId) {
		
		List<AdminDto> level1List = AdminIORepository.selectLevel1(4);
		List<AdminDto> menuList = AdminIORepository.selectMenu(menuId);
		List<AdminDto> documentList = AdminIORepository.selectDocument(4,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "admin/IO/maintView";
	}
	
	/* IO - 프로젝트 유지보수 등록 */
	@RequestMapping("/IO/maintView/regist")
	public String ioMaintViewwRegist(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="17") int modMenuId) {
		int contentId = Integer.parseInt(request.getParameter("contentId"));
		int docType = Integer.parseInt(request.getParameter("docType"));
		String docName = request.getParameter("docName");
		String downLink = request.getParameter("downLink");
		String menuName1 = request.getParameter("regMenuName1");
		String menuName2 = request.getParameter("regMenuName2");
		String menuName3 = request.getParameter("regMenuName3");
		int registDocId = jdbcTemplate.queryForObject("select max(doc_id)+1 from TBL_IO_DOCUMENT",Integer.class);
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,registDocId,"등록",ip);
		AdminIORepository.registData(contentId, docName, docType, downLink);
		return "redirect:/admin/IO/maintView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 유지보수 수정 */
	@RequestMapping("/IO/maintView/modify")
	public String ioMaintViewModify(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="17") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String docName = request.getParameter("docName2");
		String downLink = request.getParameter("downLink2");
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"수정",ip);
		AdminIORepository.modifyData(docId, docName, downLink);
		return "redirect:/admin/IO/maintView?menuId="+modMenuId;
	}
	
	/* IO - 프로젝트 유지보수 삭제 */
	@RequestMapping("/IO/maintView/delete")
	public String ioMaintViewDelete(Model model, HttpServletRequest request, @RequestParam(value="modMenuId", defaultValue="17") int modMenuId) {
		int docId = Integer.parseInt(request.getParameter("docId"));
		String menuName1 = request.getParameter("modMenuName1");
		String menuName2 = request.getParameter("modMenuName2");
		String menuName3 = request.getParameter("modMenuName3");
		
		if(ControllerHelper.getRequest() != null){
			HttpServletRequest rq = ControllerHelper.getRequest();
			ip = rq.getRemoteAddr();
		}
		
		AdminIORepository.deleteData(docId);
		AdminIORepository.insertHistory(menuName1,menuName2,menuName3,docId,"삭제",ip);
		return "redirect:/admin/IO/maintView?menuId="+modMenuId;
	}
}
