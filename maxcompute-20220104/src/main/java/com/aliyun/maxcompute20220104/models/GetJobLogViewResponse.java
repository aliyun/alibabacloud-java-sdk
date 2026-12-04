// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobLogViewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetJobLogViewResponseBody body;

    public static GetJobLogViewResponse build(java.util.Map<String, ?> map) throws Exception {
        GetJobLogViewResponse self = new GetJobLogViewResponse();
        return TeaModel.build(map, self);
    }

    public GetJobLogViewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetJobLogViewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetJobLogViewResponse setBody(GetJobLogViewResponseBody body) {
        this.body = body;
        return this;
    }
    public GetJobLogViewResponseBody getBody() {
        return this.body;
    }

}
