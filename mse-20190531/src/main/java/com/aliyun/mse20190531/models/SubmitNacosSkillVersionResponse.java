// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class SubmitNacosSkillVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitNacosSkillVersionResponseBody body;

    public static SubmitNacosSkillVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitNacosSkillVersionResponse self = new SubmitNacosSkillVersionResponse();
        return TeaModel.build(map, self);
    }

    public SubmitNacosSkillVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitNacosSkillVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitNacosSkillVersionResponse setBody(SubmitNacosSkillVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitNacosSkillVersionResponseBody getBody() {
        return this.body;
    }

}
