// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageRequest extends TeaModel {
    /**
     * <p>The ID of the Container Registry Enterprise Edition instance. The ID is in the cri-xxx format.</p>
     * <blockquote>
     * <p>You can obtain the instance ID by calling the ListInstance operation of Container Registry. The SAS asset ID returned by DescribeImageInstances is not applicable to this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cri-hfs6gaawhyu6****</p>
     */
    @NameInMap("ImageInstanceId")
    public String imageInstanceId;

    /**
     * <p>The region ID of the Container Registry Enterprise Enterprise instance.</p>
     * <blockquote>
     * <p>The region ID must be the same as the region where the Enterprise Enterprise instance specified by ImageInstanceId is deployed, such as cn-hangzhou.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("ImageRegionId")
    public String imageRegionId;

    /**
     * <p>The ID of the Container Registry Enterprise Edition repository. The ID is in the crr-xxx format.</p>
     * <blockquote>
     * <p>You can obtain the repository ID by calling the ListRepository operation of Container Registry. The repository ID returned by DescribeImageInstances is not applicable to this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>crr-7i88t7lx3fmf****</p>
     */
    @NameInMap("ImageRepoId")
    public String imageRepoId;

    /**
     * <p>The tag of the image in the Container Registry Enterprise Edition repository.</p>
     * <blockquote>
     * <p>You can obtain the image tag by calling the ListRepoTag operation of Container Registry. The server verifies that the tag exists in the specified repository.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1.8.0.15</p>
     */
    @NameInMap("ImageTag")
    public String imageTag;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeImageRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageRequest self = new DescribeImageRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageRequest setImageInstanceId(String imageInstanceId) {
        this.imageInstanceId = imageInstanceId;
        return this;
    }
    public String getImageInstanceId() {
        return this.imageInstanceId;
    }

    public DescribeImageRequest setImageRegionId(String imageRegionId) {
        this.imageRegionId = imageRegionId;
        return this;
    }
    public String getImageRegionId() {
        return this.imageRegionId;
    }

    public DescribeImageRequest setImageRepoId(String imageRepoId) {
        this.imageRepoId = imageRepoId;
        return this;
    }
    public String getImageRepoId() {
        return this.imageRepoId;
    }

    public DescribeImageRequest setImageTag(String imageTag) {
        this.imageTag = imageTag;
        return this;
    }
    public String getImageTag() {
        return this.imageTag;
    }

    public DescribeImageRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
