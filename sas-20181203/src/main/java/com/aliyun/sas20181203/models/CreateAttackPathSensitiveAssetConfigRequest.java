// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateAttackPathSensitiveAssetConfigRequest extends TeaModel {
    /**
     * <p>The list of cloud assets.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("AttackPathAssetList")
    public java.util.List<CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList> attackPathAssetList;

    /**
     * <p>The configuration type. Valid values:</p>
     * <ul>
     * <li>asset_instance: asset.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>asset_instance</p>
     */
    @NameInMap("ConfigType")
    public String configType;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CreateAttackPathSensitiveAssetConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAttackPathSensitiveAssetConfigRequest self = new CreateAttackPathSensitiveAssetConfigRequest();
        return TeaModel.build(map, self);
    }

    public CreateAttackPathSensitiveAssetConfigRequest setAttackPathAssetList(java.util.List<CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList> attackPathAssetList) {
        this.attackPathAssetList = attackPathAssetList;
        return this;
    }
    public java.util.List<CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList> getAttackPathAssetList() {
        return this.attackPathAssetList;
    }

    public CreateAttackPathSensitiveAssetConfigRequest setConfigType(String configType) {
        this.configType = configType;
        return this;
    }
    public String getConfigType() {
        return this.configType;
    }

    public CreateAttackPathSensitiveAssetConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList extends TeaModel {
        /**
         * <p>The subtype of the cloud asset.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> operation to query the subtype of the cloud asset.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The type of the cloud asset.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> operation to query the type of the cloud asset.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>17</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>Instance ID of the cloud asset instance.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> operation to query instance ID of the cloud asset instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>i-8vb0e8qdaj0yyxjo****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region ID of the cloud asset instance.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> operation to query the region ID of the cloud asset instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The vendor of the cloud asset.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> operation to query the vendor of the cloud asset.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList build(java.util.Map<String, ?> map) throws Exception {
            CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList self = new CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList();
            return TeaModel.build(map, self);
        }

        public CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateAttackPathSensitiveAssetConfigRequestAttackPathAssetList setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

}
