// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageCriteriaRequest extends TeaModel {
    /**
     * <p>The filter scenario. When set to IMAGE_ASSET, returns the risk level and repository namespace filter options for the image asset list.</p>
     * 
     * <strong>example:</strong>
     * <p>IMAGE_ASSET</p>
     */
    @NameInMap("CriteriaScene")
    public String criteriaScene;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The fuzzy match value entered when querying images.</p>
     * <blockquote>
     * <p>This parameter supports fuzzy queries for image IDs, image tags, image instance IDs, image repository names, image repository IDs, image repository namespaces, image regions, image digests, and image repository types.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>525</p>
     */
    @NameInMap("Value")
    public String value;

    public static DescribeImageCriteriaRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageCriteriaRequest self = new DescribeImageCriteriaRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageCriteriaRequest setCriteriaScene(String criteriaScene) {
        this.criteriaScene = criteriaScene;
        return this;
    }
    public String getCriteriaScene() {
        return this.criteriaScene;
    }

    public DescribeImageCriteriaRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeImageCriteriaRequest setValue(String value) {
        this.value = value;
        return this;
    }
    public String getValue() {
        return this.value;
    }

}
