// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateSkillMetaResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSkillMetaResponseBody body;

    public static UpdateSkillMetaResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSkillMetaResponse self = new UpdateSkillMetaResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSkillMetaResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSkillMetaResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSkillMetaResponse setBody(UpdateSkillMetaResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSkillMetaResponseBody getBody() {
        return this.body;
    }

}
