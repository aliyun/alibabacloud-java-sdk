// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListFileDetectCustomRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFileDetectCustomRuleResponseBody body;

    public static ListFileDetectCustomRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFileDetectCustomRuleResponse self = new ListFileDetectCustomRuleResponse();
        return TeaModel.build(map, self);
    }

    public ListFileDetectCustomRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFileDetectCustomRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFileDetectCustomRuleResponse setBody(ListFileDetectCustomRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFileDetectCustomRuleResponseBody getBody() {
        return this.body;
    }

}
