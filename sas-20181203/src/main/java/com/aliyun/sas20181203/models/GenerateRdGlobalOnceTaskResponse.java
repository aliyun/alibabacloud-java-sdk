// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateRdGlobalOnceTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GenerateRdGlobalOnceTaskResponseBody body;

    public static GenerateRdGlobalOnceTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GenerateRdGlobalOnceTaskResponse self = new GenerateRdGlobalOnceTaskResponse();
        return TeaModel.build(map, self);
    }

    public GenerateRdGlobalOnceTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GenerateRdGlobalOnceTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GenerateRdGlobalOnceTaskResponse setBody(GenerateRdGlobalOnceTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GenerateRdGlobalOnceTaskResponseBody getBody() {
        return this.body;
    }

}
