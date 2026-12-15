// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertCollectionPolicyRequest extends TeaModel {
    /**
     * <p>The centralized shipping configuration.</p>
     */
    @NameInMap("centralizeConfig")
    public UpsertCollectionPolicyRequestCentralizeConfig centralizeConfig;

    /**
     * <p>Specifies whether to enable centralized shipping. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("centralizeEnabled")
    public Boolean centralizeEnabled;

    /**
     * <p>The log type code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>access_log</p>
     */
    @NameInMap("dataCode")
    public String dataCode;

    /**
     * <p>The data configuration. This parameter can be configured only when the log type is a global log type. For example, when productCode is sls, this parameter specifies the region to which global logs are collected during the initial configuration.</p>
     */
    @NameInMap("dataConfig")
    public UpsertCollectionPolicyRequestDataConfig dataConfig;

    /**
     * <p>Specifies whether to enable the feature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The collection rule configuration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("policyConfig")
    public UpsertCollectionPolicyRequestPolicyConfig policyConfig;

    /**
     * <p>The policy name. The name must meet the following rules:</p>
     * <ul>
     * <li>The name can contain only lowercase letters, digits, hyphens (-), and underscores (_).</li>
     * <li>The name must start with a letter.</li>
     * <li>The name must be 3 to 63 characters in length.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>your_log_policy</p>
     */
    @NameInMap("policyName")
    public String policyName;

    /**
     * <p>The product code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("productCode")
    public String productCode;

    /**
     * <p>The resource directory configuration. The account must have Resource Directory enabled and act as the management account or a delegated administrator.</p>
     */
    @NameInMap("resourceDirectory")
    public UpsertCollectionPolicyRequestResourceDirectory resourceDirectory;

    public static UpsertCollectionPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpsertCollectionPolicyRequest self = new UpsertCollectionPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpsertCollectionPolicyRequest setCentralizeConfig(UpsertCollectionPolicyRequestCentralizeConfig centralizeConfig) {
        this.centralizeConfig = centralizeConfig;
        return this;
    }
    public UpsertCollectionPolicyRequestCentralizeConfig getCentralizeConfig() {
        return this.centralizeConfig;
    }

    public UpsertCollectionPolicyRequest setCentralizeEnabled(Boolean centralizeEnabled) {
        this.centralizeEnabled = centralizeEnabled;
        return this;
    }
    public Boolean getCentralizeEnabled() {
        return this.centralizeEnabled;
    }

    public UpsertCollectionPolicyRequest setDataCode(String dataCode) {
        this.dataCode = dataCode;
        return this;
    }
    public String getDataCode() {
        return this.dataCode;
    }

    public UpsertCollectionPolicyRequest setDataConfig(UpsertCollectionPolicyRequestDataConfig dataConfig) {
        this.dataConfig = dataConfig;
        return this;
    }
    public UpsertCollectionPolicyRequestDataConfig getDataConfig() {
        return this.dataConfig;
    }

    public UpsertCollectionPolicyRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpsertCollectionPolicyRequest setPolicyConfig(UpsertCollectionPolicyRequestPolicyConfig policyConfig) {
        this.policyConfig = policyConfig;
        return this;
    }
    public UpsertCollectionPolicyRequestPolicyConfig getPolicyConfig() {
        return this.policyConfig;
    }

    public UpsertCollectionPolicyRequest setPolicyName(String policyName) {
        this.policyName = policyName;
        return this;
    }
    public String getPolicyName() {
        return this.policyName;
    }

    public UpsertCollectionPolicyRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public UpsertCollectionPolicyRequest setResourceDirectory(UpsertCollectionPolicyRequestResourceDirectory resourceDirectory) {
        this.resourceDirectory = resourceDirectory;
        return this;
    }
    public UpsertCollectionPolicyRequestResourceDirectory getResourceDirectory() {
        return this.resourceDirectory;
    }

    public static class UpsertCollectionPolicyRequestCentralizeConfig extends TeaModel {
        /**
         * <p>The destination Logstore for centralized shipping. The region of the Logstore must be the same as the value of destRegion, and the Logstore must belong to the destProject project.</p>
         * 
         * <strong>example:</strong>
         * <p>your-sls-logstore-in-beijing</p>
         */
        @NameInMap("destLogstore")
        public String destLogstore;

        /**
         * <p>The destination project for centralized shipping. The region of the project must be the same as the value of destRegion.</p>
         * 
         * <strong>example:</strong>
         * <p>your-sls-project-in-beijing</p>
         */
        @NameInMap("destProject")
        public String destProject;

        /**
         * <p>The destination region for centralized shipping.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("destRegion")
        public String destRegion;

        /**
         * <p>The data retention period in days for the destination Logstore of centralized shipping. This parameter takes effect only when the destination Logstore does not exist and is created for the first time.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("destTTL")
        public Integer destTTL;

        public static UpsertCollectionPolicyRequestCentralizeConfig build(java.util.Map<String, ?> map) throws Exception {
            UpsertCollectionPolicyRequestCentralizeConfig self = new UpsertCollectionPolicyRequestCentralizeConfig();
            return TeaModel.build(map, self);
        }

        public UpsertCollectionPolicyRequestCentralizeConfig setDestLogstore(String destLogstore) {
            this.destLogstore = destLogstore;
            return this;
        }
        public String getDestLogstore() {
            return this.destLogstore;
        }

        public UpsertCollectionPolicyRequestCentralizeConfig setDestProject(String destProject) {
            this.destProject = destProject;
            return this;
        }
        public String getDestProject() {
            return this.destProject;
        }

        public UpsertCollectionPolicyRequestCentralizeConfig setDestRegion(String destRegion) {
            this.destRegion = destRegion;
            return this;
        }
        public String getDestRegion() {
            return this.destRegion;
        }

        public UpsertCollectionPolicyRequestCentralizeConfig setDestTTL(Integer destTTL) {
            this.destTTL = destTTL;
            return this;
        }
        public Integer getDestTTL() {
            return this.destTTL;
        }

    }

    public static class UpsertCollectionPolicyRequestDataConfig extends TeaModel {
        /**
         * <p>The region to which global logs are collected. This parameter can be configured only when the log type is a global log type. For example, when productCode is sls, this parameter specifies the region to which global logs are collected during the initial configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("dataRegion")
        public String dataRegion;

        public static UpsertCollectionPolicyRequestDataConfig build(java.util.Map<String, ?> map) throws Exception {
            UpsertCollectionPolicyRequestDataConfig self = new UpsertCollectionPolicyRequestDataConfig();
            return TeaModel.build(map, self);
        }

        public UpsertCollectionPolicyRequestDataConfig setDataRegion(String dataRegion) {
            this.dataRegion = dataRegion;
            return this;
        }
        public String getDataRegion() {
            return this.dataRegion;
        }

    }

    public static class UpsertCollectionPolicyRequestPolicyConfig extends TeaModel {
        /**
         * <p>The collection of instance IDs. This parameter takes effect only when resourceMode is set to instanceMode. Only instances whose IDs are in this collection are collected.</p>
         */
        @NameInMap("instanceIds")
        public java.util.List<String> instanceIds;

        /**
         * <p>The collection of regions to which the instances belong. This parameter takes effect only when resourceMode is set to attributeMode and supports wildcards. If this parameter is an empty array, no region-based filtering is applied, and all instances meet this filtering condition. Otherwise, only instances in the specified regions are collected. This parameter and resourceTags work together. An instance is collected only when it meets both conditions.</p>
         */
        @NameInMap("regions")
        public java.util.List<String> regions;

        /**
         * <p>The resource collection mode. If this parameter is set to all, all instances under the account are collected to the default Logstore. If this parameter is set to attributeMode, filtering is performed based on the region property and resource tags of the instances. If this parameter is set to instanceMode, filtering is performed based on the instance IDs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        @NameInMap("resourceMode")
        public String resourceMode;

        /**
         * <p>The resource tags. This parameter takes effect only when resourceMode is set to attributeMode. If this parameter is empty, no tag-based filtering is applied, and all instances meet this filtering condition. Otherwise, only instances that match all the specified resource tags are collected. This parameter and regions work together. An instance is collected only when it meets both conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;tag1&quot;:&quot;value1&quot;,&quot;tag2&quot;:&quot;value2&quot;}</p>
         */
        @NameInMap("resourceTags")
        public java.util.Map<String, ?> resourceTags;

        public static UpsertCollectionPolicyRequestPolicyConfig build(java.util.Map<String, ?> map) throws Exception {
            UpsertCollectionPolicyRequestPolicyConfig self = new UpsertCollectionPolicyRequestPolicyConfig();
            return TeaModel.build(map, self);
        }

        public UpsertCollectionPolicyRequestPolicyConfig setInstanceIds(java.util.List<String> instanceIds) {
            this.instanceIds = instanceIds;
            return this;
        }
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        public UpsertCollectionPolicyRequestPolicyConfig setRegions(java.util.List<String> regions) {
            this.regions = regions;
            return this;
        }
        public java.util.List<String> getRegions() {
            return this.regions;
        }

        public UpsertCollectionPolicyRequestPolicyConfig setResourceMode(String resourceMode) {
            this.resourceMode = resourceMode;
            return this;
        }
        public String getResourceMode() {
            return this.resourceMode;
        }

        public UpsertCollectionPolicyRequestPolicyConfig setResourceTags(java.util.Map<String, ?> resourceTags) {
            this.resourceTags = resourceTags;
            return this;
        }
        public java.util.Map<String, ?> getResourceTags() {
            return this.resourceTags;
        }

    }

    public static class UpsertCollectionPolicyRequestResourceDirectory extends TeaModel {
        /**
         * <p>The account group type in the resource directory. Supports the all mode and the custom mode.</p>
         * 
         * <strong>example:</strong>
         * <p>all,custom</p>
         */
        @NameInMap("accountGroupType")
        public String accountGroupType;

        /**
         * <p>The list of member accounts when the resource directory is configured in custom mode.</p>
         */
        @NameInMap("members")
        public java.util.List<String> members;

        public static UpsertCollectionPolicyRequestResourceDirectory build(java.util.Map<String, ?> map) throws Exception {
            UpsertCollectionPolicyRequestResourceDirectory self = new UpsertCollectionPolicyRequestResourceDirectory();
            return TeaModel.build(map, self);
        }

        public UpsertCollectionPolicyRequestResourceDirectory setAccountGroupType(String accountGroupType) {
            this.accountGroupType = accountGroupType;
            return this;
        }
        public String getAccountGroupType() {
            return this.accountGroupType;
        }

        public UpsertCollectionPolicyRequestResourceDirectory setMembers(java.util.List<String> members) {
            this.members = members;
            return this;
        }
        public java.util.List<String> getMembers() {
            return this.members;
        }

    }

}
