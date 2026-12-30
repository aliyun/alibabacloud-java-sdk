// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class FindCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FindCodeResponseBody body;

    public static FindCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        FindCodeResponse self = new FindCodeResponse();
        return TeaModel.build(map, self);
    }

    public FindCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FindCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FindCodeResponse setBody(FindCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public FindCodeResponseBody getBody() {
        return this.body;
    }

}
