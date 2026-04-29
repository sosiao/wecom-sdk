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
import cn.felord.SuiteCredentials;
import cn.felord.WeComTokenCacheable;
import cn.felord.reactive.api.provider.account.id.AccountIdApi;
import cn.felord.reactive.api.suite.authorization.ContactsPermissionApi;
import cn.felord.reactive.sdk.basic.account.id.provider.AccountIdProviderApi;
import cn.felord.retrofit.AccessTokenApi;
import cn.felord.retrofit.ProviderTokenApi;
import cn.felord.retrofit.SuiteTokenApi;
import okhttp3.ConnectionPool;
import okhttp3.logging.HttpLoggingInterceptor;

/**
 * 第三方应用开发API
 *
 * @author Hoipang
 * @since 1.3.5
 */
public class WeComSuiteApi extends WorkWeChatApi {

    /**
     * Instantiates a new Work we chat api.
     *
     * @param weComTokenCacheable the we com token cacheable
     */
    public WeComSuiteApi(WeComTokenCacheable weComTokenCacheable) {
        super(weComTokenCacheable);
    }

    /**
     * 推荐生产使用
     *
     * @param weComTokenCacheable the we com token cacheable
     * @param connectionPool      the connection pool
     */
    public WeComSuiteApi(WeComTokenCacheable weComTokenCacheable, ConnectionPool connectionPool) {
        super(weComTokenCacheable, connectionPool);
    }

    /**
     * Instantiates a new Work we chat api.
     *
     * @param weComTokenCacheable the we com token cacheable
     * @param level               the level
     */
    public WeComSuiteApi(WeComTokenCacheable weComTokenCacheable, HttpLoggingInterceptor.Level level) {
        super(weComTokenCacheable, level);
    }

    /**
     * 开发使用，输出log
     *
     * @param weComTokenCacheable the we com token cacheable
     * @param connectionPool      the connection pool
     * @param level               the level
     */
    public WeComSuiteApi(WeComTokenCacheable weComTokenCacheable, ConnectionPool connectionPool, HttpLoggingInterceptor.Level level) {
        super(weComTokenCacheable, connectionPool, level);
    }

    /**
     * 通讯录权限
     *
     * @param suiteCredentials the suiteCredentials
     * @return the urgent call api
     */
    public ContactsPermissionApi contactsPermissionApi(SuiteCredentials suiteCredentials) {
        SuiteTokenApi tokenApi = new SuiteTokenApi(weComTokenCacheable, suiteCredentials);
        return WorkWeChatApiClient.init(tokenApi, connectionPool, level).retrofit().create(ContactsPermissionApi.class);
    }

    /**
     * 账号ID
     *
     * @param agentDetails the agentDetails
     * @return the account id
     */
    public AccountIdProviderApi accountIdProviderApi(AgentDetails agentDetails) {
        ProviderTokenApi tokenApi = new ProviderTokenApi(weComTokenCacheable, agentDetails);
        return WorkWeChatApiClient.init(tokenApi, connectionPool, level).retrofit().create(AccountIdProviderApi.class);
    }

    /**
     * 账号ID
     *
     * @param agentDetails the agentDetails
     * @return the account id
     */
    public AccountIdApi accountIdApi(AgentDetails agentDetails) {
        AccessTokenApi tokenApi = new AccessTokenApi(weComTokenCacheable, agentDetails);
        return WorkWeChatApiClient.init(tokenApi, connectionPool, level).retrofit().create(AccountIdApi.class);
    }
}
