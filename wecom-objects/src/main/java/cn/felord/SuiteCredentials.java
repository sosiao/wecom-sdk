/*
 * Copyright (c) 2025. felord.cn
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *       https://www.apache.org/licenses/LICENSE-2.0
 * Website:
 *       https://felord.cn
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
import org.jetbrains.annotations.NotNull;

import java.util.function.UnaryOperator;

/**
 * @author dax
 * @since 2021/12/8 10:08
 */
@AllArgsConstructor
@Getter
public class SuiteCredentials {
    @NonNull
    private final String corpId;
    @NonNull
    private final String suiteId;
    @NonNull
    private final String suiteSecret;
    @NonNull
    private String suiteTicket;

    private UnaryOperator<String> suiteCacheOperator;

    void setSuiteTicket(@NotNull String suiteTicket) {
        this.suiteTicket = suiteTicket;
    }

    /**
     * Of suite detail.
     *
     * @param corpId  the corp id
     * @param suiteId the suite id
     * @param secret  the suite secret
     * @param ticket  the suite ticket
     * @return the agent details
     */
    public static SuiteCredentials of(String corpId, String suiteId, String secret, String ticket) {
        return new SuiteCredentials(corpId, suiteId, secret, ticket, suiteCacheOperator -> suiteId);
    }

    /**
     * Of suite detail.
     *
     * @param corpId             the corp id
     * @param suiteId            the suite id
     * @param secret             the suite secret
     * @param ticket             the suite ticket
     * @param suiteCacheOperator the suite cache key
     * @return the suite detail
     */
    public static SuiteCredentials of(String corpId, String suiteId, String secret, String ticket, UnaryOperator<String> suiteCacheOperator) {
        return new SuiteCredentials(corpId, suiteId, secret, ticket, suiteCacheOperator);
    }
}
