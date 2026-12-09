// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillScopeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateNacosSkillScopeResponseBody body;

    public static UpdateNacosSkillScopeResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillScopeResponse self = new UpdateNacosSkillScopeResponse();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillScopeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateNacosSkillScopeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateNacosSkillScopeResponse setBody(UpdateNacosSkillScopeResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateNacosSkillScopeResponseBody getBody() {
        return this.body;
    }

}
