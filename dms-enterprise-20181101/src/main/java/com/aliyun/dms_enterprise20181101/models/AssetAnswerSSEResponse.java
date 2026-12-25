// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AssetAnswerSSEResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AssetAnswerSSEResponseBody body;

    public static AssetAnswerSSEResponse build(java.util.Map<String, ?> map) throws Exception {
        AssetAnswerSSEResponse self = new AssetAnswerSSEResponse();
        return TeaModel.build(map, self);
    }

    public AssetAnswerSSEResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AssetAnswerSSEResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AssetAnswerSSEResponse setBody(AssetAnswerSSEResponseBody body) {
        this.body = body;
        return this;
    }
    public AssetAnswerSSEResponseBody getBody() {
        return this.body;
    }

}
