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
public class ConvertOpenKfidResponse extends WeComResponse {

    /**
     * 微信客服ID转换结果
     */
    private List<Item> items;

    /**
     * 无法转换的微信客服ID列表
     */
    private List<String> invalidOpenKfIdList;

    @Getter
    @Setter
    public static class Item {

        /***
         * 企业主体下的微信客服ID
         */
        private String openKfId;

        /**
         * 服务商主体下的微信客服ID，如果传入的open_kfid已经是服务商主体下的ID，则new_open_kfid与open_kfid相同。
         */
        private String newOpenKfId;
    }
}
