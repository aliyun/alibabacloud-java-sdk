// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeVulAiAssessmentResultsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeVulAiAssessmentResultsResponseBody body;

    public static DescribeVulAiAssessmentResultsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeVulAiAssessmentResultsResponse self = new DescribeVulAiAssessmentResultsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeVulAiAssessmentResultsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeVulAiAssessmentResultsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeVulAiAssessmentResultsResponse setBody(DescribeVulAiAssessmentResultsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeVulAiAssessmentResultsResponseBody getBody() {
        return this.body;
    }

}
