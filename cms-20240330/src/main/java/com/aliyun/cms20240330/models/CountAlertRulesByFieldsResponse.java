// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertRulesByFieldsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CountAlertRulesByFieldsResponseBody body;

    public static CountAlertRulesByFieldsResponse build(java.util.Map<String, ?> map) throws Exception {
        CountAlertRulesByFieldsResponse self = new CountAlertRulesByFieldsResponse();
        return TeaModel.build(map, self);
    }

    public CountAlertRulesByFieldsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CountAlertRulesByFieldsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CountAlertRulesByFieldsResponse setBody(CountAlertRulesByFieldsResponseBody body) {
        this.body = body;
        return this;
    }
    public CountAlertRulesByFieldsResponseBody getBody() {
        return this.body;
    }

}
