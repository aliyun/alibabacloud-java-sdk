// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetExistUserResourceRegionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetExistUserResourceRegionResponseBody body;

    public static GetExistUserResourceRegionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetExistUserResourceRegionResponse self = new GetExistUserResourceRegionResponse();
        return TeaModel.build(map, self);
    }

    public GetExistUserResourceRegionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetExistUserResourceRegionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetExistUserResourceRegionResponse setBody(GetExistUserResourceRegionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetExistUserResourceRegionResponseBody getBody() {
        return this.body;
    }

}
