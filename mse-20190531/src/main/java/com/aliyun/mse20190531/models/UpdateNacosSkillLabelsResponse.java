// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillLabelsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateNacosSkillLabelsResponseBody body;

    public static UpdateNacosSkillLabelsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillLabelsResponse self = new UpdateNacosSkillLabelsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillLabelsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateNacosSkillLabelsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateNacosSkillLabelsResponse setBody(UpdateNacosSkillLabelsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateNacosSkillLabelsResponseBody getBody() {
        return this.body;
    }

}
