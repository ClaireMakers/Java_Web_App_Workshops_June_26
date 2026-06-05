package com.makers.makersbnb_coach_support_code.controller;

import com.makers.makersbnb_coach_support_code.model.Planet;
import com.makers.makersbnb_coach_support_code.repository.PlanetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class PlanetsController {

    @Autowired
    PlanetRepository planetRepository;
    // tell Spring Boot this method handles the 'GET "/"' request
    @GetMapping("/")
    public ModelAndView planetsList() {
        return new ModelAndView("/PlanetsList");
    }

    @GetMapping("/mars")
    public ModelAndView getMarsInfo() {
        ModelAndView marsInfo = new ModelAndView("/MarsInfo");
        Planet mars = new Planet("The planet Mars is half the size of the Earth", "mars");

        marsInfo.addObject("marsDescription", mars.getDescription());
        marsInfo.addObject("mars", mars);
        return marsInfo;
    }

    @GetMapping("/venus")
    public ModelAndView getVenusInfo() {
        ModelAndView venusInfo = new ModelAndView("/VenusInfo");

//        Planet venus = new Planet("Venus is the hottest planet in our solar system", "Venus");
//        planetRepository.save(venus);

        Planet venus = planetRepository.findByName("Venus");
        System.out.println(venus.getName());

        venusInfo.addObject("venus", venus);
        return venusInfo;
    }
}
