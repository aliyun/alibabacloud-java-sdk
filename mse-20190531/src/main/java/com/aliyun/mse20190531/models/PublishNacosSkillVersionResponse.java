// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class PublishNacosSkillVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PublishNacosSkillVersionResponseBody body;

    public static PublishNacosSkillVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        PublishNacosSkillVersionResponse self = new PublishNacosSkillVersionResponse();
        return TeaModel.build(map, self);
    }

    public PublishNacosSkillVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PublishNacosSkillVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PublishNacosSkillVersionResponse setBody(PublishNacosSkillVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public PublishNacosSkillVersionResponseBody getBody() {
        return this.body;
    }

}
