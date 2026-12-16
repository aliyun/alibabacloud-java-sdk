// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetFeedbackInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFeedbackInfoResponseBody body;

    public static GetFeedbackInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFeedbackInfoResponse self = new GetFeedbackInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetFeedbackInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFeedbackInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFeedbackInfoResponse setBody(GetFeedbackInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFeedbackInfoResponseBody getBody() {
        return this.body;
    }

}
