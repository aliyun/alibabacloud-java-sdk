// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SubmitFeedbackResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitFeedbackResponseBody body;

    public static SubmitFeedbackResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitFeedbackResponse self = new SubmitFeedbackResponse();
        return TeaModel.build(map, self);
    }

    public SubmitFeedbackResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitFeedbackResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitFeedbackResponse setBody(SubmitFeedbackResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitFeedbackResponseBody getBody() {
        return this.body;
    }

}
