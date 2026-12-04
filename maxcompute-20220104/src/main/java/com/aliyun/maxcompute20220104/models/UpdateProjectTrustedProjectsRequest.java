// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectTrustedProjectsRequest extends TeaModel {
    /**
     * <p>The request body parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;add&quot;: [ project name list ], //json array
     *   &quot;remove&quot;: [ project name list ] //json array
     * }</p>
     */
    @NameInMap("body")
    public String body;

    public static UpdateProjectTrustedProjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectTrustedProjectsRequest self = new UpdateProjectTrustedProjectsRequest();
        return TeaModel.build(map, self);
    }

    public UpdateProjectTrustedProjectsRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}
