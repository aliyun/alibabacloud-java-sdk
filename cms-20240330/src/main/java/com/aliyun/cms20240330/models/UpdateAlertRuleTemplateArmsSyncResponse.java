// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleTemplateArmsSyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAlertRuleTemplateArmsSyncResponseBody body;

    public static UpdateAlertRuleTemplateArmsSyncResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleTemplateArmsSyncResponse self = new UpdateAlertRuleTemplateArmsSyncResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleTemplateArmsSyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAlertRuleTemplateArmsSyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAlertRuleTemplateArmsSyncResponse setBody(UpdateAlertRuleTemplateArmsSyncResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAlertRuleTemplateArmsSyncResponseBody getBody() {
        return this.body;
    }

}
