// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncAlertRulesByGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SyncAlertRulesByGroupResponseBody body;

    public static SyncAlertRulesByGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        SyncAlertRulesByGroupResponse self = new SyncAlertRulesByGroupResponse();
        return TeaModel.build(map, self);
    }

    public SyncAlertRulesByGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SyncAlertRulesByGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SyncAlertRulesByGroupResponse setBody(SyncAlertRulesByGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public SyncAlertRulesByGroupResponseBody getBody() {
        return this.body;
    }

}
