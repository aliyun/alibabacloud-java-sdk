// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class GetSupabaseProjectResponseBody extends TeaModel {
    /**
     * <p>The automatic pause time.</p>
     * 
     * <strong>example:</strong>
     * <p>0.5</p>
     */
    @NameInMap("AppliedIdleTimeHours")
    public String appliedIdleTimeHours;

    /**
     * <p>Indicates whether the <strong>auto-pause and resume</strong> feature is enabled. Valid values:</p>
     * <ul>
     * <li>true: enabled. After this feature is enabled, Supabase automatically pauses and resumes the instance based on traffic.</li>
     * <li>false: disabled. After this feature is disabled, the auto-pause and resume feature of Supabase is turned off.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoScale")
    public String autoScale;

    /**
     * <p>The time when the instance was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2019-09-08T16:00:00Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The database whitelist.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1,100.64.XX.XX/10</p>
     */
    @NameInMap("DBSecurityIpList")
    public String DBSecurityIpList;

    /**
     * <p>The password for the Supabase Dashboard. This parameter is not used.</p>
     * 
     * <strong>example:</strong>
     * <p>xxpassword</p>
     */
    @NameInMap("DashboardPassword")
    public String dashboardPassword;

    /**
     * <p>The username for the Supabase Dashboard. This parameter is not used.</p>
     * 
     * <strong>example:</strong>
     * <p>username</p>
     */
    @NameInMap("DashboardUserName")
    public String dashboardUserName;

    /**
     * <p>The performance level (PL) of the cloud disk. Valid values:</p>
     * <ul>
     * <li>PL0</li>
     * <li>PL1</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PL0</p>
     */
    @NameInMap("DiskPerformanceLevel")
    public String diskPerformanceLevel;

    /**
     * <p>The upper limit of the dynamic elastic capacity. Unit: CU.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("ElasticMaxCu")
    public Double elasticMaxCu;

    /**
     * <p>The lower limit of the dynamic elastic capacity. Unit: CU.</p>
     * 
     * <strong>example:</strong>
     * <p>1.5</p>
     */
    @NameInMap("ElasticMinCu")
    public Double elasticMinCu;

    /**
     * <p>Indicates whether dynamic elastic scaling is enabled for the instance. A value of true indicates that dynamic elastic scaling is enabled, and a value of false indicates that dynamic elastic scaling is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableDynamicElastic")
    public Boolean enableDynamicElastic;

    /**
     * <p>Indicates whether high availability is enabled for the instance. A value of true indicates that high availability is enabled, and a value of false indicates that high availability is disabled. This field is omitted when the status cannot be obtained.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableHA")
    public Boolean enableHA;

    /**
     * <p>Indicates whether the multi-tenant mode is enabled for the instance. A value of true indicates that the mode is enabled, and a value of false indicates that the mode is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableMultiTenant")
    public Boolean enableMultiTenant;

    /**
     * <p>The type of the database engine.</p>
     * 
     * <strong>example:</strong>
     * <p>postgres</p>
     */
    @NameInMap("Engine")
    public String engine;

    /**
     * <p>The DPI engine version.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("EngineVersion")
    public String engineVersion;

    /**
     * <p>The ID of the elastic network interface controller (NIC).</p>
     * 
     * <strong>example:</strong>
     * <p>eni-xxxxxx</p>
     */
    @NameInMap("Eni")
    public String eni;

    /**
     * <p>The current version of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>v1.0.3</p>
     */
    @NameInMap("InstanceVersion")
    public String instanceVersion;

    /**
     * <p>Indicates whether the project is a lightweight project.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Lightweight")
    public String lightweight;

    /**
     * <p>The billing method. Valid values:</p>
     * <ul>
     * <li>POSTPAY: pay-as-you-go.</li>
     * <li>PREPAY: subscription.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>POSTPAY</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The internal network connection string for the Supabase Dashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.0.11</p>
     */
    @NameInMap("PrivateConnectUrl")
    public String privateConnectUrl;

    /**
     * <p>The detailed description of the Supabase project.</p>
     * 
     * <strong>example:</strong>
     * <p>for-test-project</p>
     */
    @NameInMap("ProjectDescription")
    public String projectDescription;

    /**
     * <p>The instance ID of the Supabase instance.</p>
     * 
     * <strong>example:</strong>
     * <p>sbp-545434</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The name of the Supabase project.</p>
     * 
     * <strong>example:</strong>
     * <p>supabase_project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The specifications of the Supabase instance.</p>
     * 
     * <strong>example:</strong>
     * <p>1C1G</p>
     */
    @NameInMap("ProjectSpec")
    public String projectSpec;

    /**
     * <p>The public network connection string for the Supabase Dashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>10.154.11.10</p>
     */
    @NameInMap("PublicConnectUrl")
    public String publicConnectUrl;

    /**
     * <p>The region ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86912.html">DescribeRegions</a> operation to query available region IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The IP addresses in the IP whitelist, separated by commas.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("SecurityIpList")
    public String securityIpList;

    /**
     * <p>The status of the Supabase instance.</p>
     * 
     * <strong>example:</strong>
     * <p>running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The size of the storage space. Unit: GB.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("StorageSize")
    public Long storageSize;

    /**
     * <p>The storage type. Valid values:</p>
     * <ul>
     * <li><strong>cloud_essd_pl0</strong></li>
     * <li><strong>cloud_essd_pl1</strong></li>
     * <li><strong>cloud_essd_pl2</strong></li>
     * <li><strong>cloud_essd_pl3</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cloud_essd_pl0</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The vSwitch ID. This parameter is required if the VPC ID is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1cpq8mr64paltkb****</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The VPC ID.</p>
     * <blockquote>
     * <ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/208327.html">DescribeRdsVpcs</a> operation to query available VPC IDs.</li>
     * <li>This parameter is required.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp*******************</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The zone ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86912.html">DescribeRegions</a> operation to query available zone IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-i</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static GetSupabaseProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSupabaseProjectResponseBody self = new GetSupabaseProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSupabaseProjectResponseBody setAppliedIdleTimeHours(String appliedIdleTimeHours) {
        this.appliedIdleTimeHours = appliedIdleTimeHours;
        return this;
    }
    public String getAppliedIdleTimeHours() {
        return this.appliedIdleTimeHours;
    }

    public GetSupabaseProjectResponseBody setAutoScale(String autoScale) {
        this.autoScale = autoScale;
        return this;
    }
    public String getAutoScale() {
        return this.autoScale;
    }

    public GetSupabaseProjectResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetSupabaseProjectResponseBody setDBSecurityIpList(String DBSecurityIpList) {
        this.DBSecurityIpList = DBSecurityIpList;
        return this;
    }
    public String getDBSecurityIpList() {
        return this.DBSecurityIpList;
    }

    public GetSupabaseProjectResponseBody setDashboardPassword(String dashboardPassword) {
        this.dashboardPassword = dashboardPassword;
        return this;
    }
    public String getDashboardPassword() {
        return this.dashboardPassword;
    }

    public GetSupabaseProjectResponseBody setDashboardUserName(String dashboardUserName) {
        this.dashboardUserName = dashboardUserName;
        return this;
    }
    public String getDashboardUserName() {
        return this.dashboardUserName;
    }

    public GetSupabaseProjectResponseBody setDiskPerformanceLevel(String diskPerformanceLevel) {
        this.diskPerformanceLevel = diskPerformanceLevel;
        return this;
    }
    public String getDiskPerformanceLevel() {
        return this.diskPerformanceLevel;
    }

    public GetSupabaseProjectResponseBody setElasticMaxCu(Double elasticMaxCu) {
        this.elasticMaxCu = elasticMaxCu;
        return this;
    }
    public Double getElasticMaxCu() {
        return this.elasticMaxCu;
    }

    public GetSupabaseProjectResponseBody setElasticMinCu(Double elasticMinCu) {
        this.elasticMinCu = elasticMinCu;
        return this;
    }
    public Double getElasticMinCu() {
        return this.elasticMinCu;
    }

    public GetSupabaseProjectResponseBody setEnableDynamicElastic(Boolean enableDynamicElastic) {
        this.enableDynamicElastic = enableDynamicElastic;
        return this;
    }
    public Boolean getEnableDynamicElastic() {
        return this.enableDynamicElastic;
    }

    public GetSupabaseProjectResponseBody setEnableHA(Boolean enableHA) {
        this.enableHA = enableHA;
        return this;
    }
    public Boolean getEnableHA() {
        return this.enableHA;
    }

    public GetSupabaseProjectResponseBody setEnableMultiTenant(Boolean enableMultiTenant) {
        this.enableMultiTenant = enableMultiTenant;
        return this;
    }
    public Boolean getEnableMultiTenant() {
        return this.enableMultiTenant;
    }

    public GetSupabaseProjectResponseBody setEngine(String engine) {
        this.engine = engine;
        return this;
    }
    public String getEngine() {
        return this.engine;
    }

    public GetSupabaseProjectResponseBody setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }
    public String getEngineVersion() {
        return this.engineVersion;
    }

    public GetSupabaseProjectResponseBody setEni(String eni) {
        this.eni = eni;
        return this;
    }
    public String getEni() {
        return this.eni;
    }

    public GetSupabaseProjectResponseBody setInstanceVersion(String instanceVersion) {
        this.instanceVersion = instanceVersion;
        return this;
    }
    public String getInstanceVersion() {
        return this.instanceVersion;
    }

    public GetSupabaseProjectResponseBody setLightweight(String lightweight) {
        this.lightweight = lightweight;
        return this;
    }
    public String getLightweight() {
        return this.lightweight;
    }

    public GetSupabaseProjectResponseBody setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public GetSupabaseProjectResponseBody setPrivateConnectUrl(String privateConnectUrl) {
        this.privateConnectUrl = privateConnectUrl;
        return this;
    }
    public String getPrivateConnectUrl() {
        return this.privateConnectUrl;
    }

    public GetSupabaseProjectResponseBody setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
        return this;
    }
    public String getProjectDescription() {
        return this.projectDescription;
    }

    public GetSupabaseProjectResponseBody setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public GetSupabaseProjectResponseBody setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public GetSupabaseProjectResponseBody setProjectSpec(String projectSpec) {
        this.projectSpec = projectSpec;
        return this;
    }
    public String getProjectSpec() {
        return this.projectSpec;
    }

    public GetSupabaseProjectResponseBody setPublicConnectUrl(String publicConnectUrl) {
        this.publicConnectUrl = publicConnectUrl;
        return this;
    }
    public String getPublicConnectUrl() {
        return this.publicConnectUrl;
    }

    public GetSupabaseProjectResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetSupabaseProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSupabaseProjectResponseBody setSecurityIpList(String securityIpList) {
        this.securityIpList = securityIpList;
        return this;
    }
    public String getSecurityIpList() {
        return this.securityIpList;
    }

    public GetSupabaseProjectResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetSupabaseProjectResponseBody setStorageSize(Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }
    public Long getStorageSize() {
        return this.storageSize;
    }

    public GetSupabaseProjectResponseBody setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public GetSupabaseProjectResponseBody setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public GetSupabaseProjectResponseBody setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public GetSupabaseProjectResponseBody setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
