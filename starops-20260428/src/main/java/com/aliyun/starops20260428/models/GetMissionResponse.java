// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class GetMissionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMissionResponseBody body;

    public static GetMissionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMissionResponse self = new GetMissionResponse();
        return TeaModel.build(map, self);
    }

    public GetMissionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMissionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMissionResponse setBody(GetMissionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMissionResponseBody getBody() {
        return this.body;
    }

}
