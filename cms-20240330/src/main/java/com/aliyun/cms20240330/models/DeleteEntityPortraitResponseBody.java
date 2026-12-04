// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteEntityPortraitResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the document is deleted.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("deleted")
    public Boolean deleted;

    /**
     * <p>The cognitive dimension identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DeleteEntityPortraitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteEntityPortraitResponseBody self = new DeleteEntityPortraitResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteEntityPortraitResponseBody setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    public Boolean getDeleted() {
        return this.deleted;
    }

    public DeleteEntityPortraitResponseBody setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public DeleteEntityPortraitResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
