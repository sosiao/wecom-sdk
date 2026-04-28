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

package cn.felord.domain.callcenter;

import cn.felord.domain.WeComResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author Hoipang
 * @since 1.3.5
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BatchConvertExternalUserId2PendingIdResponse extends WeComResponse {

    private List<Result> result;

    @Getter
    @Setter
    public static class Result {

        /**
         * 该企业的外部联系人ID
         */
        private String externalUserid;

        /**
         * 该微信账号还未成为企业客户时，unionid_to_external_userid接口返回的临时外部联系人ID
         */
        private String pendingId;
    }
}
