package com.example.animals.feign;

import com.example.animals.dto.AnimalResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name = "cheba", url = "https://extinct-api.herokuapp.com/api/v1")
public interface AnimalClient {
    @RequestMapping(method = RequestMethod.GET, value = "/animal/")
    AnimalResponseDto getAnimalApiResponse();
}
