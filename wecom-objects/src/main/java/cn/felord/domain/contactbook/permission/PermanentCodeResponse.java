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

import cn.felord.domain.WeComResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 获取企业永久授权码及企业信息
 *
 * @author Hoipang
 * @since 1.3.5
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PermanentCodeResponse extends WeComResponse {

    /**
     * 企业微信永久授权码,最长为512字节
     */
    private String permanentCode;

    private AuthCorpInfo authCorpInfo;

    private AuthUserInfo authUserInfo;

    private RegisterCodeInfo registerCodeInfo;

    /**
     * 安装应用时，扫码或者授权链接中带的state值。详见state说明
     */
    private String state;
}
