// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class BatchAddRgToSdnRequest extends TeaModel {
    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-363353****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The region of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("OfficeSiteRegion")
    public String officeSiteRegion;

    /**
     * <p>The list of resource group IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;rg-cyo0il2pzge1***&quot;]</p>
     */
    @NameInMap("ResourceGroupIdJsonList")
    public String resourceGroupIdJsonList;

    /**
     * <p>The list of resource group names.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Test resource group&quot;]</p>
     */
    @NameInMap("ResourceGroupNameJsonList")
    public String resourceGroupNameJsonList;

    public static BatchAddRgToSdnRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchAddRgToSdnRequest self = new BatchAddRgToSdnRequest();
        return TeaModel.build(map, self);
    }

    public BatchAddRgToSdnRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public BatchAddRgToSdnRequest setOfficeSiteRegion(String officeSiteRegion) {
        this.officeSiteRegion = officeSiteRegion;
        return this;
    }
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

    public BatchAddRgToSdnRequest setResourceGroupIdJsonList(String resourceGroupIdJsonList) {
        this.resourceGroupIdJsonList = resourceGroupIdJsonList;
        return this;
    }
    public String getResourceGroupIdJsonList() {
        return this.resourceGroupIdJsonList;
    }

    public BatchAddRgToSdnRequest setResourceGroupNameJsonList(String resourceGroupNameJsonList) {
        this.resourceGroupNameJsonList = resourceGroupNameJsonList;
        return this;
    }
    public String getResourceGroupNameJsonList() {
        return this.resourceGroupNameJsonList;
    }

}
