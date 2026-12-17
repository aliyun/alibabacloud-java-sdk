// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCheckAiAnalysisResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCheckAiAnalysisResponseBody body;

    public static GetCheckAiAnalysisResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCheckAiAnalysisResponse self = new GetCheckAiAnalysisResponse();
        return TeaModel.build(map, self);
    }

    public GetCheckAiAnalysisResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCheckAiAnalysisResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCheckAiAnalysisResponse setBody(GetCheckAiAnalysisResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCheckAiAnalysisResponseBody getBody() {
        return this.body;
    }

}
