// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dts20200101.models;

import com.aliyun.tea.*;

public class PreCheckCreateGadOrderRequest extends TeaModel {
    /**
     * <p>The ID of the global active instance group.</p>
     * 
     * <strong>example:</strong>
     * <p>gad-bp1i99e8l7913****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the primary database.</p>
     * 
     * <strong>example:</strong>
     * <p>demo1</p>
     */
    @NameInMap("MasterDatabaseName")
    public String masterDatabaseName;

    /**
     * <p>The architecture type of the primary database. Valid values:</p>
     * <ul>
     * <li>1: replica set</li>
     * <li>2: sharded cluster</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MasterEngineArchType")
    public String masterEngineArchType;

    /**
     * <p>The shard account of the primary database.</p>
     * 
     * <strong>example:</strong>
     * <p>dts_shard_user</p>
     */
    @NameInMap("MasterShardAccountName")
    public String masterShardAccountName;

    /**
     * <p>The password of the shard account for the primary database.</p>
     * 
     * <strong>example:</strong>
     * <p>DtsShard****2026</p>
     */
    @NameInMap("MasterShardAccountPassword")
    public String masterShardAccountPassword;

    @NameInMap("OwnerId")
    public String ownerId;

    /**
     * <p>The region where the DTS instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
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
     * <p>rg-acfntftbiobqyky</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The name of the secondary database.</p>
     * 
     * <strong>example:</strong>
     * <p>demo1</p>
     */
    @NameInMap("SlaveDatabaseName")
    public String slaveDatabaseName;

    /**
     * <p>The instance ID of the secondary database.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-bp17562h64****</p>
     */
    @NameInMap("SlaveDbInstanceId")
    public String slaveDbInstanceId;

    /**
     * <p>The region of the secondary database instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("SlaveDbInstanceRegion")
    public String slaveDbInstanceRegion;

    /**
     * <p>The architecture type of the secondary database engine.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SlaveEngineArchType")
    public String slaveEngineArchType;

    public static PreCheckCreateGadOrderRequest build(java.util.Map<String, ?> map) throws Exception {
        PreCheckCreateGadOrderRequest self = new PreCheckCreateGadOrderRequest();
        return TeaModel.build(map, self);
    }

    public PreCheckCreateGadOrderRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public PreCheckCreateGadOrderRequest setMasterDatabaseName(String masterDatabaseName) {
        this.masterDatabaseName = masterDatabaseName;
        return this;
    }
    public String getMasterDatabaseName() {
        return this.masterDatabaseName;
    }

    public PreCheckCreateGadOrderRequest setMasterEngineArchType(String masterEngineArchType) {
        this.masterEngineArchType = masterEngineArchType;
        return this;
    }
    public String getMasterEngineArchType() {
        return this.masterEngineArchType;
    }

    public PreCheckCreateGadOrderRequest setMasterShardAccountName(String masterShardAccountName) {
        this.masterShardAccountName = masterShardAccountName;
        return this;
    }
    public String getMasterShardAccountName() {
        return this.masterShardAccountName;
    }

    public PreCheckCreateGadOrderRequest setMasterShardAccountPassword(String masterShardAccountPassword) {
        this.masterShardAccountPassword = masterShardAccountPassword;
        return this;
    }
    public String getMasterShardAccountPassword() {
        return this.masterShardAccountPassword;
    }

    public PreCheckCreateGadOrderRequest setOwnerId(String ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public String getOwnerId() {
        return this.ownerId;
    }

    public PreCheckCreateGadOrderRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public PreCheckCreateGadOrderRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public PreCheckCreateGadOrderRequest setSlaveDatabaseName(String slaveDatabaseName) {
        this.slaveDatabaseName = slaveDatabaseName;
        return this;
    }
    public String getSlaveDatabaseName() {
        return this.slaveDatabaseName;
    }

    public PreCheckCreateGadOrderRequest setSlaveDbInstanceId(String slaveDbInstanceId) {
        this.slaveDbInstanceId = slaveDbInstanceId;
        return this;
    }
    public String getSlaveDbInstanceId() {
        return this.slaveDbInstanceId;
    }

    public PreCheckCreateGadOrderRequest setSlaveDbInstanceRegion(String slaveDbInstanceRegion) {
        this.slaveDbInstanceRegion = slaveDbInstanceRegion;
        return this;
    }
    public String getSlaveDbInstanceRegion() {
        return this.slaveDbInstanceRegion;
    }

    public PreCheckCreateGadOrderRequest setSlaveEngineArchType(String slaveEngineArchType) {
        this.slaveEngineArchType = slaveEngineArchType;
        return this;
    }
    public String getSlaveEngineArchType() {
        return this.slaveEngineArchType;
    }

}
