// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetKgDataClearResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetKgDataClearResultResponseBody body;

    public static GetKgDataClearResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetKgDataClearResultResponse self = new GetKgDataClearResultResponse();
        return TeaModel.build(map, self);
    }

    public GetKgDataClearResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetKgDataClearResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetKgDataClearResultResponse setBody(GetKgDataClearResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetKgDataClearResultResponseBody getBody() {
        return this.body;
    }

}
