package com.ito.mobile.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import com.ito.mobile.Dto.MobileAORepository;
import com.ito.mobile.Dto.MobileDto;
import com.ito.mobile.Dto.MobileIORepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/mobile")
public class MobileWebController {
    @Autowired
    MobileAORepository MobileAORepository;
    @Autowired
    MobileIORepository MobileIORepository;

    private static Logger logger = LoggerFactory.getLogger(MobileWebController.class);
    /* 프로젝트 계획 메뉴 */
    @GetMapping("/main")
    public String main(Model model, @RequestParam(value="menuType", defaultValue="AO") String menuType) {
        List<MobileDto> level0List = MobileAORepository.selectLevel0(); // 대분류 조회
        List<MobileDto> level1List = MobileAORepository.selectLevel1();

        model.addAttribute("level0List", level0List);
        model.addAttribute("level1List", level1List);
        model.addAttribute("menuType", menuType);


        return "mobile/main";
    }

    @GetMapping("/chat")
    public String chat(Model model) {


        return "mobile/chat";
    }

    @GetMapping("/sideMenu")
    public String sideMenu(Model model, @RequestParam(value="menuType", defaultValue="AO") String menuType) {
        List<MobileDto> level0List = new ArrayList<>();
        List<MobileDto> level1List = new ArrayList<>();

        if("AO".equals(menuType)) {
            level0List = MobileAORepository.selectLevel0(); // 대분류 조회
            level1List = MobileAORepository.selectLevel1();
        }else{
            level0List = MobileIORepository.selectLevel0(); // 대분류 조회
            level1List = MobileIORepository.selectLevel1();
        }

        model.addAttribute("level0List", level0List);
        model.addAttribute("level1List", level1List);
        model.addAttribute("menuType", menuType);
        return "mobile/sideMenu";
    }

    @GetMapping("/header")
    public String header(Model model, @RequestParam(value="menuType", defaultValue="AO") String menuType,  @RequestParam(value="menuPath") String menuPath, @RequestParam(value="menuId", defaultValue="10") int menuId) {
        List<MobileDto> level0List = new ArrayList<>();
        List<MobileDto> level1List = new ArrayList<>();
        if("detail".equals(menuPath) && "AO".equals(menuType)) {
            level1List = MobileAORepository.selectMenu(menuId);
        }else if("detail".equals(menuPath) && "IO".equals(menuType)) {
            level1List = MobileIORepository.selectMenu(menuId);
        }else if("roadmap".equals(menuPath) && "AO".equals(menuType)) {
            level0List = MobileIORepository.selectLevel0(); // 대분류 조회
        }else if("roadmap".equals(menuPath) && "IO".equals(menuType)) {
            level0List = MobileAORepository.selectLevel0(); // 대분류 조회
        }
        model.addAttribute("level0List", level0List);
        model.addAttribute("level1List", level1List);
        model.addAttribute("menuType", menuType);
        model.addAttribute("menuPath", menuPath);
        return "mobile/header";
    }
    /* 프로젝트 수행 메뉴 */
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam(value="menuType", defaultValue="AO") String menuType, @RequestParam(value="parentId", defaultValue="1") int parentId, @RequestParam(value="menuId", defaultValue="10") int menuId) {

        List<MobileDto> level1List = new ArrayList<>();
        List<MobileDto> menuList = new ArrayList<>();
        List<MobileDto> documentList = new ArrayList<>();


        if("AO".equals(menuType)) {
            level1List = MobileAORepository.selectLevel1(menuId);
            menuList = MobileAORepository.selectMenu(menuId);
            documentList = MobileAORepository.selectDocument();
        }else{
            level1List = MobileIORepository.selectLevel1(menuId);
            menuList = MobileIORepository.selectMenu(menuId);
            documentList = MobileIORepository.selectDocument();
        }

        model.addAttribute("level1List", level1List);
        model.addAttribute("menuList", menuList);
        model.addAttribute("documentList", documentList);
        model.addAttribute("menuId", menuId);
        model.addAttribute("parentId", parentId);
        model.addAttribute("menuType", menuType);
        return "mobile/detail";
    }


    /* 프로젝트 AO 로드맵 */
    @GetMapping("/roadmap")
    public String roadmap(Model model, @RequestParam(value="menuType", defaultValue="AO") String menuType) {
        List<MobileDto> level0List = new ArrayList<>();
        List<MobileDto> level1List = new ArrayList<>();
        List<MobileDto> menuList = new ArrayList<>();
        List<MobileDto> documentList = new ArrayList<>();
        if("AO".equals(menuType)) {
            level0List = MobileAORepository.selectLevel0(); // 대분류 조회
            level1List = MobileAORepository.selectLevel1(); // 중분류 조회
            menuList = MobileAORepository.selectMenu(); // 소분류 조회
            documentList = MobileAORepository.selectDocument();
        }else{
            level0List = MobileIORepository.selectLevel0(); // 대분류 조회
            level1List = MobileIORepository.selectLevel1(); // 중분류 조회
            menuList = MobileIORepository.selectMenu(); // 소분류 조회
            documentList = MobileIORepository.selectDocument();
        }
        //model.addAttribute("menuId", menuId);
        model.addAttribute("level0List", level0List);
        model.addAttribute("level1List", level1List);
        model.addAttribute("menuList", menuList);
        model.addAttribute("documentList", documentList);
        model.addAttribute("menuType", menuType);
        return "mobile/roadmap";
    }

}
