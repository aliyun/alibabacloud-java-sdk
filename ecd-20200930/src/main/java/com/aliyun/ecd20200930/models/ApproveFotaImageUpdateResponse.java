// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ApproveFotaImageUpdateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ApproveFotaImageUpdateResponseBody body;

    public static ApproveFotaImageUpdateResponse build(java.util.Map<String, ?> map) throws Exception {
        ApproveFotaImageUpdateResponse self = new ApproveFotaImageUpdateResponse();
        return TeaModel.build(map, self);
    }

    public ApproveFotaImageUpdateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ApproveFotaImageUpdateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ApproveFotaImageUpdateResponse setBody(ApproveFotaImageUpdateResponseBody body) {
        this.body = body;
        return this;
    }
    public ApproveFotaImageUpdateResponseBody getBody() {
        return this.body;
    }

}
