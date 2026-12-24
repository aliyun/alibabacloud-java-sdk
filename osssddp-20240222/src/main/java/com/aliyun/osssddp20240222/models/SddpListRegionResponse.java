// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListRegionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpListRegionResponseBody body;

    public static SddpListRegionResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpListRegionResponse self = new SddpListRegionResponse();
        return TeaModel.build(map, self);
    }

    public SddpListRegionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpListRegionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpListRegionResponse setBody(SddpListRegionResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpListRegionResponseBody getBody() {
        return this.body;
    }

}
