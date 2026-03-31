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
 * 授权管理员的信息，可能不返回
 *
 * @author Hoipang
 * @since 1.3.5
 */
@Data
public class AuthUserInfo {

    /**
     * 授权管理员的userid，可能为空
     */
    private String userid;

    /**
     * 授权管理员的open_userid，可能为空
     */
    private String openUserid;

    /**
     * 授权管理员的name，可能为空
     */
    private String name;

    /**
     * 授权管理员的头像url，可能为空
     */
    private String avatar;
}
