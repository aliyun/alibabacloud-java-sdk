// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20210510.models;

import com.aliyun.tea.*;

public class GetMessageTagResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMessageTagResponseBody body;

    public static GetMessageTagResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMessageTagResponse self = new GetMessageTagResponse();
        return TeaModel.build(map, self);
    }

    public GetMessageTagResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMessageTagResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMessageTagResponse setBody(GetMessageTagResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMessageTagResponseBody getBody() {
        return this.body;
    }

}
