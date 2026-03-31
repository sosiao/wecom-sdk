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
import cn.felord.ProviderCredentials;
import cn.felord.WeComException;
import cn.felord.WeComTokenCacheable;
import cn.felord.domain.authentication.ProviderTokenResponse;

/**
 * 服务商 access_token
 *
 * @author Hoipang
 * @since 1.3.5
 */
public class ProviderTokenApi extends AbstractTokenApi {
    private static final RetrofitAccessTokenApi TOKEN_API = WorkWechatRetrofitFactory.RETROFIT_.create(RetrofitAccessTokenApi.class);

    /**
     * Instantiates a new Access token api.
     *
     * @param wecomCacheable the wecom cacheable
     * @param agentDetails   the agent details
     */
    public ProviderTokenApi(WeComTokenCacheable wecomCacheable, AgentDetails agentDetails) {
        super(wecomCacheable, agentDetails);
    }


    @Override
    protected String doGetToken(AgentDetails agentDetails) {
        ProviderTokenResponse tokenResponse = TOKEN_API.getProviderTokenResponse(
                ProviderCredentials.of(agentDetails.getCorpId(), agentDetails.getSecret())
        );
        if (tokenResponse == null || tokenResponse.isError()) {
            String errorMsg = tokenResponse == null ? "token response is null" : tokenResponse.getErrmsg();
            throw new WeComException("failed to obtain provider access token,reason: " + errorMsg);
        }
        return tokenResponse.getProviderAccessToken();
    }
}
