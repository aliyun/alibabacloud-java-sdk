// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ListResponseRuleExecutionLogsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListResponseRuleExecutionLogsResponseBody body;

    public static ListResponseRuleExecutionLogsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListResponseRuleExecutionLogsResponse self = new ListResponseRuleExecutionLogsResponse();
        return TeaModel.build(map, self);
    }

    public ListResponseRuleExecutionLogsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListResponseRuleExecutionLogsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListResponseRuleExecutionLogsResponse setBody(ListResponseRuleExecutionLogsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListResponseRuleExecutionLogsResponseBody getBody() {
        return this.body;
    }

}
