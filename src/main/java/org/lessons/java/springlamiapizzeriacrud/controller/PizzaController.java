package org.lessons.java.springlamiapizzeriacrud.controller;

import jakarta.validation.Valid;
import org.lessons.java.springlamiapizzeriacrud.model.Pizza;
import org.lessons.java.springlamiapizzeriacrud.model.SpecialOffer;
import org.lessons.java.springlamiapizzeriacrud.repository.IngredientRepository;
import org.lessons.java.springlamiapizzeriacrud.repository.OfferRepository;
import org.lessons.java.springlamiapizzeriacrud.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pizza")
public class PizzaController {
    private final PizzaRepository pizzaRepository;
    private final OfferRepository offerRepository;
    private final IngredientRepository ingredientRepository;

    public PizzaController(PizzaRepository pizzaRepository, OfferRepository offerRepository, IngredientRepository ingredientRepository) {
        this.pizzaRepository = pizzaRepository;
        this.offerRepository = offerRepository;
        this.ingredientRepository = ingredientRepository;
    }

    @GetMapping
    public String index(Model model) {
        List<Pizza> pizzas = pizzaRepository.findAll();
        model.addAttribute("pizze", pizzas);
        return "pizzas/index";
    }

    @GetMapping("/{id}")
    public String pizzaShow(@PathVariable("id") Integer id, Model model) {
        Pizza pizza = pizzaRepository.findById(id).get();
        model.addAttribute("pizza", pizza);
        return "pizzas/show";
    }

    @GetMapping("/search")
    public String searchBar(@RequestParam(name = "search") String search, Model model) {
        List<Pizza> pizza = pizzaRepository.findByNameContaining(search);
        model.addAttribute("pizze", pizza);
        return "pizzas/index";
    }

    @GetMapping("/create")
    public String createPizza(Model model) {
        model.addAttribute("pizza", new Pizza());
        model.addAttribute("ingredients", ingredientRepository.findAll());
        return "pizzas/create-or-edit";
    }

    @PostMapping("/create")
    public String storePizza(@Valid @ModelAttribute("pizza") Pizza pizzaForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("ingredients", ingredientRepository.findAll());
            return "pizzas/create-or-edit";
        }
        pizzaRepository.save(pizzaForm);
        return "redirect:/pizza";
    }

    @GetMapping("/edit/{id}")
    public String editPizza(@PathVariable Integer id, Model model) {
        model.addAttribute("pizza", pizzaRepository.findById(id).get());
        model.addAttribute("edit", true);
        model.addAttribute("ingredients", ingredientRepository.findAll());
        return "pizzas/create-or-edit";
    }

    @PostMapping("/edit/{id}")
    public String updatePizza(@PathVariable Integer id, @Valid @ModelAttribute("pizza") Pizza pizzaForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("edit", true);
            model.addAttribute("ingredients", ingredientRepository.findAll());
            return "pizzas/create-or-edit";
        }

        pizzaRepository.save(pizzaForm);
        return "redirect:/pizza";
    }

    @PostMapping("/delete/{id}")
    public String deletePizza(@PathVariable Integer id) {
        Pizza pizza = pizzaRepository.findById(id).get();
        for (SpecialOffer offer : pizza.getSpecialOffers()) {
            offerRepository.delete(offer);
        }
        pizzaRepository.deleteById(id);
        return "redirect:/pizza";
    }

    @GetMapping("/{id}/offer")
    public String offer(@PathVariable Integer id, Model model) {
        SpecialOffer specialOffer = new SpecialOffer();
        specialOffer.setPizza(pizzaRepository.findById(id).get());

        model.addAttribute("specialOffer", specialOffer);
        return "special-offer/create-or-edit";
    }
}
