// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyDBProxyRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable or disable the database proxy. Valid values:</p>
     * <ul>
     * <li><strong>Startup</strong>: Enables the proxy service.</li>
     * <li><strong>Shutdown</strong>: Disables the proxy service.</li>
     * <li><strong>Modify</strong>: Modifies the proxy service.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Startup</p>
     */
    @NameInMap("ConfigDBProxyService")
    public String configDBProxyService;

    /**
     * <p>The instance ID. You can call the DescribeDBInstances operation to query the instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf6wjk5****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and does not need to be configured.</p>
     * 
     * <strong>example:</strong>
     * <p>normal</p>
     */
    @NameInMap("DBProxyEngineType")
    public String DBProxyEngineType;

    /**
     * <p>The number of proxy instances to enable. Valid values: <strong>1</strong> to <strong>16</strong>. Default value: <strong>1</strong>.</p>
     * <blockquote>
     * <p>More proxy instances can process more requests. You can check the load of the proxy instances based on monitoring data and then adjust the Settings to an appropriate number of proxy instances.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DBProxyInstanceNum")
    public String DBProxyInstanceNum;

    /**
     * <p>The type of the database proxy instance. Valid values:</p>
     * <ul>
     * <li><strong>common</strong>: general-purpose database proxy</li>
     * <li><strong>exclusive</strong>: dedicated database proxy (default)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>exclusive</p>
     */
    @NameInMap("DBProxyInstanceType")
    public String DBProxyInstanceType;

    /**
     * <p>The list of proxy nodes.</p>
     */
    @NameInMap("DBProxyNodes")
    public java.util.List<ModifyDBProxyRequestDBProxyNodes> DBProxyNodes;

    /**
     * <p>The network type of the instance. Only VPC is supported. Valid value: <strong>VPC</strong>.</p>
     * <blockquote>
     * <p>This parameter is required when you enable the database proxy.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>VPC</p>
     */
    @NameInMap("InstanceNetworkType")
    public String instanceNetworkType;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>Specifies whether to enable connection keep-alive. Valid values:</p>
     * <ul>
     * <li><strong>Enabled</strong>: Enables connection keep-alive.</li>
     * <li><strong>Disabled</strong>: Disables connection keep-alive.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>Only ApsaraDB RDS for MySQL supports this parameter.</li>
     * <li>When you modify the connection keep-alive status, set <strong>ConfigDBProxyService</strong> to <strong>Modify</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Disabled</p>
     */
    @NameInMap("PersistentConnectionStatus")
    public String persistentConnectionStatus;

    /**
     * <p>The region ID. You can call the DescribeRegions operation to query the region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmy****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The ID of the VPC to which the instance belongs. You can invoke the DescribeDBInstanceAttribute operation to query the VPC ID.</p>
     * <blockquote>
     * <p>This parameter is required when you enable the database proxy.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vpc-****</p>
     */
    @NameInMap("VPCId")
    public String VPCId;

    /**
     * <p>The ID of the vSwitch to which the instance belongs. You can invoke the DescribeDBInstanceAttribute operation to query the vSwitch ID.</p>
     * <blockquote>
     * <p>This parameter is required when you enable the database proxy.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vsw-****</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    public static ModifyDBProxyRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDBProxyRequest self = new ModifyDBProxyRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDBProxyRequest setConfigDBProxyService(String configDBProxyService) {
        this.configDBProxyService = configDBProxyService;
        return this;
    }
    public String getConfigDBProxyService() {
        return this.configDBProxyService;
    }

    public ModifyDBProxyRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyDBProxyRequest setDBProxyEngineType(String DBProxyEngineType) {
        this.DBProxyEngineType = DBProxyEngineType;
        return this;
    }
    public String getDBProxyEngineType() {
        return this.DBProxyEngineType;
    }

    public ModifyDBProxyRequest setDBProxyInstanceNum(String DBProxyInstanceNum) {
        this.DBProxyInstanceNum = DBProxyInstanceNum;
        return this;
    }
    public String getDBProxyInstanceNum() {
        return this.DBProxyInstanceNum;
    }

    public ModifyDBProxyRequest setDBProxyInstanceType(String DBProxyInstanceType) {
        this.DBProxyInstanceType = DBProxyInstanceType;
        return this;
    }
    public String getDBProxyInstanceType() {
        return this.DBProxyInstanceType;
    }

    public ModifyDBProxyRequest setDBProxyNodes(java.util.List<ModifyDBProxyRequestDBProxyNodes> DBProxyNodes) {
        this.DBProxyNodes = DBProxyNodes;
        return this;
    }
    public java.util.List<ModifyDBProxyRequestDBProxyNodes> getDBProxyNodes() {
        return this.DBProxyNodes;
    }

    public ModifyDBProxyRequest setInstanceNetworkType(String instanceNetworkType) {
        this.instanceNetworkType = instanceNetworkType;
        return this;
    }
    public String getInstanceNetworkType() {
        return this.instanceNetworkType;
    }

    public ModifyDBProxyRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyDBProxyRequest setPersistentConnectionStatus(String persistentConnectionStatus) {
        this.persistentConnectionStatus = persistentConnectionStatus;
        return this;
    }
    public String getPersistentConnectionStatus() {
        return this.persistentConnectionStatus;
    }

    public ModifyDBProxyRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyDBProxyRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModifyDBProxyRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifyDBProxyRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifyDBProxyRequest setVPCId(String VPCId) {
        this.VPCId = VPCId;
        return this;
    }
    public String getVPCId() {
        return this.VPCId;
    }

    public ModifyDBProxyRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public static class ModifyDBProxyRequestDBProxyNodes extends TeaModel {
        /**
         * <p>The number of CPU cores for the node. Valid values: <strong>1</strong> to <strong>16</strong>.</p>
         * <blockquote>
         * <p>This parameter is required when you specify <strong>DBProxyNodes</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("cpuCores")
        public String cpuCores;

        /**
         * <p>The number of proxy nodes in the zone. Valid values: <strong>1</strong> to <strong>2</strong>.</p>
         * <blockquote>
         * <p>This parameter is required when you specify <strong>DBProxyNodes</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("nodeCounts")
        public String nodeCounts;

        /**
         * <p>The zone ID of the node.</p>
         * <blockquote>
         * <p>This parameter is required when you specify <strong>DBProxyNodes</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-c</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static ModifyDBProxyRequestDBProxyNodes build(java.util.Map<String, ?> map) throws Exception {
            ModifyDBProxyRequestDBProxyNodes self = new ModifyDBProxyRequestDBProxyNodes();
            return TeaModel.build(map, self);
        }

        public ModifyDBProxyRequestDBProxyNodes setCpuCores(String cpuCores) {
            this.cpuCores = cpuCores;
            return this;
        }
        public String getCpuCores() {
            return this.cpuCores;
        }

        public ModifyDBProxyRequestDBProxyNodes setNodeCounts(String nodeCounts) {
            this.nodeCounts = nodeCounts;
            return this;
        }
        public String getNodeCounts() {
            return this.nodeCounts;
        }

        public ModifyDBProxyRequestDBProxyNodes setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
