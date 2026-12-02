// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class RebootDesktopsInGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RebootDesktopsInGroupResponseBody body;

    public static RebootDesktopsInGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        RebootDesktopsInGroupResponse self = new RebootDesktopsInGroupResponse();
        return TeaModel.build(map, self);
    }

    public RebootDesktopsInGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RebootDesktopsInGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RebootDesktopsInGroupResponse setBody(RebootDesktopsInGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public RebootDesktopsInGroupResponseBody getBody() {
        return this.body;
    }

}
