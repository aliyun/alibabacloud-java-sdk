// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertMetricGroupsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAlertMetricGroupsResponseBody body;

    public static ListAlertMetricGroupsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAlertMetricGroupsResponse self = new ListAlertMetricGroupsResponse();
        return TeaModel.build(map, self);
    }

    public ListAlertMetricGroupsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAlertMetricGroupsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAlertMetricGroupsResponse setBody(ListAlertMetricGroupsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAlertMetricGroupsResponseBody getBody() {
        return this.body;
    }

}
