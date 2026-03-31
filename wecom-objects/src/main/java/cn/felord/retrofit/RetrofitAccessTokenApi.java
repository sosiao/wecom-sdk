/*
 * Copyright (c) 2025. felord.cn
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *       https://www.apache.org/licenses/LICENSE-2.0
 * Website:
 *       https://felord.cn
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package cn.felord.retrofit;

import cn.felord.ProviderCredentials;
import cn.felord.SuiteCredentials;
import cn.felord.domain.authentication.AccessTokenResponse;
import cn.felord.domain.authentication.ProviderTokenResponse;
import cn.felord.domain.authentication.SuiteTokenResponse;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * The interface Retrofit access token api.
 *
 * @author dax
 * @since 2024/5/23 8:58
 */
interface RetrofitAccessTokenApi {

    /**
     * Gets token response.
     *
     * @param userAgent  the user agent
     * @param corpId     the corp id
     * @param corpSecret the corp secret
     * @return the token response
     */
    @GET("gettoken")
    AccessTokenResponse getAccessTokenResponse(@Header("User-Agent") String userAgent, @Query("corpid") String corpId, @Query("corpsecret") String corpSecret);

    /**
     * Gets provider token response.
     *
     * @param providerCredentials providerDetail
     * @return the token response
     */
    @POST("service/get_provider_token")
    ProviderTokenResponse getProviderTokenResponse(@Body ProviderCredentials providerCredentials);

    /**
     * Gets suite token response.
     *
     * @param suiteCredentials suiteDetail
     * @return the token response
     */
    @POST("service/get_suite_token")
    SuiteTokenResponse getSuiteTokenResponse(@Body SuiteCredentials suiteCredentials);
}
