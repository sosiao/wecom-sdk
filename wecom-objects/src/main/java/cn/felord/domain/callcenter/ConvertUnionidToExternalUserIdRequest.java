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
public class ConvertUnionidToExternalUserIdRequest {
    /**
     * 微信客户的unionid
     */
    private final String unionid;
    /**
     * 微信客户的openid
     */
    private final String openid;
    /**
     * 小程序或公众号的主体类型：
     * 0表示主体名称是企业的 (默认)，
     * 1表示主体名称是服务商的
     */
    private final String subjectType;
}
