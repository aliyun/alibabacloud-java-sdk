// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetHomoAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetHomoAtomicIndexResponseBody body;

    public static GetHomoAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        GetHomoAtomicIndexResponse self = new GetHomoAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public GetHomoAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetHomoAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetHomoAtomicIndexResponse setBody(GetHomoAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public GetHomoAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
