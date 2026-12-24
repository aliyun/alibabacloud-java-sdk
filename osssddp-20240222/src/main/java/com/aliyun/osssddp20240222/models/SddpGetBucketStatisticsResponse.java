// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetBucketStatisticsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpGetBucketStatisticsResponseBody body;

    public static SddpGetBucketStatisticsResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpGetBucketStatisticsResponse self = new SddpGetBucketStatisticsResponse();
        return TeaModel.build(map, self);
    }

    public SddpGetBucketStatisticsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpGetBucketStatisticsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpGetBucketStatisticsResponse setBody(SddpGetBucketStatisticsResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpGetBucketStatisticsResponseBody getBody() {
        return this.body;
    }

}
