// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetFuxiSensorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFuxiSensorResponseBody body;

    public static GetFuxiSensorResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFuxiSensorResponse self = new GetFuxiSensorResponse();
        return TeaModel.build(map, self);
    }

    public GetFuxiSensorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFuxiSensorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFuxiSensorResponse setBody(GetFuxiSensorResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFuxiSensorResponseBody getBody() {
        return this.body;
    }

}
