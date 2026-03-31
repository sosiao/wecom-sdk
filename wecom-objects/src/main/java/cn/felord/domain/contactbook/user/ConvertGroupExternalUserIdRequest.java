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

package cn.felord.domain.contactbook.user;

import lombok.Data;
import lombok.NonNull;

import java.util.List;

/**
 * 转换客户群成员external_userid
 *
 * @author Hoipang
 * @since 1.3.5
 */
@Data
public class ConvertGroupExternalUserIdRequest {
    /**
     * 客户群ID
     */
    private final String chatId;

    /**
     * 企业主体下的external_userid列表
     */
    private final List<String> externalUseridList;

    public static ConvertExternalUserIdRequest from(@NonNull List<String> externalUseridList, @NonNull String chatId) {
        return new ConvertExternalUserIdRequest(externalUseridList);
    }
}
