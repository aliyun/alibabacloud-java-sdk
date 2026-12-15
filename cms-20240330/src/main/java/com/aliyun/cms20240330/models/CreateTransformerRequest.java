// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateTransformerRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public TransformerForModify body;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateTransformerRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTransformerRequest self = new CreateTransformerRequest();
        return TeaModel.build(map, self);
    }

    public CreateTransformerRequest setBody(TransformerForModify body) {
        this.body = body;
        return this;
    }
    public TransformerForModify getBody() {
        return this.body;
    }

    public CreateTransformerRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
