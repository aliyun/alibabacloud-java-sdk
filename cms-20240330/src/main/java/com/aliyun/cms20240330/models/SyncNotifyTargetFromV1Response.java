// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncNotifyTargetFromV1Response extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SyncNotifyTargetFromV1ResponseBody body;

    public static SyncNotifyTargetFromV1Response build(java.util.Map<String, ?> map) throws Exception {
        SyncNotifyTargetFromV1Response self = new SyncNotifyTargetFromV1Response();
        return TeaModel.build(map, self);
    }

    public SyncNotifyTargetFromV1Response setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SyncNotifyTargetFromV1Response setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SyncNotifyTargetFromV1Response setBody(SyncNotifyTargetFromV1ResponseBody body) {
        this.body = body;
        return this;
    }
    public SyncNotifyTargetFromV1ResponseBody getBody() {
        return this.body;
    }

}
