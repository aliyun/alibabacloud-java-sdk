// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncNotifyTargetFromV1ManuallyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SyncNotifyTargetFromV1ManuallyResponseBody body;

    public static SyncNotifyTargetFromV1ManuallyResponse build(java.util.Map<String, ?> map) throws Exception {
        SyncNotifyTargetFromV1ManuallyResponse self = new SyncNotifyTargetFromV1ManuallyResponse();
        return TeaModel.build(map, self);
    }

    public SyncNotifyTargetFromV1ManuallyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SyncNotifyTargetFromV1ManuallyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SyncNotifyTargetFromV1ManuallyResponse setBody(SyncNotifyTargetFromV1ManuallyResponseBody body) {
        this.body = body;
        return this;
    }
    public SyncNotifyTargetFromV1ManuallyResponseBody getBody() {
        return this.body;
    }

}
