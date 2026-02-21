package org.lessons.java.springlamiapizzeriacrud.controller;

import jakarta.validation.Valid;
import org.lessons.java.springlamiapizzeriacrud.model.SpecialOffer;
import org.lessons.java.springlamiapizzeriacrud.repository.OfferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/offer")
public class OfferController {

    @Autowired
    private OfferRepository offerRepository;

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("specialOffer") SpecialOffer offerForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "special-offer/create-or-edit";
        }
        offerRepository.save(offerForm);
        Integer idPizza = offerForm.getPizza().getId();
        return "redirect:/pizza/" + idPizza;
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("specialOffer", offerRepository.findById(id).get());
        model.addAttribute("edit", true);
        return "special-offer/create-or-edit";
    }

    @PostMapping("/{id}/edit")
    public String update(@Valid @ModelAttribute("specialOffer") SpecialOffer offerForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("edit", true);
            return "special-offer/create-or-edit";
        }

        offerRepository.save(offerForm);
        Integer idPizza = offerForm.getPizza().getId();
        return "redirect:/pizza/" + idPizza;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, Model model) {
        SpecialOffer offer = offerRepository.findById(id).get();
        Integer idPizza = offer.getPizza().getId();

        offerRepository.delete(offer);
        return "redirect:/pizza/" + idPizza;
    }

    @GetMapping("/{id}")
    public String showOffer(@PathVariable Integer id, Model model) {
        SpecialOffer specialOffer = offerRepository.findById(id).get();
        model.addAttribute("offerDetail", specialOffer);
        return "special-offer/show";
    }
}
