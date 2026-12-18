// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class GetDiskPoolResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDiskPoolResponseBody body;

    public static GetDiskPoolResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDiskPoolResponse self = new GetDiskPoolResponse();
        return TeaModel.build(map, self);
    }

    public GetDiskPoolResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDiskPoolResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDiskPoolResponse setBody(GetDiskPoolResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDiskPoolResponseBody getBody() {
        return this.body;
    }

}
