// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class UpdateDiskPoolResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateDiskPoolResponseBody body;

    public static UpdateDiskPoolResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateDiskPoolResponse self = new UpdateDiskPoolResponse();
        return TeaModel.build(map, self);
    }

    public UpdateDiskPoolResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateDiskPoolResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateDiskPoolResponse setBody(UpdateDiskPoolResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateDiskPoolResponseBody getBody() {
        return this.body;
    }

}
