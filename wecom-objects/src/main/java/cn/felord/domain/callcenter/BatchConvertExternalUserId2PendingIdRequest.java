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

import lombok.Data;

/**
 * @author Hoipang
 * @since 1.3.5
 */
@Data
public class BatchConvertExternalUserId2PendingIdRequest {
    /**
     * 客户群id，如果有传入该参数，则只检查群主是否在可见范围，同时会忽略在该群以外的external_userid。
     * 如果不传入该参数，则只检查客户跟进人是否在可见范围内。
     */
    private final String chatId;
    /**
     * 该企业的外部联系人ID，最多可同时查询100个外部联系人
     */
    private final String externalUserid;
}
