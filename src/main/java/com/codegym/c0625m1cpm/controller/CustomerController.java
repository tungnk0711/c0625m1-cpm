package com.codegym.c0625m1cpm.controller;

import com.codegym.c0625m1cpm.model.Customer;
import com.codegym.c0625m1cpm.model.Province;
import com.codegym.c0625m1cpm.service.ICustomerService;
import com.codegym.c0625m1cpm.service.IProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private ICustomerService customerService;

    @Autowired
    private IProvinceService provinceService;

    @ModelAttribute("provinces")
    public Iterable<Province> listProvinces() {
        return provinceService.findAll();
    }

    @GetMapping
    public ModelAndView listCustomer() throws Exception {
        //List<Customer> customerList = customerService.findByLastName("Nguyen Cong");

        List<Customer> customerList = customerService.findByLastNameWithQuery("Phan Van");
        //Iterable<Customer> customerIterable = customerService.findAllWithException();
        ModelAndView modelAndView = new ModelAndView("/customer/list");
        Iterable<Customer> customers = customerService.findAll();
        modelAndView.addObject("customers", customers);
        return modelAndView;
    }

    @GetMapping("/create")
    public ModelAndView createForm() {
        ModelAndView modelAndView = new ModelAndView("/customer/create");
        modelAndView.addObject("customer", new Customer());
        return modelAndView;
    }

    @PostMapping("/create")
    public ModelAndView create(@Validated @ModelAttribute("customer") Customer customer, BindingResult bindingResult) {
        new Customer().validate(customer, bindingResult);
        if (bindingResult.hasFieldErrors()) {
            ModelAndView modelAndView = new ModelAndView("/customer/create");
            //modelAndView.addObject("customer", new Customer());
            return modelAndView;
        }
        customerService.save(customer);
        return new ModelAndView("/customer/list");
    }
}
