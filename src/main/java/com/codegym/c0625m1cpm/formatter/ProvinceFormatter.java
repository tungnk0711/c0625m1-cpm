package com.codegym.c0625m1cpm.formatter;

import com.codegym.c0625m1cpm.model.Province;
import com.codegym.c0625m1cpm.service.IProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Optional;

@Component
public class ProvinceFormatter implements Formatter<Province> {

    private final IProvinceService provinceService;

    @Autowired
    public ProvinceFormatter(IProvinceService provinceService) {
        this.provinceService = provinceService;
    }

    @Override
    public Province parse(String text, Locale locale) { // text = "5"
        Optional<Province> provinceOptional = provinceService.findById(Long.parseLong(text)); // provinceOptional = "Soc Trang"
        return provinceOptional.orElse(null);
    }

    @Override
    public String print(Province object, Locale locale) {
        return "[" + object.getId() + ", " +object.getName() + "]";
    }
}