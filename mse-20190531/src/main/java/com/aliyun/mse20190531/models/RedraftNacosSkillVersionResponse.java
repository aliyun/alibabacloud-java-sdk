// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class RedraftNacosSkillVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RedraftNacosSkillVersionResponseBody body;

    public static RedraftNacosSkillVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        RedraftNacosSkillVersionResponse self = new RedraftNacosSkillVersionResponse();
        return TeaModel.build(map, self);
    }

    public RedraftNacosSkillVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RedraftNacosSkillVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RedraftNacosSkillVersionResponse setBody(RedraftNacosSkillVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public RedraftNacosSkillVersionResponseBody getBody() {
        return this.body;
    }

}
