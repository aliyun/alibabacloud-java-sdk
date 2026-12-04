// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class RemoveDesktopGroupConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveDesktopGroupConfigResponseBody body;

    public static RemoveDesktopGroupConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveDesktopGroupConfigResponse self = new RemoveDesktopGroupConfigResponse();
        return TeaModel.build(map, self);
    }

    public RemoveDesktopGroupConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveDesktopGroupConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveDesktopGroupConfigResponse setBody(RemoveDesktopGroupConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveDesktopGroupConfigResponseBody getBody() {
        return this.body;
    }

}
