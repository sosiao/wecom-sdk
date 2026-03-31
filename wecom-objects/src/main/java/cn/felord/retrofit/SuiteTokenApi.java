/*
 * Copyright (C) 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package cn.felord.retrofit;

import cn.felord.AgentDetails;
import cn.felord.SuiteCredentials;
import cn.felord.WeComException;
import cn.felord.WeComTokenCacheable;
import cn.felord.domain.authentication.SuiteTokenResponse;

/**
 * 第三方应用 access_token
 *
 * @author Hoipang
 * @since 1.3.5
 */

public class SuiteTokenApi implements TokenApi {
    private static final RetrofitAccessTokenApi TOKEN_API = WorkWechatRetrofitFactory.RETROFIT_.create(RetrofitAccessTokenApi.class);
    private final WeComTokenCacheable wecomCacheable;
    private final SuiteCredentials suiteCredentials;

    /**
     * Instantiates a new Token api.
     *
     * @param wecomCacheable   the wecom cacheable
     * @param suiteCredentials the suite credentials
     */
    public SuiteTokenApi(WeComTokenCacheable wecomCacheable, SuiteCredentials suiteCredentials) {
        this.wecomCacheable = wecomCacheable;
        this.suiteCredentials = suiteCredentials;
    }

    @Override
    public final String getToken() {
        String corpId = suiteCredentials.getCorpId();
        final String suiteCacheKey = suiteCredentials.getSuiteCacheOperator().apply(suiteCredentials.getSuiteId());
        String tokenCache = wecomCacheable.getAccessToken(corpId, suiteCacheKey);
        if (tokenCache == null) {
            synchronized (this) {
                tokenCache = wecomCacheable.getAccessToken(corpId, suiteCacheKey);
                if (tokenCache == null) {
                    SuiteTokenResponse tokenResponse = TOKEN_API.getSuiteTokenResponse(suiteCredentials);
                    if (tokenResponse == null || tokenResponse.isError()) {
                        String errorMsg = tokenResponse == null ? "token response is null" : tokenResponse.getErrmsg();
                        throw new WeComException("failed to obtain suite access token,reason: " + errorMsg);
                    }
                    tokenCache = wecomCacheable.putAccessToken(corpId, suiteCacheKey, tokenResponse.getSuiteAccessToken());
                }
            }
        }
        return tokenCache;
    }

    @Override
    public void clearToken() {
        final String suiteCacheKey = suiteCredentials.getSuiteCacheOperator().apply(suiteCredentials.getSuiteId());
        wecomCacheable.clearAccessToken(suiteCredentials.getCorpId(), suiteCacheKey);
    }

    @Override
    public WeComTokenCacheable getWecomCacheable() {
        return wecomCacheable;
    }

    @Override
    public AgentDetails getAgentDetails() {
        return null;
    }
}
