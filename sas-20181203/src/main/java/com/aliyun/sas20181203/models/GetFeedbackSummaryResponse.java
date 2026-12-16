// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetFeedbackSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFeedbackSummaryResponseBody body;

    public static GetFeedbackSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFeedbackSummaryResponse self = new GetFeedbackSummaryResponse();
        return TeaModel.build(map, self);
    }

    public GetFeedbackSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFeedbackSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFeedbackSummaryResponse setBody(GetFeedbackSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFeedbackSummaryResponseBody getBody() {
        return this.body;
    }

}
