// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class GetStackTriggerResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStackTriggerResultResponseBody body;

    public static GetStackTriggerResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStackTriggerResultResponse self = new GetStackTriggerResultResponse();
        return TeaModel.build(map, self);
    }

    public GetStackTriggerResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStackTriggerResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStackTriggerResultResponse setBody(GetStackTriggerResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStackTriggerResultResponseBody getBody() {
        return this.body;
    }

}
