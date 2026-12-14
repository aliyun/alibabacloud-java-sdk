// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dds20151201.models;

import com.aliyun.tea.*;

public class TransformDBInstanceToEcsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TransformDBInstanceToEcsResponseBody body;

    public static TransformDBInstanceToEcsResponse build(java.util.Map<String, ?> map) throws Exception {
        TransformDBInstanceToEcsResponse self = new TransformDBInstanceToEcsResponse();
        return TeaModel.build(map, self);
    }

    public TransformDBInstanceToEcsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TransformDBInstanceToEcsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TransformDBInstanceToEcsResponse setBody(TransformDBInstanceToEcsResponseBody body) {
        this.body = body;
        return this;
    }
    public TransformDBInstanceToEcsResponseBody getBody() {
        return this.body;
    }

}
