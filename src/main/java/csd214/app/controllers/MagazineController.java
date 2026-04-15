package csd214.app.controllers;

import csd214.app.entities.MagazineEntity;
import csd214.app.repositories.MagazineRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/magazines")
public class MagazineController {

    private final MagazineRepository magazineRepository;

    public MagazineController(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    @GetMapping
    public String listMagazines(Model model) {
        model.addAttribute("magazines", magazineRepository.findAll());
        return "magazine-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("magazine", new MagazineEntity());
        return "magazine-form";
    }

    @PostMapping("/save")
    public String saveMagazine(@ModelAttribute("magazine") MagazineEntity magazine) {
        // MagazineEntity doesn't have setName() - it uses getTitle()/setTitle()
        magazineRepository.save(magazine);
        return "redirect:/magazines";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        MagazineEntity magazine = magazineRepository.findById(id).orElse(null);
        if (magazine != null) {
            model.addAttribute("magazine", magazine);
            return "magazine-form";
        }
        return "redirect:/magazines";
    }

    @GetMapping("/delete/{id}")
    public String deleteMagazine(@PathVariable("id") Long id) {
        magazineRepository.deleteById(id);
        return "redirect:/magazines";
    }
}