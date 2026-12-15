// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20181012.models;

import com.aliyun.tea.*;

public class GetAttachTempURLResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAttachTempURLResponseBody body;

    public static GetAttachTempURLResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAttachTempURLResponse self = new GetAttachTempURLResponse();
        return TeaModel.build(map, self);
    }

    public GetAttachTempURLResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAttachTempURLResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAttachTempURLResponse setBody(GetAttachTempURLResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAttachTempURLResponseBody getBody() {
        return this.body;
    }

}
