package com.duong.autumn.controller;

import com.duong.autumn.dto.request.RegisterDeviceTokenRequest;
import com.duong.autumn.dto.request.UnregisterDeviceTokenRequest;
import com.duong.autumn.security.CustomUserDetails;
import com.duong.autumn.service.DeviceTokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/devices")
@RequiredArgsConstructor
public class DeviceTokenController {

    private final DeviceTokenService deviceTokenService;

    // Gọi ngay sau khi Login thành công và app lấy được Expo Push Token
    @PostMapping("/token")
    public ResponseEntity<?> registerToken(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody RegisterDeviceTokenRequest request
    ) {
        deviceTokenService.registerToken(userDetails.getUser(), request);
        return ResponseEntity.ok(Map.of("message", "Đã đăng ký thiết bị nhận thông báo."));
    }

    // Hủy nhận thông báo cho một thiết bị khi tài khoản vẫn đang đăng nhập.
    @PostMapping("/token/unregister")
    public ResponseEntity<?> unregisterToken(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody UnregisterDeviceTokenRequest request
    ) {
        deviceTokenService.unregisterToken(userDetails.getId(), request.token());
        return ResponseEntity.ok(Map.of("message", "Đã hủy đăng ký thông báo cho thiết bị."));
    }

    @DeleteMapping("/tokens/me")
    public ResponseEntity<?> unregisterAllMyTokens(@AuthenticationPrincipal CustomUserDetails userDetails) {
        deviceTokenService.unregisterAllMyTokens(userDetails.getId());
        return ResponseEntity.ok(Map.of("message", "Đã hủy toàn bộ thiết bị nhận thông báo."));
    }
}
