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

package cn.felord.reactive.api;

import cn.felord.AgentDetails;
import cn.felord.WeComTokenCacheable;
import cn.felord.reactive.api.provider.AccountIdApi;
import cn.felord.retrofit.ProviderTokenApi;
import okhttp3.ConnectionPool;
import okhttp3.logging.HttpLoggingInterceptor;

/**
 * 服务商代开发API
 *
 * @author Hoipang
 * @since 1.3.5
 */
public class WorkWeChatProviderApi extends WorkWeChatApi {

    /**
     * Instantiates a new Work we chat api.
     *
     * @param weComTokenCacheable the we com token cacheable
     */
    public WorkWeChatProviderApi(WeComTokenCacheable weComTokenCacheable) {
        super(weComTokenCacheable);
    }

    /**
     * 推荐生产使用
     *
     * @param weComTokenCacheable the we com token cacheable
     * @param connectionPool      the connection pool
     */
    public WorkWeChatProviderApi(WeComTokenCacheable weComTokenCacheable, ConnectionPool connectionPool) {
        super(weComTokenCacheable, connectionPool);
    }

    /**
     * Instantiates a new Work we chat api.
     *
     * @param weComTokenCacheable the we com token cacheable
     * @param level               the level
     */
    public WorkWeChatProviderApi(WeComTokenCacheable weComTokenCacheable, HttpLoggingInterceptor.Level level) {
        super(weComTokenCacheable, level);
    }

    /**
     * 开发使用，输出log
     *
     * @param weComTokenCacheable the we com token cacheable
     * @param connectionPool      the connection pool
     * @param level               the level
     */
    public WorkWeChatProviderApi(WeComTokenCacheable weComTokenCacheable, ConnectionPool connectionPool, HttpLoggingInterceptor.Level level) {
        super(weComTokenCacheable, connectionPool, level);
    }

    /**
     * 账号ID
     *
     * @param agentDetails the agentDetails
     * @return the account id
     */
    public AccountIdApi accountIdApi(AgentDetails agentDetails) {
        ProviderTokenApi tokenApi = new ProviderTokenApi(weComTokenCacheable, agentDetails);
        return WorkWeChatApiClient.init(tokenApi, connectionPool, level)
                .retrofit()
                .create(AccountIdApi.class);
    }

}
