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

package cn.felord;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

/**
 * 服务商凭证
 *
 * @author Hoipang
 * @since 1.3.5
 */
@Getter
@AllArgsConstructor
public class ProviderCredentials {
    @NonNull
    private final String corpid;
    @NonNull
    private final String providerSecret;

    public static ProviderCredentials of(String corpId, String providerSecret) {
        return new ProviderCredentials(corpId, providerSecret);
    }
}
