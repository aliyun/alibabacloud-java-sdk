// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetBucketInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpGetBucketInfoResponseBody body;

    public static SddpGetBucketInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpGetBucketInfoResponse self = new SddpGetBucketInfoResponse();
        return TeaModel.build(map, self);
    }

    public SddpGetBucketInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpGetBucketInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpGetBucketInfoResponse setBody(SddpGetBucketInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpGetBucketInfoResponseBody getBody() {
        return this.body;
    }

}
