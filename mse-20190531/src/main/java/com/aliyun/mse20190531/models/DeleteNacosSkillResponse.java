// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class DeleteNacosSkillResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteNacosSkillResponseBody body;

    public static DeleteNacosSkillResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteNacosSkillResponse self = new DeleteNacosSkillResponse();
        return TeaModel.build(map, self);
    }

    public DeleteNacosSkillResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteNacosSkillResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteNacosSkillResponse setBody(DeleteNacosSkillResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteNacosSkillResponseBody getBody() {
        return this.body;
    }

}
