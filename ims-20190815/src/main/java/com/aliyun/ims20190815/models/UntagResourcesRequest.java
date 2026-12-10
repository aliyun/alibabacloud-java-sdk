// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class UntagResourcesRequest extends TeaModel {
    /**
     * <p>Specifies whether to remove all tags from the resources. Valid values:</p>
     * <ul>
     * <li>true: removes all tags.</li>
     * <li>false: does not remove all tags. This is the default value.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when TagKey is not specified in the request.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("All")
    public Boolean all;

    /**
     * <p>The resource ID.</p>
     * <p>Valid values of N: 1 to 50. If the resource type is user, the resource ID is the Resource Access Management (RAM) user ID.</p>
     * <blockquote>
     * <p>You must specify one of the ResourceId and ResourcePrincipalName parameters, but you cannot specify both.</p>
     * </blockquote>
     */
    @NameInMap("ResourceId")
    public java.util.List<String> resourceId;

    /**
     * <p>The resource name.</p>
     * <p>Valid values of N: 1 to 50. If the resource type is user, the resource name is the Resource Access Management (RAM) username.</p>
     * <blockquote>
     * <p>You must specify one of the ResourceId and ResourcePrincipalName parameters, but you cannot specify both.</p>
     * </blockquote>
     */
    @NameInMap("ResourcePrincipalName")
    public java.util.List<String> resourcePrincipalName;

    /**
     * <p>The resource type. Valid values:</p>
     * <ul>
     * <li>user: Resource Access Management (RAM) user.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The tag key of the resources.</p>
     * <p>Valid values of N: 1 to 20. The value of N must be consecutive.</p>
     */
    @NameInMap("TagKey")
    public java.util.List<String> tagKey;

    public static UntagResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        UntagResourcesRequest self = new UntagResourcesRequest();
        return TeaModel.build(map, self);
    }

    public UntagResourcesRequest setAll(Boolean all) {
        this.all = all;
        return this;
    }
    public Boolean getAll() {
        return this.all;
    }

    public UntagResourcesRequest setResourceId(java.util.List<String> resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public java.util.List<String> getResourceId() {
        return this.resourceId;
    }

    public UntagResourcesRequest setResourcePrincipalName(java.util.List<String> resourcePrincipalName) {
        this.resourcePrincipalName = resourcePrincipalName;
        return this;
    }
    public java.util.List<String> getResourcePrincipalName() {
        return this.resourcePrincipalName;
    }

    public UntagResourcesRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public UntagResourcesRequest setTagKey(java.util.List<String> tagKey) {
        this.tagKey = tagKey;
        return this;
    }
    public java.util.List<String> getTagKey() {
        return this.tagKey;
    }

}
