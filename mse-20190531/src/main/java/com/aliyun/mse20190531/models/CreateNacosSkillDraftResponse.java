// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class CreateNacosSkillDraftResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateNacosSkillDraftResponseBody body;

    public static CreateNacosSkillDraftResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateNacosSkillDraftResponse self = new CreateNacosSkillDraftResponse();
        return TeaModel.build(map, self);
    }

    public CreateNacosSkillDraftResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateNacosSkillDraftResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateNacosSkillDraftResponse setBody(CreateNacosSkillDraftResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateNacosSkillDraftResponseBody getBody() {
        return this.body;
    }

}
