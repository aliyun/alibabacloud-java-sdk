// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillDraftResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateNacosSkillDraftResponseBody body;

    public static UpdateNacosSkillDraftResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillDraftResponse self = new UpdateNacosSkillDraftResponse();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillDraftResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateNacosSkillDraftResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateNacosSkillDraftResponse setBody(UpdateNacosSkillDraftResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateNacosSkillDraftResponseBody getBody() {
        return this.body;
    }

}
