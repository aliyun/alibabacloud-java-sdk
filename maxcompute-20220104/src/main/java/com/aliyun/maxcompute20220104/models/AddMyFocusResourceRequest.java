// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class AddMyFocusResourceRequest extends TeaModel {
    /**
     * <p>The optional extended information saved with the focus entry. The console saves the region where the resource is located as a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("resExt")
    public String resExt;

    /**
     * <p>The name of the resource to focus on. Use the project name for projects and the quota name for quotas.</p>
     * 
     * <strong>example:</strong>
     * <p>example_project</p>
     */
    @NameInMap("resName")
    public String resName;

    /**
     * <p>The type of the resource to focus on. Use PROJECT for projects.</p>
     * 
     * <strong>example:</strong>
     * <p>PROJECT</p>
     */
    @NameInMap("resType")
    public String resType;

    public static AddMyFocusResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        AddMyFocusResourceRequest self = new AddMyFocusResourceRequest();
        return TeaModel.build(map, self);
    }

    public AddMyFocusResourceRequest setResExt(String resExt) {
        this.resExt = resExt;
        return this;
    }
    public String getResExt() {
        return this.resExt;
    }

    public AddMyFocusResourceRequest setResName(String resName) {
        this.resName = resName;
        return this;
    }
    public String getResName() {
        return this.resName;
    }

    public AddMyFocusResourceRequest setResType(String resType) {
        this.resType = resType;
        return this;
    }
    public String getResType() {
        return this.resType;
    }

}
