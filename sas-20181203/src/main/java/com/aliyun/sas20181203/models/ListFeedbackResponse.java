// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListFeedbackResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFeedbackResponseBody body;

    public static ListFeedbackResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFeedbackResponse self = new ListFeedbackResponse();
        return TeaModel.build(map, self);
    }

    public ListFeedbackResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFeedbackResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFeedbackResponse setBody(ListFeedbackResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFeedbackResponseBody getBody() {
        return this.body;
    }

}
