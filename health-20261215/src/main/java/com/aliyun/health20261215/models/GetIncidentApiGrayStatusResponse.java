// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class GetIncidentApiGrayStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetIncidentApiGrayStatusResponseBody body;

    public static GetIncidentApiGrayStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetIncidentApiGrayStatusResponse self = new GetIncidentApiGrayStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetIncidentApiGrayStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetIncidentApiGrayStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetIncidentApiGrayStatusResponse setBody(GetIncidentApiGrayStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetIncidentApiGrayStatusResponseBody getBody() {
        return this.body;
    }

}
