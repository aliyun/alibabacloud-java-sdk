// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageEdgesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLineageEdgesResponseBody body;

    public static GetLineageEdgesResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLineageEdgesResponse self = new GetLineageEdgesResponse();
        return TeaModel.build(map, self);
    }

    public GetLineageEdgesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLineageEdgesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLineageEdgesResponse setBody(GetLineageEdgesResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLineageEdgesResponseBody getBody() {
        return this.body;
    }

}
