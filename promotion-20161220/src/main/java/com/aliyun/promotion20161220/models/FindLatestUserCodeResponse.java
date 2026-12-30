// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class FindLatestUserCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FindLatestUserCodeResponseBody body;

    public static FindLatestUserCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        FindLatestUserCodeResponse self = new FindLatestUserCodeResponse();
        return TeaModel.build(map, self);
    }

    public FindLatestUserCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FindLatestUserCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FindLatestUserCodeResponse setBody(FindLatestUserCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public FindLatestUserCodeResponseBody getBody() {
        return this.body;
    }

}
