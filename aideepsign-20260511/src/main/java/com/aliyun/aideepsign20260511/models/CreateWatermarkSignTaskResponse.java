// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkSignTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateWatermarkSignTaskResponseBody body;

    public static CreateWatermarkSignTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateWatermarkSignTaskResponse self = new CreateWatermarkSignTaskResponse();
        return TeaModel.build(map, self);
    }

    public CreateWatermarkSignTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateWatermarkSignTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateWatermarkSignTaskResponse setBody(CreateWatermarkSignTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateWatermarkSignTaskResponseBody getBody() {
        return this.body;
    }

}
