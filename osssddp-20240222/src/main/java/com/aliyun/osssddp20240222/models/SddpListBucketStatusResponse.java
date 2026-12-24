// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListBucketStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpListBucketStatusResponseBody body;

    public static SddpListBucketStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpListBucketStatusResponse self = new SddpListBucketStatusResponse();
        return TeaModel.build(map, self);
    }

    public SddpListBucketStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpListBucketStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpListBucketStatusResponse setBody(SddpListBucketStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpListBucketStatusResponseBody getBody() {
        return this.body;
    }

}
