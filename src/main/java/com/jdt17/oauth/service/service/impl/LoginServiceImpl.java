package com.jdt17.oauth.service.service.impl;

import com.jdt17.oauth.service.service.LoginService;
import com.jdt17.oauth.service.data.request.OauthLoginRequest;
import com.jdt17.oauth.service.data.response.module.OauthLoginResponse;
import com.jdt17.oauth.service.service.utility.OauthJWTUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final OauthJWTUtility oauthJWTUtility;

    @Override
    public OauthLoginResponse login(OauthLoginRequest loginRequest, String remoteIP) {
        // Tulis logika validasi user dan password di sini...

        OauthLoginResponse response = new OauthLoginResponse();
        // Contoh memanggil utility token generator yang sudah Anda miliki:
        // String token = oauthJWTUtility.generateOAUTHToken(userDTO, 3600, remoteIP);
        // response.setAuthToken(token);

        return response;
    }
}