// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateCheckScopeConfigRequest extends TeaModel {
    /**
     * <p>The JSON string for the automatic scan configuration. Fields:</p>
     * <ul>
     * <li><strong>autoInclude</strong>: specifies whether to enable automatic scanning. Valid values: <strong>true</strong> (enabled) and <strong>false</strong> (disabled).</li>
     * <li><strong>autoRule</strong>: the enablement configuration.</li>
     * <li><strong>ruleOperator</strong>: the enablement configuration rule. Valid value: <strong>include</strong>.</li>
     * <li><strong>operator</strong>: the logical operator. Valid value: <strong>or</strong>.</li>
     * <li><strong>rule</strong>: the rule.</li>
     * <li><strong>condition</strong>: the rule condition. Valid values: <strong>vendor</strong> (vendor), <strong>assetType</strong> (primary asset type), and <strong>assetSubType</strong> (secondary asset type).<blockquote>
     * <p>For more information about the specific meanings, refer to the <a href="~~GetCloudAssetCriteria~~">GetCloudAssetCriteria</a> operation.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <p>If AutoType is set to 1 (enable automatic scanning), this parameter is required and must be a valid JSON configuration string. If AutoType is set to 0, this parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;autoInclude&quot;:true,&quot;autoRule&quot;:{&quot;ruleOperator&quot;:&quot;include&quot;,&quot;operator&quot;:&quot;or&quot;,&quot;rule&quot;:[{&quot;condition&quot;:&quot;assetSubType&quot;,&quot;ruleOperator&quot;:&quot;include&quot;,&quot;value&quot;:[{&quot;vendor&quot;:&quot;0&quot;,&quot;assetType&quot;:&quot;0&quot;,&quot;assetSubType&quot;:&quot;100&quot;}]}]}}&quot;</p>
     */
    @NameInMap("AutoConfig")
    public String autoConfig;

    /**
     * <p>The type of the automatic scan configuration. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disable automatic scanning</li>
     * <li><strong>1</strong>: automatically scan new cloud assets</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoType")
    public Integer autoType;

    /**
     * <p>The configuration ID. You can call the <a href="~~GetCheckScopeConfig~~">GetCheckScopeConfig</a> operation to query this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>00cfa8161da093089e6804ba6a33****</p>
     */
    @NameInMap("ConfigId")
    public String configId;

    /**
     * <p>The ID of the Alibaba Cloud account that is the primary account of the member accounts of the resource folder. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The type of the scan scope configuration. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: scan by instance</li>
     * <li><strong>3</strong>: scan all</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Type")
    public Integer type;

    public static UpdateCheckScopeConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCheckScopeConfigRequest self = new UpdateCheckScopeConfigRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCheckScopeConfigRequest setAutoConfig(String autoConfig) {
        this.autoConfig = autoConfig;
        return this;
    }
    public String getAutoConfig() {
        return this.autoConfig;
    }

    public UpdateCheckScopeConfigRequest setAutoType(Integer autoType) {
        this.autoType = autoType;
        return this;
    }
    public Integer getAutoType() {
        return this.autoType;
    }

    public UpdateCheckScopeConfigRequest setConfigId(String configId) {
        this.configId = configId;
        return this;
    }
    public String getConfigId() {
        return this.configId;
    }

    public UpdateCheckScopeConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public UpdateCheckScopeConfigRequest setType(Integer type) {
        this.type = type;
        return this;
    }
    public Integer getType() {
        return this.type;
    }

}
