package com.example.RpgSystem;

import org.springframework.stereotype.Service;

@Service
public class playerService {
private final playerRepository playerRepository;

    public playerService(com.example.RpgSystem.playerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

//    public player addplayer(Long id,String username,String email){
//    if(username.equals(playerRepository.findByPlayerId(id))){
//        return ;
//    }
//}
}
