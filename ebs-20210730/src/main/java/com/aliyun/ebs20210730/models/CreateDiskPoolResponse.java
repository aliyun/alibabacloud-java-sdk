// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class CreateDiskPoolResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDiskPoolResponseBody body;

    public static CreateDiskPoolResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDiskPoolResponse self = new CreateDiskPoolResponse();
        return TeaModel.build(map, self);
    }

    public CreateDiskPoolResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDiskPoolResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDiskPoolResponse setBody(CreateDiskPoolResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDiskPoolResponseBody getBody() {
        return this.body;
    }

}
