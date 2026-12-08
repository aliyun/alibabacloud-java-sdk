// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateSupabaseProjectRequest extends TeaModel {
    /**
     * <p>The initial password of the account.</p>
     * <p>Password rules:</p>
     * <ul>
     * <li>The password must be 8 to 32 characters in length.</li>
     * <li>The password must contain at least three of the following character types: uppercase letters, lowercase letters, digits, and special characters.</li>
     * <li>Supported special characters include !@#$%^&amp;*()_+-=.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestPassword123!</p>
     */
    @NameInMap("AccountPassword")
    public String accountPassword;

    /**
     * <p>Specifies whether to enable auto-start and auto-stop. If you do not specify this parameter, the default value is false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoScale")
    public Boolean autoScale;

    /**
     * <p>The ID of the backup set.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/3064623.html">ListSupabaseDataBackups</a> operation to query the IDs of all backup sets under the target Supabase project.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2176307784</p>
     */
    @NameInMap("BackupId")
    public String backupId;

    /**
     * <p>The idempotency token. It is used to ensure that repeated requests do not trigger the same operation multiple times.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The optional creation parameters. The default value is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("CreateOptions")
    public String createOptions;

    /**
     * <p>The performance level of the cloud disk. If you do not specify this parameter, the default value is PL0.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>PL0</li>
     * <li>PL1</li>
     * <li>PL2</li>
     * <li>PL3</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PL0</p>
     */
    @NameInMap("DiskPerformanceLevel")
    public String diskPerformanceLevel;

    /**
     * <p>Specifies whether to enable the schema multi-tenant mode. Valid values: true: enables the mode. false: disables the mode. If you do not specify this parameter, the original single-tenant creation behavior is retained.</p>
     */
    @NameInMap("EnableMultiTenant")
    public Boolean enableMultiTenant;

    /**
     * <p>The DPI engine version. If you do not specify this parameter, the default value is PG15. PostgreSQL 17 and later versions support the data sandbox (branch) feature.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>PG15: PostgreSQL 15.</li>
     * <li>PG17: PostgreSQL 17, which supports the data sandbox feature.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PG15</p>
     */
    @NameInMap("EngineVersion")
    public String engineVersion;

    /**
     * <p>Specifies whether the project is the lightweight edition.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Lightweight")
    public Boolean lightweight;

    /**
     * <p>The billing method. If you do not specify this parameter, the default value is Free.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>Free: the free billing method.</li>
     * <li>Postpaid: pay-as-you-go.</li>
     * <li>Prepaid: subscription.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Free</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The unit of the subscription duration. This parameter takes effect only when PayType is set to PrePay. If you do not specify this parameter, the default value is Month.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>Month: months.</li>
     * <li>Year: years.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("Period")
    public String period;

    /**
     * <p>The name of the Supabase project.</p>
     * <p>Naming rules:</p>
     * <ul>
     * <li>The name must be 1 to 128 characters in length.</li>
     * <li>The name can contain only letters, digits, hyphens (-), and underscores (_).</li>
     * <li>The name must start with a letter or an underscore (_).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>supabase_demo</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The specifications of the Supabase project. The free billing method uses the free specifications. For paid billing methods, the specifications must be the same as those available in the console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2C4G</p>
     */
    @NameInMap("ProjectSpec")
    public String projectSpec;

    /**
     * <p>The region ID. Specifies the region where the query or operation is performed.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The IP address whitelist. Separate multiple IP addresses or CIDR blocks with commas (,). If you do not specify this parameter, the default value 0.0.0.0/0 is used.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0.0.0.0/0</p>
     */
    @NameInMap("SecurityIPList")
    public String securityIPList;

    /**
     * <p>The ID of the Supabase project to which the backup set belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>spb-xxxxxxxx</p>
     */
    @NameInMap("SrcProjectId")
    public String srcProjectId;

    /**
     * <p>The storage capacity. Unit: GB. If you do not specify this parameter for a non-free billing method, the default value is 1 GB.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("StorageSize")
    public Long storageSize;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<CreateSupabaseProjectRequestTags> tags;

    /**
     * <p>The subscription duration of the resource. This parameter takes effect only when PayType is set to PrePay. If you do not specify this parameter, the default value is 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UsedTime")
    public String usedTime;

    /**
     * <p>The vSwitch ID. This parameter is required, and the zone of the vSwitch must be the same as the value of ZoneId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1234567890</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The ID of the virtual private cloud (VPC). This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1234567890</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The zone ID. The zone of the vSwitch specified by VSwitchId must be the same as the value of this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-i</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateSupabaseProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSupabaseProjectRequest self = new CreateSupabaseProjectRequest();
        return TeaModel.build(map, self);
    }

    public CreateSupabaseProjectRequest setAccountPassword(String accountPassword) {
        this.accountPassword = accountPassword;
        return this;
    }
    public String getAccountPassword() {
        return this.accountPassword;
    }

    public CreateSupabaseProjectRequest setAutoScale(Boolean autoScale) {
        this.autoScale = autoScale;
        return this;
    }
    public Boolean getAutoScale() {
        return this.autoScale;
    }

    public CreateSupabaseProjectRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }
    public String getBackupId() {
        return this.backupId;
    }

    public CreateSupabaseProjectRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateSupabaseProjectRequest setCreateOptions(String createOptions) {
        this.createOptions = createOptions;
        return this;
    }
    public String getCreateOptions() {
        return this.createOptions;
    }

    public CreateSupabaseProjectRequest setDiskPerformanceLevel(String diskPerformanceLevel) {
        this.diskPerformanceLevel = diskPerformanceLevel;
        return this;
    }
    public String getDiskPerformanceLevel() {
        return this.diskPerformanceLevel;
    }

    public CreateSupabaseProjectRequest setEnableMultiTenant(Boolean enableMultiTenant) {
        this.enableMultiTenant = enableMultiTenant;
        return this;
    }
    public Boolean getEnableMultiTenant() {
        return this.enableMultiTenant;
    }

    public CreateSupabaseProjectRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }
    public String getEngineVersion() {
        return this.engineVersion;
    }

    public CreateSupabaseProjectRequest setLightweight(Boolean lightweight) {
        this.lightweight = lightweight;
        return this;
    }
    public Boolean getLightweight() {
        return this.lightweight;
    }

    public CreateSupabaseProjectRequest setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public CreateSupabaseProjectRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public CreateSupabaseProjectRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateSupabaseProjectRequest setProjectSpec(String projectSpec) {
        this.projectSpec = projectSpec;
        return this;
    }
    public String getProjectSpec() {
        return this.projectSpec;
    }

    public CreateSupabaseProjectRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateSupabaseProjectRequest setSecurityIPList(String securityIPList) {
        this.securityIPList = securityIPList;
        return this;
    }
    public String getSecurityIPList() {
        return this.securityIPList;
    }

    public CreateSupabaseProjectRequest setSrcProjectId(String srcProjectId) {
        this.srcProjectId = srcProjectId;
        return this;
    }
    public String getSrcProjectId() {
        return this.srcProjectId;
    }

    public CreateSupabaseProjectRequest setStorageSize(Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }
    public Long getStorageSize() {
        return this.storageSize;
    }

    public CreateSupabaseProjectRequest setTags(java.util.List<CreateSupabaseProjectRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<CreateSupabaseProjectRequestTags> getTags() {
        return this.tags;
    }

    public CreateSupabaseProjectRequest setUsedTime(String usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public String getUsedTime() {
        return this.usedTime;
    }

    public CreateSupabaseProjectRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public CreateSupabaseProjectRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public CreateSupabaseProjectRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class CreateSupabaseProjectRequestTags extends TeaModel {
        /**
         * <p>The tag key. Limits:</p>
         * <ul>
         * <li>The tag key cannot be an empty string.</li>
         * <li>The tag key can be up to 128 characters in length.</li>
         * <li>The tag key cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>test-key</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. The tag value can be an empty string. The tag value can be up to 128 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>test-value</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateSupabaseProjectRequestTags build(java.util.Map<String, ?> map) throws Exception {
            CreateSupabaseProjectRequestTags self = new CreateSupabaseProjectRequestTags();
            return TeaModel.build(map, self);
        }

        public CreateSupabaseProjectRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateSupabaseProjectRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
