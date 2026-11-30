// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class CreateViralReplicaTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateViralReplicaTaskResponseBody body;

    public static CreateViralReplicaTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateViralReplicaTaskResponse self = new CreateViralReplicaTaskResponse();
        return TeaModel.build(map, self);
    }

    public CreateViralReplicaTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateViralReplicaTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateViralReplicaTaskResponse setBody(CreateViralReplicaTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateViralReplicaTaskResponseBody getBody() {
        return this.body;
    }

}
