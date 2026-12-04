// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20210602.models;

import com.aliyun.tea.*;

public class ListGlobalDesktopRuleRelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGlobalDesktopRuleRelResponseBody body;

    public static ListGlobalDesktopRuleRelResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGlobalDesktopRuleRelResponse self = new ListGlobalDesktopRuleRelResponse();
        return TeaModel.build(map, self);
    }

    public ListGlobalDesktopRuleRelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGlobalDesktopRuleRelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGlobalDesktopRuleRelResponse setBody(ListGlobalDesktopRuleRelResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGlobalDesktopRuleRelResponseBody getBody() {
        return this.body;
    }

}
