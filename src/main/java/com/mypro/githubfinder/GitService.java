package com.mypro.githubfinder;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GitService {



    @Autowired
    private RestClient restClient;
    public GitRes getPro(String username) {

        GitRes response=restClient.get().uri("/{username}", username).retrieve().body(GitRes.class);

        return response;
    }
}
