// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SearchTenantTableKnowledgeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SearchTenantTableKnowledgeResponseBody body;

    public static SearchTenantTableKnowledgeResponse build(java.util.Map<String, ?> map) throws Exception {
        SearchTenantTableKnowledgeResponse self = new SearchTenantTableKnowledgeResponse();
        return TeaModel.build(map, self);
    }

    public SearchTenantTableKnowledgeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SearchTenantTableKnowledgeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SearchTenantTableKnowledgeResponse setBody(SearchTenantTableKnowledgeResponseBody body) {
        this.body = body;
        return this;
    }
    public SearchTenantTableKnowledgeResponseBody getBody() {
        return this.body;
    }

}
