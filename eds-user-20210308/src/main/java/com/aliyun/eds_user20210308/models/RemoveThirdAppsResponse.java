// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveThirdAppsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveThirdAppsResponseBody body;

    public static RemoveThirdAppsResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveThirdAppsResponse self = new RemoveThirdAppsResponse();
        return TeaModel.build(map, self);
    }

    public RemoveThirdAppsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveThirdAppsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveThirdAppsResponse setBody(RemoveThirdAppsResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveThirdAppsResponseBody getBody() {
        return this.body;
    }

}
