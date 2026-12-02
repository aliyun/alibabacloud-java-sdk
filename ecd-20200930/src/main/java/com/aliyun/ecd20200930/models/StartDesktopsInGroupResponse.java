// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class StartDesktopsInGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StartDesktopsInGroupResponseBody body;

    public static StartDesktopsInGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        StartDesktopsInGroupResponse self = new StartDesktopsInGroupResponse();
        return TeaModel.build(map, self);
    }

    public StartDesktopsInGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StartDesktopsInGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StartDesktopsInGroupResponse setBody(StartDesktopsInGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public StartDesktopsInGroupResponseBody getBody() {
        return this.body;
    }

}
