package br.com.hrcsystems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.hrcsystems.bean.TemplateBean;
import br.com.hrcsystems.service.TemplateService;

@Controller
@RequestMapping("/template")
public class TemplateController {

    @Autowired
    TemplateService templateService;

    @GetMapping
    public List<TemplateBean> findAll() {
        System.out.println("findAll" + " | " + this.getClass().getSimpleName() + " | " + this.getClass());
        List<TemplateBean> list = templateService.findAll();
        return list;
    }

    @GetMapping("/cad_template")
    public String showCadastroTemplate(Model model) {
        List<TemplateBean> templates = templateService.findAll(); // Recupera os templates
        model.addAttribute("templates", templates); // Passa os templates para o modelo
        model.addAttribute("pageTitle", "HRC - Template"); // Título da página
        System.out.println(">> tela cad_template");
        return "cad_template"; // Nome do arquivo .html que será renderizado com Thymeleaf
    }
}
