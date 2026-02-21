package org.lessons.java.springlamiapizzeriacrud.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "special_offer")
public class SpecialOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Il nome dell'offerta non può essere vuoto")
    @Column(name = "title_offer")
    private String title;

    @NotNull(message = "Inserire inizio offerta")
    @PastOrPresent
    @Column(name = "start_offer", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startOffer;

    @NotNull(message = "Inserire la fine dell'offerta")
    @Column(name = "end_offer", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endOffer;

    @ManyToOne
    @JoinColumn(name = "pizza_id", nullable = false)
    private Pizza pizza;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartOffer() {
        return startOffer;
    }

    public void setStartOffer(LocalDate startOffer) {
        this.startOffer = startOffer;
    }

    public LocalDate getEndOffer() {
        return endOffer;
    }

    public void setEndOffer(LocalDate endOffer) {
        this.endOffer = endOffer;
    }

    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }
}
