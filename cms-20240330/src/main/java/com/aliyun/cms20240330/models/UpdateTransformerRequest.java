// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateTransformerRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public TransformerForModify body;

    /**
     * <p>The workspace name.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UpdateTransformerRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTransformerRequest self = new UpdateTransformerRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTransformerRequest setBody(TransformerForModify body) {
        this.body = body;
        return this;
    }
    public TransformerForModify getBody() {
        return this.body;
    }

    public UpdateTransformerRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
