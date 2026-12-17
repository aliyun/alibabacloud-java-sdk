// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateTransformerSortIdRequest extends TeaModel {
    /**
     * <p>The execution sort order.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("sortId")
    public Integer sortId;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UpdateTransformerSortIdRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTransformerSortIdRequest self = new UpdateTransformerSortIdRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTransformerSortIdRequest setSortId(Integer sortId) {
        this.sortId = sortId;
        return this;
    }
    public Integer getSortId() {
        return this.sortId;
    }

    public UpdateTransformerSortIdRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
