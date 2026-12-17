// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsSubmitFeedbackResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public LeadsSubmitFeedbackResponseBody body;

    public static LeadsSubmitFeedbackResponse build(java.util.Map<String, ?> map) throws Exception {
        LeadsSubmitFeedbackResponse self = new LeadsSubmitFeedbackResponse();
        return TeaModel.build(map, self);
    }

    public LeadsSubmitFeedbackResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LeadsSubmitFeedbackResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public LeadsSubmitFeedbackResponse setBody(LeadsSubmitFeedbackResponseBody body) {
        this.body = body;
        return this;
    }
    public LeadsSubmitFeedbackResponseBody getBody() {
        return this.body;
    }

}
