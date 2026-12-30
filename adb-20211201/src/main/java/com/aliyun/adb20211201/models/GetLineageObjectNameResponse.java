// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageObjectNameResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLineageObjectNameResponseBody body;

    public static GetLineageObjectNameResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLineageObjectNameResponse self = new GetLineageObjectNameResponse();
        return TeaModel.build(map, self);
    }

    public GetLineageObjectNameResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLineageObjectNameResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLineageObjectNameResponse setBody(GetLineageObjectNameResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLineageObjectNameResponseBody getBody() {
        return this.body;
    }

}
