// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class RefreshContainerAssetsRequest extends TeaModel {
    /**
     * <p>Specifies the Asset Type of the container to refresh. Valid values:</p>
     * <ul>
     * <li><strong>IMAGE</strong>: container image.</li>
     * <li><strong>CONTAINER</strong>: container.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>IMAGE</p>
     */
    @NameInMap("AssetType")
    public String assetType;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource directory folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static RefreshContainerAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        RefreshContainerAssetsRequest self = new RefreshContainerAssetsRequest();
        return TeaModel.build(map, self);
    }

    public RefreshContainerAssetsRequest setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }
    public String getAssetType() {
        return this.assetType;
    }

    public RefreshContainerAssetsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
