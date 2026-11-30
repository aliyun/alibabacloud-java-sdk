// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class GetGenerationTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetGenerationTaskResponseBody body;

    public static GetGenerationTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetGenerationTaskResponse self = new GetGenerationTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetGenerationTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetGenerationTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetGenerationTaskResponse setBody(GetGenerationTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetGenerationTaskResponseBody getBody() {
        return this.body;
    }

}
