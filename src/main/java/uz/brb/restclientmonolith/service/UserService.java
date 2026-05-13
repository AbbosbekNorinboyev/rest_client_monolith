package uz.brb.restclientmonolith.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import uz.brb.restclientmonolith.dto.UserDto;

@Service
@RequiredArgsConstructor
public class UserService {

    private final RestClient restClient;

    public UserDto getUser(Long id) {

        return restClient.get()
                .uri("https://jsonplaceholder.typicode.com/users/" + id)
                .retrieve()
                .body(UserDto.class);
    }
}