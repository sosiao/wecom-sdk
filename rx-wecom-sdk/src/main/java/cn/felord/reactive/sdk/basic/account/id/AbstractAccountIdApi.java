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

package cn.felord.reactive.sdk.basic.account.id;

import cn.felord.WeComException;
import cn.felord.domain.GenericResponse;
import cn.felord.domain.contactbook.user.ConvertTmpUserRequest;
import cn.felord.domain.contactbook.user.TmpUser;
import io.reactivex.rxjava3.core.Single;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 账号ID 抽象类
 *
 * @author Hoipang
 * @since 1.3.5
 */
public interface AbstractAccountIdApi {

    /**
     * 将应用获取的外部用户临时id（tmp_external_userid），转换为external_userid
     *
     * @param request the request
     * @return the user id convert response
     * @throws WeComException the weComException
     */
    @POST("idconvert/convert_tmp_external_userid")
    Single<GenericResponse<List<TmpUser>>> convert2ExternalUserId(@Body ConvertTmpUserRequest request) throws WeComException;

}
