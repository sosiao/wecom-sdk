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

package cn.felord.api.enterprise;

import cn.felord.WeComException;
import cn.felord.domain.GenericResponse;
import cn.felord.domain.contactbook.user.BatchUserIdConvertResponse;
import cn.felord.domain.contactbook.user.ConvertExternalUserIdRequest;
import cn.felord.domain.contactbook.user.ConvertGroupExternalUserIdRequest;
import cn.felord.domain.contactbook.user.ConvertTmpUserRequest;
import cn.felord.domain.contactbook.user.ExternalUserIdPair;
import cn.felord.domain.contactbook.user.TmpUser;
import cn.felord.domain.contactbook.user.UserIdConvertRequest;
import cn.felord.domain.contactbook.user.UserIdConvertResponse;
import cn.felord.domain.contactbook.user.UserIds;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 账号ID
 *
 * @author Hoipang
 * @since 1.3.5
 */
public interface AccountIdApi {

    /**
     * 自建应用与第三方应用的对接
     *
     * @param request the request
     * @return the user id convert response
     * @throws WeComException the weComException
     */
    @POST("batch/openuserid_to_userid")
    UserIdConvertResponse batchOpenUserIdToUserId(@Body UserIdConvertRequest request) throws WeComException;

    /**
     * tmp_external_userid的转换
     *
     * @param request the request
     * @return the user id convert response
     * @throws WeComException the weComException
     */
    @POST("idconvert/convert_tmp_external_userid")
    GenericResponse<List<TmpUser>> batchOpenUserIdToUserId(@Body ConvertTmpUserRequest request) throws WeComException;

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
    BatchUserIdConvertResponse batchConvertUserId2OpenUserId(@Body UserIds userIdList) throws WeComException;

    /**
     * 将企业主体下客户的external_userid转换为服务商主体下客户的external_userid。
     *
     * @param convertExternalUserIdRequest convert external user id request
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("externalcontact/get_new_external_userid")
    GenericResponse<List<ExternalUserIdPair>> convertExternalUserId(@Body ConvertExternalUserIdRequest convertExternalUserIdRequest) throws WeComException;

    /**
     * 将企业主体下客户群成员的external_userid转换为服务商主体下客户群成员的external_userid。
     *
     * @param convertGroupExternalUserIdRequest convert group external user id request
     * @return WeComResponse we com response
     * @throws WeComException the weComException
     */
    @POST("externalcontact/groupchat/get_new_external_userid")
    GenericResponse<List<ExternalUserIdPair>> convertGroupExternalUserId(@Body ConvertGroupExternalUserIdRequest convertGroupExternalUserIdRequest) throws WeComException;
}
