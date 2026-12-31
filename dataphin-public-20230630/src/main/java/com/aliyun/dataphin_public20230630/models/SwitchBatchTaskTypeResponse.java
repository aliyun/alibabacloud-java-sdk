// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SwitchBatchTaskTypeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SwitchBatchTaskTypeResponseBody body;

    public static SwitchBatchTaskTypeResponse build(java.util.Map<String, ?> map) throws Exception {
        SwitchBatchTaskTypeResponse self = new SwitchBatchTaskTypeResponse();
        return TeaModel.build(map, self);
    }

    public SwitchBatchTaskTypeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SwitchBatchTaskTypeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SwitchBatchTaskTypeResponse setBody(SwitchBatchTaskTypeResponseBody body) {
        this.body = body;
        return this;
    }
    public SwitchBatchTaskTypeResponseBody getBody() {
        return this.body;
    }

}
