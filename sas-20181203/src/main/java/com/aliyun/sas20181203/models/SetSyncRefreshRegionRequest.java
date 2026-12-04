// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetSyncRefreshRegionRequest extends TeaModel {
    /**
     * <p>The access type of the multi-cloud site. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: No default site is set. You can select this option.</li>
     * <li><strong>1</strong>: The current site is already the default site.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DefaultRegion")
    public Integer defaultRegion;

    /**
     * <p>The list of regions to synchronize for the current site.</p>
     */
    @NameInMap("RegionIds")
    public java.util.List<String> regionIds;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The cloud asset vendor. Valid values:</p>
     * <ul>
     * <li><strong>Tencent</strong>: Tencent Cloud</li>
     * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud</li>
     * <li><strong>Azure</strong>: Azure</li>
     * <li><strong>AWS</strong>: AWS</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Tencent</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    public static SetSyncRefreshRegionRequest build(java.util.Map<String, ?> map) throws Exception {
        SetSyncRefreshRegionRequest self = new SetSyncRefreshRegionRequest();
        return TeaModel.build(map, self);
    }

    public SetSyncRefreshRegionRequest setDefaultRegion(Integer defaultRegion) {
        this.defaultRegion = defaultRegion;
        return this;
    }
    public Integer getDefaultRegion() {
        return this.defaultRegion;
    }

    public SetSyncRefreshRegionRequest setRegionIds(java.util.List<String> regionIds) {
        this.regionIds = regionIds;
        return this;
    }
    public java.util.List<String> getRegionIds() {
        return this.regionIds;
    }

    public SetSyncRefreshRegionRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public SetSyncRefreshRegionRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

}
