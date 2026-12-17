// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeMetricDataForAlertPreviewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeMetricDataForAlertPreviewResponseBody body;

    public static DescribeMetricDataForAlertPreviewResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetricDataForAlertPreviewResponse self = new DescribeMetricDataForAlertPreviewResponse();
        return TeaModel.build(map, self);
    }

    public DescribeMetricDataForAlertPreviewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeMetricDataForAlertPreviewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeMetricDataForAlertPreviewResponse setBody(DescribeMetricDataForAlertPreviewResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeMetricDataForAlertPreviewResponseBody getBody() {
        return this.body;
    }

}
