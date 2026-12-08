// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class PrecheckResourceCountShrinkRequest extends TeaModel {
    /**
     * <p>The resource type. Optional. If not specified, no restriction is applied to the resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>ACS::ECS::Instance</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The tag resource matchers. Required. The list of rules used to match resources by tag. Each rule includes a key (the tag key), an operator (supports EQUAL for exact match of the tag key and value, KEY_EXIST for the existence of the tag key, and KEY_EXIST_NOT_EQUAL for the existence of the tag key with a mismatched value), and values (the list of tag values).</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TagResourceMatchers")
    public String tagResourceMatchersShrink;

    public static PrecheckResourceCountShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        PrecheckResourceCountShrinkRequest self = new PrecheckResourceCountShrinkRequest();
        return TeaModel.build(map, self);
    }

    public PrecheckResourceCountShrinkRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public PrecheckResourceCountShrinkRequest setTagResourceMatchersShrink(String tagResourceMatchersShrink) {
        this.tagResourceMatchersShrink = tagResourceMatchersShrink;
        return this;
    }
    public String getTagResourceMatchersShrink() {
        return this.tagResourceMatchersShrink;
    }

}
