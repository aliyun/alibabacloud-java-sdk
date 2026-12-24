// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class PutIncidentCommandResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PutIncidentCommandResponseBody body;

    public static PutIncidentCommandResponse build(java.util.Map<String, ?> map) throws Exception {
        PutIncidentCommandResponse self = new PutIncidentCommandResponse();
        return TeaModel.build(map, self);
    }

    public PutIncidentCommandResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PutIncidentCommandResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PutIncidentCommandResponse setBody(PutIncidentCommandResponseBody body) {
        this.body = body;
        return this;
    }
    public PutIncidentCommandResponseBody getBody() {
        return this.body;
    }

}
