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

package cn.felord.reactive.sdk.basic.account.id.provider;

import cn.felord.WeComException;
import cn.felord.domain.GenericResponse;
import cn.felord.domain.corpgroup.CorpId;
import io.reactivex.rxjava3.core.Single;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 服务商账号ID
 *
 * @author Hoipang
 * @since 1.3.5
 */
public interface AccountIdProviderApi {

    /**
     * 用于将企业主体的明文corpid转换为服务商主体的密文corpid
     * <p>
     * 目前仅支持以下场景调用:
     * - 第三方服务商，转换已授权企业的corpid
     * - 第三方服务商，转换待迁移的自建应用的企业corpid
     *
     * @param corpId the corp id
     * @return the encrypt corp id
     */
    @POST("service/corpid_to_opencorpid")
    Single<GenericResponse<String>> getCryptoCorpId(@Body CorpId corpId) throws WeComException;

}
