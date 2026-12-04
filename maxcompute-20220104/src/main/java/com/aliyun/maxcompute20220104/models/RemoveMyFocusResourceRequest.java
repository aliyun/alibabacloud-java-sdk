// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveMyFocusResourceRequest extends TeaModel {
    /**
     * <p>The name of the project or quota to unwatch.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_project</p>
     */
    @NameInMap("resName")
    public String resName;

    /**
     * <p>The type of the resource to unwatch. Use PROJECT for projects.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PROJECT</p>
     */
    @NameInMap("resType")
    public String resType;

    public static RemoveMyFocusResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveMyFocusResourceRequest self = new RemoveMyFocusResourceRequest();
        return TeaModel.build(map, self);
    }

    public RemoveMyFocusResourceRequest setResName(String resName) {
        this.resName = resName;
        return this;
    }
    public String getResName() {
        return this.resName;
    }

    public RemoveMyFocusResourceRequest setResType(String resType) {
        this.resType = resType;
        return this;
    }
    public String getResType() {
        return this.resType;
    }

}
