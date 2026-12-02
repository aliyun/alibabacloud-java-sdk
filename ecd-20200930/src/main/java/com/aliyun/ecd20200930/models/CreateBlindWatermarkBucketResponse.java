// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreateBlindWatermarkBucketResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateBlindWatermarkBucketResponseBody body;

    public static CreateBlindWatermarkBucketResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateBlindWatermarkBucketResponse self = new CreateBlindWatermarkBucketResponse();
        return TeaModel.build(map, self);
    }

    public CreateBlindWatermarkBucketResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateBlindWatermarkBucketResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateBlindWatermarkBucketResponse setBody(CreateBlindWatermarkBucketResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateBlindWatermarkBucketResponseBody getBody() {
        return this.body;
    }

}
