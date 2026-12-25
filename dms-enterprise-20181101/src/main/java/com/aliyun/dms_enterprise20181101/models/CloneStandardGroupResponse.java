// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CloneStandardGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CloneStandardGroupResponseBody body;

    public static CloneStandardGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        CloneStandardGroupResponse self = new CloneStandardGroupResponse();
        return TeaModel.build(map, self);
    }

    public CloneStandardGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CloneStandardGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CloneStandardGroupResponse setBody(CloneStandardGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public CloneStandardGroupResponseBody getBody() {
        return this.body;
    }

}
