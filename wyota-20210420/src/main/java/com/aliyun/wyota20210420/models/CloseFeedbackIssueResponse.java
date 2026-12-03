// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CloseFeedbackIssueResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CloseFeedbackIssueResponseBody body;

    public static CloseFeedbackIssueResponse build(java.util.Map<String, ?> map) throws Exception {
        CloseFeedbackIssueResponse self = new CloseFeedbackIssueResponse();
        return TeaModel.build(map, self);
    }

    public CloseFeedbackIssueResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CloseFeedbackIssueResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CloseFeedbackIssueResponse setBody(CloseFeedbackIssueResponseBody body) {
        this.body = body;
        return this;
    }
    public CloseFeedbackIssueResponseBody getBody() {
        return this.body;
    }

}
