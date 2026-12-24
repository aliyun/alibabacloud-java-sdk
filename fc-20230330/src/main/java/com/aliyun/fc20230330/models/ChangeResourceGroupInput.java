// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class ChangeResourceGroupInput extends TeaModel {
    /**
     * <p>The ID of the new resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-fxs0eyvcvb9s8ne</p>
     */
    @NameInMap("NewResourceGroupId")
    public String newResourceGroupId;

    /**
     * <p>The ID of the resource to be transferred.</p>
     * 
     * <strong>example:</strong>
     * <p>mpsttet-pkuwg0-gj-up-3634676511</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    /**
     * <p>The name of the resource type. For functions in Function Compute 3.0, the resource type is ALIYUN::FC::FUNCTION, which can be abbreviated as function.</p>
     * 
     * <strong>example:</strong>
     * <p>function</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    public static ChangeResourceGroupInput build(java.util.Map<String, ?> map) throws Exception {
        ChangeResourceGroupInput self = new ChangeResourceGroupInput();
        return TeaModel.build(map, self);
    }

    public ChangeResourceGroupInput setNewResourceGroupId(String newResourceGroupId) {
        this.newResourceGroupId = newResourceGroupId;
        return this;
    }
    public String getNewResourceGroupId() {
        return this.newResourceGroupId;
    }

    public ChangeResourceGroupInput setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public ChangeResourceGroupInput setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

}
