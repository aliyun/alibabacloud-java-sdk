// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WriteEntityPortraitResponseBody extends TeaModel {
    /**
     * <p>The cognitive dimension identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The material type.</p>
     * 
     * <strong>example:</strong>
     * <p>inspection</p>
     */
    @NameInMap("kind")
    public String kind;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static WriteEntityPortraitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        WriteEntityPortraitResponseBody self = new WriteEntityPortraitResponseBody();
        return TeaModel.build(map, self);
    }

    public WriteEntityPortraitResponseBody setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public WriteEntityPortraitResponseBody setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public WriteEntityPortraitResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
