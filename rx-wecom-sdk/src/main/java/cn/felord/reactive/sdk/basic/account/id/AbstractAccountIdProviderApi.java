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
import cn.felord.domain.callcenter.BatchConvertExternalUserId2PendingIdRequest;
import cn.felord.domain.callcenter.BatchConvertExternalUserId2PendingIdResponse;
import cn.felord.domain.callcenter.ConvertExternalTagIdRequest;
import cn.felord.domain.callcenter.ConvertExternalTagIdResponse;
import cn.felord.domain.callcenter.ConvertOpenKfidRequest;
import cn.felord.domain.callcenter.ConvertOpenKfidResponse;
import cn.felord.domain.callcenter.ConvertUnionidToExternalUserIdRequest;
import cn.felord.domain.callcenter.ConvertUnionidToExternalUserIdResponse;
import cn.felord.domain.contactbook.user.BatchUserIdConvertResponse;
import cn.felord.domain.contactbook.user.ConvertExternalUserIdRequest;
import cn.felord.domain.contactbook.user.ConvertGroupExternalUserIdRequest;
import cn.felord.domain.contactbook.user.ExternalUserIdPair;
import cn.felord.domain.contactbook.user.UserIds;
import io.reactivex.rxjava3.core.Single;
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
    Single<BatchUserIdConvertResponse> batchCryptoUserId(@Body UserIds userIdList) throws WeComException;

    /**
     * 将企业主体下客户的external_userid转换为服务商主体下客户的external_userid。
     *
     * @param convertExternalUserIdRequest convert external user id request
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("externalcontact/get_new_external_userid")
    Single<GenericResponse<List<ExternalUserIdPair>>> convert2NewExternalUserId(@Body ConvertExternalUserIdRequest convertExternalUserIdRequest) throws WeComException;

    /**
     * 将企业主体下客户群成员的external_userid转换为服务商主体下客户群成员的external_userid。
     *
     * @param convertGroupExternalUserIdRequest convert group external user id request
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("externalcontact/groupchat/get_new_external_userid")
    Single<GenericResponse<List<ExternalUserIdPair>>> convert2GroupNewExternalUserId(@Body ConvertGroupExternalUserIdRequest convertGroupExternalUserIdRequest) throws WeComException;

    /**
     * 当微信用户进入服务商的小程序或公众号时，服务商可通过此接口，将微信客户的unionid转为第三方主体的external_userid，
     * 若该微信用户尚未成为企业的客户，则返回pending_id。
     * 小程序或公众号的主体名称可以是企业的，也可以是服务商的。
     * <p>
     * 该接口有调用频率限制，当subject_type为0时，按企业作如下的限制：10万次/小时、48万次/天、750万次/月；（注意这里是所有服务商共用企业额度的）
     * 当subject_type为1时，按服务商作如下的限制：10万次/小时、48万次/天、750万次/月。
     *
     * @param convertUnionidToExternalUserIdRequest convert unionid to external userid
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("idconvert/unionid_to_external_userid")
    Single<GenericResponse<ConvertUnionidToExternalUserIdResponse>> convertUnionid2ExternalUserId(@Body ConvertUnionidToExternalUserIdRequest convertUnionidToExternalUserIdRequest) throws WeComException;

    /**
     * 当一个微信用户成为企业客户前已经使用过服务商服务（服务商曾通过unionid查询external_userid接口获取到pending_id）的场景。
     * 本接口获取到的pending_id可以维持unionid和external_userid的关联关系。
     * pending_id有效期为90天，超过有效期之后，将无法通过该接口将external_userid换取对应的pending_id。
     *
     * @param batchConvertExternalUserId2PendingIdRequest batch convert external userid to pending id
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("idconvert/batch/external_userid_to_pending_id")
    Single<GenericResponse<BatchConvertExternalUserId2PendingIdResponse>> batchConvertExternalUserId2PendingId(@Body BatchConvertExternalUserId2PendingIdRequest batchConvertExternalUserId2PendingIdRequest) throws WeComException;

    /**
     * 将企业主体下的客户标签ID(含标签组ID)转换成服务商主体下的客户标签ID
     *
     * @param convertExternalTagIdRequest external tagIds
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("idconvert/external_tagid")
    Single<GenericResponse<ConvertExternalTagIdResponse>> convert2ExternalTagId(@Body ConvertExternalTagIdRequest convertExternalTagIdRequest) throws WeComException;

    /**
     * 将企业主体下的微信客服ID转换成服务商主体下的微信客服ID
     *
     * @param convertOpenKfidRequest openKfids
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("idconvert/open_kfid")
    Single<GenericResponse<ConvertOpenKfidResponse>> convert2OpenKfId(@Body ConvertOpenKfidRequest convertOpenKfidRequest) throws WeComException;

}
