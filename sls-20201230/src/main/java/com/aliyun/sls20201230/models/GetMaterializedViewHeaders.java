// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetMaterializedViewHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The response content type. Currently, the Simple Log Service server supports two response types: application/json and application/x-protobuf.</p>
     * 
     * <strong>example:</strong>
     * <p>application/json</p>
     */
    @NameInMap("Content-Type")
    public String contentType;

    public static GetMaterializedViewHeaders build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewHeaders self = new GetMaterializedViewHeaders();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public GetMaterializedViewHeaders setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

}
