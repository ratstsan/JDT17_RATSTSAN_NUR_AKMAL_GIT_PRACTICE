package com.jdt17.oauth.service.service;

import com.jdt17.oauth.service.data.request.OauthLoginRequest;
import com.jdt17.oauth.service.data.response.module.OauthLoginResponse;

public interface LoginService {
    // Interface hanya berisi deklarasi method (kontrak), tanpa body/isi.
    OauthLoginResponse login(OauthLoginRequest loginRequest, String remoteIP);
}
