package com.galandnoah.prestavice.request;

import com.galandnoah.prestavice.auth.entity.User;
import com.galandnoah.prestavice.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;


@Component
@RequiredArgsConstructor
public class RequestMapper {
    private final UserRepository userRepository;

    public Request toEntity(CreateRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        return Request.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .service(request.getService())
                .city(request.getCity())
                .address(request.getAddress())
                .toCall(request.getToCall())
                .isActive(true)
                .user(user)
                .build();
    }

    public RequestResponse toResponse(Request request) {

        return RequestResponse.builder()
                .id(request.getId())
                .title(request.getTitle())
                .description(request.getDescription())
                .service(request.getService())
                .city(request.getCity())
                .address(request.getAddress())
                .toCall(request.getToCall())
                .isActive(request.getIsActive())
                .createdAt(request.getCreatedAt())
                .userId(request.getUser() != null ? request.getUser().getId() : null)
                .username(request.getUser() != null ? request.getUser().getFirstname() + " " + request.getUser().getLastname() : null)
                .build();
    }
}
