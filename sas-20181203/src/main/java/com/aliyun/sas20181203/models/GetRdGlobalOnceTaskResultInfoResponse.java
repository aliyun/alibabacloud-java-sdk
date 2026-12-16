// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetRdGlobalOnceTaskResultInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetRdGlobalOnceTaskResultInfoResponseBody body;

    public static GetRdGlobalOnceTaskResultInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetRdGlobalOnceTaskResultInfoResponse self = new GetRdGlobalOnceTaskResultInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetRdGlobalOnceTaskResultInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetRdGlobalOnceTaskResultInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetRdGlobalOnceTaskResultInfoResponse setBody(GetRdGlobalOnceTaskResultInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetRdGlobalOnceTaskResultInfoResponseBody getBody() {
        return this.body;
    }

}
