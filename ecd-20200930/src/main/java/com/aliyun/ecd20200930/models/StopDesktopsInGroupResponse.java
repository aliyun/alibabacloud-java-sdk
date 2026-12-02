// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class StopDesktopsInGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StopDesktopsInGroupResponseBody body;

    public static StopDesktopsInGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        StopDesktopsInGroupResponse self = new StopDesktopsInGroupResponse();
        return TeaModel.build(map, self);
    }

    public StopDesktopsInGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StopDesktopsInGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StopDesktopsInGroupResponse setBody(StopDesktopsInGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public StopDesktopsInGroupResponseBody getBody() {
        return this.body;
    }

}
