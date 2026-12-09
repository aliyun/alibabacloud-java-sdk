// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class OnlineNacosSkillResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OnlineNacosSkillResponseBody body;

    public static OnlineNacosSkillResponse build(java.util.Map<String, ?> map) throws Exception {
        OnlineNacosSkillResponse self = new OnlineNacosSkillResponse();
        return TeaModel.build(map, self);
    }

    public OnlineNacosSkillResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OnlineNacosSkillResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OnlineNacosSkillResponse setBody(OnlineNacosSkillResponseBody body) {
        this.body = body;
        return this;
    }
    public OnlineNacosSkillResponseBody getBody() {
        return this.body;
    }

}
