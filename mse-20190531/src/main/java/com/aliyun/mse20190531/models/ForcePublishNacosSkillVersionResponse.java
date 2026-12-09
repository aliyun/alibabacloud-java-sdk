// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class ForcePublishNacosSkillVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ForcePublishNacosSkillVersionResponseBody body;

    public static ForcePublishNacosSkillVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        ForcePublishNacosSkillVersionResponse self = new ForcePublishNacosSkillVersionResponse();
        return TeaModel.build(map, self);
    }

    public ForcePublishNacosSkillVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ForcePublishNacosSkillVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ForcePublishNacosSkillVersionResponse setBody(ForcePublishNacosSkillVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public ForcePublishNacosSkillVersionResponseBody getBody() {
        return this.body;
    }

}
