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

package cn.felord.sdk.basic.account.id;

import cn.felord.WeComException;
import cn.felord.domain.GenericResponse;
import cn.felord.domain.callcenter.ConvertExternalTagIdRequest;
import cn.felord.domain.callcenter.ConvertExternalTagIdResponse;
import cn.felord.domain.callcenter.ConvertOpenKfidRequest;
import cn.felord.domain.callcenter.ConvertOpenKfidResponse;
import cn.felord.domain.contactbook.user.BatchUserIdConvertResponse;
import cn.felord.domain.contactbook.user.ConvertExternalUserIdRequest;
import cn.felord.domain.contactbook.user.ConvertGroupExternalUserIdRequest;
import cn.felord.domain.contactbook.user.ExternalUserIdPair;
import cn.felord.domain.contactbook.user.UserIds;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 服务商账号ID 抽象类
 *
 * @author Hoipang
 * @since 1.0
 */
public interface AbstractAccountIdProviderApi extends AbstractAccountIdApi {

    /**
     * 将企业主体下的明文userid转换为服务商主体下的密文userid。
     * <p>
     * 请确保传入userid的正确性，若出错的次数较多，会导致1天不可调用，（具体限制阈值由授权企业的员工规模决定）。
     *
     * @param userIdList the user id list
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("batch/userid_to_openuserid")
    BatchUserIdConvertResponse batchCryptoUserId(@Body UserIds userIdList) throws WeComException;

    /**
     * 将企业主体下客户的external_userid转换为服务商主体下客户的external_userid。
     *
     * @param convertExternalUserIdRequest convert external user id request
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("externalcontact/get_new_external_userid")
    GenericResponse<List<ExternalUserIdPair>> convert2NewExternalUserId(@Body ConvertExternalUserIdRequest convertExternalUserIdRequest) throws WeComException;

    /**
     * 将企业主体下客户群成员的external_userid转换为服务商主体下客户群成员的external_userid。
     *
     * @param convertGroupExternalUserIdRequest convert group external user id request
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("externalcontact/groupchat/get_new_external_userid")
    GenericResponse<List<ExternalUserIdPair>> convert2GroupNewExternalUserId(@Body ConvertGroupExternalUserIdRequest convertGroupExternalUserIdRequest) throws WeComException;

    /**
     * 将企业主体下的客户标签ID(含标签组ID)转换成服务商主体下的客户标签ID
     *
     * @param convertExternalTagIdRequest
     * @return
     * @throws WeComException
     */
    @POST("idconvert/external_tagid")
    GenericResponse<ConvertExternalTagIdResponse> convert2ExternalTagId(@Body ConvertExternalTagIdRequest convertExternalTagIdRequest) throws WeComException;

    /**
     * 将企业主体下的微信客服ID转换成服务商主体下的微信客服ID
     *
     * @param convertOpenKfidRequest
     * @return
     * @throws WeComException
     */
    @POST("idconvert/open_kfid")
    GenericResponse<ConvertOpenKfidResponse> convert2OpenKfId(@Body ConvertOpenKfidRequest convertOpenKfidRequest) throws WeComException;

}
