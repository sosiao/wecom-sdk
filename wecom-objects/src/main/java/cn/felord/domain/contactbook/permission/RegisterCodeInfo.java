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

package cn.felord.domain.contactbook.permission;

import lombok.Data;

/**
 * 推广二维码安装相关信息，扫推广二维码安装时返回。
 * 成员授权时暂不支持。（注：无论企业是否新注册，只要通过扫推广二维码安装，都会返回该字段）
 *
 * @author Hoipang
 * @since 1.3.5
 */
@Data
public class RegisterCodeInfo {

    /**
     * 注册码
     */
    private String registerCode;

    /**
     * 推广包ID
     */
    private String templateId;

    /**
     * 仅当获取注册码指定该字段时才返回
     */
    private String state;
}
