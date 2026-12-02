package com.mypro.githubfinder;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/getPro")
public class GitController {

    @Autowired
    private GitService service;
    @GetMapping  ("/{username}")
    public GitRes getPro(@PathVariable String username){
        return service.getPro(username);
    }

}
