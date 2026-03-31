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

package cn.felord.reactive.api.suite.authorization;

import cn.felord.domain.contactbook.permission.AuthCode;
import cn.felord.domain.contactbook.permission.PermanentCodeResponse;
import io.reactivex.rxjava3.core.Single;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 通讯录权限
 *
 * @author Hoipang
 * @since 1.3.5
 */
public interface ContactsPermissionApi {

    /**
     * 获取永久授权码
     * <p>
     * 使用临时授权码换取授权方的永久授权码以及企业信息，临时授权码一次有效。
     *
     * @param authCode
     * @return
     */
    @POST("service/v2/get_permanent_code")
    Single<PermanentCodeResponse> getPermanentCode(@Body AuthCode authCode);
}
