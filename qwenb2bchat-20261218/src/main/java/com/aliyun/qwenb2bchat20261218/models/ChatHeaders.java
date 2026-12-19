// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261218.models;

import com.aliyun.tea.*;

public class ChatHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>可选。完整 JSON 使用 application/json，流式响应使用 text/event-stream。建议同时显式填写 params.responseStreaming。</p>
     * 
     * <strong>example:</strong>
     * <p>application/json</p>
     */
    @NameInMap("Accept")
    public String accept;

    public static ChatHeaders build(java.util.Map<String, ?> map) throws Exception {
        ChatHeaders self = new ChatHeaders();
        return TeaModel.build(map, self);
    }

    public ChatHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public ChatHeaders setAccept(String accept) {
        this.accept = accept;
        return this;
    }
    public String getAccept() {
        return this.accept;
    }

}
