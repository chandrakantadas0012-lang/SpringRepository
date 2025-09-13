package com.nt.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.service.ActorNotFoundException;
import com.nt.service.IActorMgmtService;
import com.nt.vo.ActorVO;

import jakarta.servlet.http.HttpSession;

@Controller
public class ActorOperationsController {
	
	@Autowired
	private IActorMgmtService actorService;
	
	@GetMapping("/")
	public String showHomePage() {
		return "welcome";
	}
	
	@GetMapping("/report")
	public String showReport(Map<String, Object> map) {
		System.out.println("ActorOperationsController.showReport()");
		List<ActorVO> list=actorService.showAllActors();
		map.put("listVO", list);
		map.put("sysDate", new Date());
		map.put("avg", 0.45);
		return "show_report";
	}
	
	@GetMapping("/register")
	public String showAddActorFormPage(@ModelAttribute("actor")ActorVO vo) {
		System.out.println("ActorOperationsController.showAddActorFormPage()");
		return "register_actor_form";
	}
	
	/*
	 * @PostMapping("/register") public String registerActor(Map<String, Object>
	 * map,
	 * 
	 * @ModelAttribute("actor")ActorVO vo) { String
	 * msg=actorService.registerActor(vo); map.put("resultMsg", msg); return
	 * "redirect:report"; }
	 */
	
	@PostMapping("/register")
	public String registerActor(HttpSession ses,
								@ModelAttribute("actor")ActorVO vo) {
		String msg=actorService.registerActor(vo);
		ses.setAttribute("resultMsg", msg);
		return "redirect:report";
	}
	
	@GetMapping("/edit")
	public String showEditActorFormPage(@RequestParam("no")int id,
										@ModelAttribute("actor")ActorVO vo) {
		ActorVO vo1=actorService.showActorById(id);
		BeanUtils.copyProperties(vo1, vo);
		return "edit_actor_form";
		
	}
	
	@PostMapping("/edit")
	public String editActor(@ModelAttribute("actor")ActorVO vo,RedirectAttributes attrs) {
		 String msg=actorService.updateActor(vo);
		 attrs.addFlashAttribute("resultMsg",msg);
		 return "redirect:report";
	}
	
	@GetMapping("/remove")
	public String removeActorById(@RequestParam("no")int id,RedirectAttributes attrs) {
		try {
			String msg=actorService.deleteActor(id);
			attrs.addFlashAttribute("resultMsg", msg);
			return "redirect:report";
		} catch (ActorNotFoundException e) {
			attrs.addFlashAttribute("resultMsg",e.getMessage());
			return "redirect:report";
		}
	}
	
	@GetMapping("/page_report")
	public String showReport(@PageableDefault(page=0,size = 3,sort = "aname",direction = Direction.ASC)Pageable pageable,Map<String, Object> map) {
		System.out.println("ActorOperationsController.showReport()");
		Page<ActorVO> pageVO=actorService.showAllActorByPagination(pageable);
		map.put("pageData", pageVO);
		return "show_report_pagination";
	}
}
