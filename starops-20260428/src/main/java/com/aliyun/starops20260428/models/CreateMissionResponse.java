// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateMissionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateMissionResponseBody body;

    public static CreateMissionResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateMissionResponse self = new CreateMissionResponse();
        return TeaModel.build(map, self);
    }

    public CreateMissionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateMissionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateMissionResponse setBody(CreateMissionResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateMissionResponseBody getBody() {
        return this.body;
    }

}
