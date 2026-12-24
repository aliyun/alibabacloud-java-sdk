// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class DescribeLangfuseInstanceAttributeResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public DescribeLangfuseInstanceAttributeResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2FED790E-FB61-4721-8C1C-07C627FA5A19</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeLangfuseInstanceAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeLangfuseInstanceAttributeResponseBody self = new DescribeLangfuseInstanceAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeLangfuseInstanceAttributeResponseBody setData(DescribeLangfuseInstanceAttributeResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeLangfuseInstanceAttributeResponseBodyData getData() {
        return this.data;
    }

    public DescribeLangfuseInstanceAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones extends TeaModel {
        /**
         * <p>The vSwitch ID.</p>
         */
        @NameInMap("VSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones build(java.util.Map<String, ?> map) throws Exception {
            DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones self = new DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones();
            return TeaModel.build(map, self);
        }

        public DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeLangfuseInstanceAttributeResponseBodyData extends TeaModel {
        /**
         * <p>The name of the associated AI gateway instance. The format is cgw- followed by 16 hexadecimal characters. If no AI gateway is associated, an empty value is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>cgw-3f7a1c9e2b4d6058</p>
         */
        @NameInMap("AiGatewayInstanceName")
        public String aiGatewayInstanceName;

        /**
         * <p>The billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>POSTPAY</p>
         */
        @NameInMap("ChargeType")
        public String chargeType;

        /**
         * <p>The name of the ApsaraDB for ClickHouse database used by Langfuse.</p>
         * 
         * <strong>example:</strong>
         * <p>langfuse</p>
         */
        @NameInMap("ClickhouseDatabase")
        public String clickhouseDatabase;

        /**
         * <p>The ID of the ApsaraDB for ClickHouse instance used by the Langfuse instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cc-abcd1234</p>
         */
        @NameInMap("ClickhouseInstanceId")
        public String clickhouseInstanceId;

        /**
         * <p>The type of the ApsaraDB for ClickHouse instance used by Langfuse, such as Enterprise Edition or Community Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        @NameInMap("ClickhouseInstanceType")
        public String clickhouseInstanceType;

        /**
         * <p>The creation time of the cluster. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-09-14T08:14:48Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cc-bp100p4q1g9z3****</p>
         */
        @NameInMap("DBInstanceId")
        public String DBInstanceId;

        /**
         * <p>The zone deployment status of the cluster. Valid values:</p>
         * <ul>
         * <li>single_az: The server is deployed to the primary zone specified by ZoneId.</li>
         * <li>multi_az: The server is deployed to multiple zones specified by MultiZones.</li>
         * </ul>
         * <p>The keeper is always deployed to multiple zones specified by MultiZones.</p>
         * 
         * <strong>example:</strong>
         * <p>single_az</p>
         */
        @NameInMap("DeploySchema")
        public String deploySchema;

        /**
         * <p>The cluster description.</p>
         * 
         * <strong>example:</strong>
         * <p>Cluster test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Specifies whether registration through the Langfuse UI is disabled. Valid values:</p>
         * <ul>
         * <li>true: Registration is disabled.</li>
         * <li>false: Registration is allowed.
         * If this parameter is not specified, false is returned.</li>
         * </ul>
         */
        @NameInMap("DisableSignup")
        public Boolean disableSignup;

        /**
         * <p>Specifies whether logon with a username and password is disabled. Valid values:</p>
         * <ul>
         * <li>true: Logon with a username and password is disabled.</li>
         * <li>false: Logon with a username and password is allowed.
         * If this parameter is not specified, false is returned. After logon with a username and password is disabled, users can only log on through SSO.</li>
         * </ul>
         */
        @NameInMap("DisableUsernamePassword")
        public Boolean disableUsernamePassword;

        /**
         * <p>The engine type.</p>
         * 
         * <strong>example:</strong>
         * <p>clickhouse</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>The DPI engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>23.8</p>
         */
        @NameInMap("EngineVersion")
        public String engineVersion;

        /**
         * <p>The expiration time of the cluster. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
         * <blockquote>
         * <p>For pay-as-you-go clusters, no expiration time is available and an empty value is returned.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2024-04-17T08:14:48Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The instance class. Valid values:</p>
         * <ul>
         * <li>enterprise: Enterprise Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        @NameInMap("InstanceClass")
        public String instanceClass;

        /**
         * <p>The latest minor engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>23.8.1.41495_6</p>
         */
        @NameInMap("LatestEngineMinorVersion")
        public String latestEngineMinorVersion;

        /**
         * <p>The lock mode of the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("LockMode")
        public String lockMode;

        /**
         * <p>The reason why the cluster is locked.</p>
         * 
         * <strong>example:</strong>
         * <p>nolock</p>
         */
        @NameInMap("LockReason")
        public String lockReason;

        /**
         * <p>The type of the logon access endpoint, which determines whether the public endpoint or the VPC internal endpoint is used as the base URL for SSO callbacks. Valid values:</p>
         * <ul>
         * <li>public: The public endpoint.</li>
         * <li>vpc: The VPC internal endpoint.
         * If this parameter is not specified, public is returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("LoginEndpointType")
        public String loginEndpointType;

        /**
         * <p>The end time of the maintenance window.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00Z</p>
         */
        @NameInMap("MaintainEndTime")
        public String maintainEndTime;

        /**
         * <p>The start time of the maintenance window.</p>
         * 
         * <strong>example:</strong>
         * <p>11:00Z</p>
         */
        @NameInMap("MaintainStartTime")
        public String maintainStartTime;

        /**
         * <p>The multi-zone information.</p>
         */
        @NameInMap("MultiZones")
        public java.util.List<DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones> multiZones;

        /**
         * <p>The number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("NodeCount")
        public Long nodeCount;

        /**
         * <p>The region ID.</p>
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
         * <p>rg-acfmzygvt54****</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVATION</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The scheduled switchover time for the upgrade last requested by calling UpgradeLangfuseMinorVersion. Format: yyyy-MM-ddTHH:mm:ssZ (UTC). If no upgrade is scheduled, an empty value is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-10T05:00:00Z</p>
         */
        @NameInMap("UpgradeSwitchTime")
        public String upgradeSwitchTime;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf67ij56zm9x4uc6hmilg</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The ID of the virtual private cloud (VPC).</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-wz9duj8xd6r1gzhsg*****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeLangfuseInstanceAttributeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeLangfuseInstanceAttributeResponseBodyData self = new DescribeLangfuseInstanceAttributeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setAiGatewayInstanceName(String aiGatewayInstanceName) {
            this.aiGatewayInstanceName = aiGatewayInstanceName;
            return this;
        }
        public String getAiGatewayInstanceName() {
            return this.aiGatewayInstanceName;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setClickhouseDatabase(String clickhouseDatabase) {
            this.clickhouseDatabase = clickhouseDatabase;
            return this;
        }
        public String getClickhouseDatabase() {
            return this.clickhouseDatabase;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setClickhouseInstanceId(String clickhouseInstanceId) {
            this.clickhouseInstanceId = clickhouseInstanceId;
            return this;
        }
        public String getClickhouseInstanceId() {
            return this.clickhouseInstanceId;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setClickhouseInstanceType(String clickhouseInstanceType) {
            this.clickhouseInstanceType = clickhouseInstanceType;
            return this;
        }
        public String getClickhouseInstanceType() {
            return this.clickhouseInstanceType;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setDBInstanceId(String DBInstanceId) {
            this.DBInstanceId = DBInstanceId;
            return this;
        }
        public String getDBInstanceId() {
            return this.DBInstanceId;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setDeploySchema(String deploySchema) {
            this.deploySchema = deploySchema;
            return this;
        }
        public String getDeploySchema() {
            return this.deploySchema;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setDisableSignup(Boolean disableSignup) {
            this.disableSignup = disableSignup;
            return this;
        }
        public Boolean getDisableSignup() {
            return this.disableSignup;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setDisableUsernamePassword(Boolean disableUsernamePassword) {
            this.disableUsernamePassword = disableUsernamePassword;
            return this;
        }
        public Boolean getDisableUsernamePassword() {
            return this.disableUsernamePassword;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setEngineVersion(String engineVersion) {
            this.engineVersion = engineVersion;
            return this;
        }
        public String getEngineVersion() {
            return this.engineVersion;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setInstanceClass(String instanceClass) {
            this.instanceClass = instanceClass;
            return this;
        }
        public String getInstanceClass() {
            return this.instanceClass;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setLatestEngineMinorVersion(String latestEngineMinorVersion) {
            this.latestEngineMinorVersion = latestEngineMinorVersion;
            return this;
        }
        public String getLatestEngineMinorVersion() {
            return this.latestEngineMinorVersion;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setLockMode(String lockMode) {
            this.lockMode = lockMode;
            return this;
        }
        public String getLockMode() {
            return this.lockMode;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setLockReason(String lockReason) {
            this.lockReason = lockReason;
            return this;
        }
        public String getLockReason() {
            return this.lockReason;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setLoginEndpointType(String loginEndpointType) {
            this.loginEndpointType = loginEndpointType;
            return this;
        }
        public String getLoginEndpointType() {
            return this.loginEndpointType;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setMaintainEndTime(String maintainEndTime) {
            this.maintainEndTime = maintainEndTime;
            return this;
        }
        public String getMaintainEndTime() {
            return this.maintainEndTime;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setMaintainStartTime(String maintainStartTime) {
            this.maintainStartTime = maintainStartTime;
            return this;
        }
        public String getMaintainStartTime() {
            return this.maintainStartTime;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setMultiZones(java.util.List<DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones> multiZones) {
            this.multiZones = multiZones;
            return this;
        }
        public java.util.List<DescribeLangfuseInstanceAttributeResponseBodyDataMultiZones> getMultiZones() {
            return this.multiZones;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setNodeCount(Long nodeCount) {
            this.nodeCount = nodeCount;
            return this;
        }
        public Long getNodeCount() {
            return this.nodeCount;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setUpgradeSwitchTime(String upgradeSwitchTime) {
            this.upgradeSwitchTime = upgradeSwitchTime;
            return this;
        }
        public String getUpgradeSwitchTime() {
            return this.upgradeSwitchTime;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribeLangfuseInstanceAttributeResponseBodyData setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
