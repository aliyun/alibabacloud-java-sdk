// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddCheckInstanceResultWhiteListRequest extends TeaModel {
    /**
     * <p>The ID of the check group to which the check item belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>cQFq20UzZ49K6gRSJD1301****</p>
     */
    @NameInMap("CheckGroupId")
    public String checkGroupId;

    /**
     * <p>The ID of the check item.</p>
     * <blockquote>
     * <p>Call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>132</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You must use different tokens for different requests. The token can only contain ASCII characters and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to only precheck the request. A value of true indicates that only the request is prechecked and the actual operation is not performed. A value of false indicates that the request is normally executed. Default value: false.</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The end time when the whitelist takes effect. The value is a UNIX timestamp in milliseconds. This parameter is required when EffectType is set to CUSTOM, and the value must be greater than or equal to the value of EffectStartTime.</p>
     * 
     * <strong>example:</strong>
     * <p>1774915200000</p>
     */
    @NameInMap("EffectEndTime")
    public Long effectEndTime;

    /**
     * <p>The start time when the whitelist takes effect. The value is a UNIX timestamp in milliseconds. This parameter is required when EffectType is set to CUSTOM.</p>
     * 
     * <strong>example:</strong>
     * <p>1767225600000</p>
     */
    @NameInMap("EffectStartTime")
    public Long effectStartTime;

    /**
     * <p>The effective mode of the whitelist.</p>
     * 
     * <strong>example:</strong>
     * <p>PERMANENT</p>
     */
    @NameInMap("EffectType")
    public String effectType;

    /**
     * <p>The instance IDs of the assets.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The information about the asset instances.</p>
     */
    @NameInMap("InstanceList")
    public java.util.List<AddCheckInstanceResultWhiteListRequestInstanceList> instanceList;

    /**
     * <p>The remark. The maximum length is 65,535 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample whitelist remark</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The type of the rule. Default value: <strong>WHITE</strong>. Valid values:</p>
     * <ul>
     * <li>WHITE: Adds the instance to the whitelist.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>WHITE</p>
     */
    @NameInMap("RuleType")
    public String ruleType;

    public static AddCheckInstanceResultWhiteListRequest build(java.util.Map<String, ?> map) throws Exception {
        AddCheckInstanceResultWhiteListRequest self = new AddCheckInstanceResultWhiteListRequest();
        return TeaModel.build(map, self);
    }

    public AddCheckInstanceResultWhiteListRequest setCheckGroupId(String checkGroupId) {
        this.checkGroupId = checkGroupId;
        return this;
    }
    public String getCheckGroupId() {
        return this.checkGroupId;
    }

    public AddCheckInstanceResultWhiteListRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public AddCheckInstanceResultWhiteListRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public AddCheckInstanceResultWhiteListRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public AddCheckInstanceResultWhiteListRequest setEffectEndTime(Long effectEndTime) {
        this.effectEndTime = effectEndTime;
        return this;
    }
    public Long getEffectEndTime() {
        return this.effectEndTime;
    }

    public AddCheckInstanceResultWhiteListRequest setEffectStartTime(Long effectStartTime) {
        this.effectStartTime = effectStartTime;
        return this;
    }
    public Long getEffectStartTime() {
        return this.effectStartTime;
    }

    public AddCheckInstanceResultWhiteListRequest setEffectType(String effectType) {
        this.effectType = effectType;
        return this;
    }
    public String getEffectType() {
        return this.effectType;
    }

    public AddCheckInstanceResultWhiteListRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public AddCheckInstanceResultWhiteListRequest setInstanceList(java.util.List<AddCheckInstanceResultWhiteListRequestInstanceList> instanceList) {
        this.instanceList = instanceList;
        return this;
    }
    public java.util.List<AddCheckInstanceResultWhiteListRequestInstanceList> getInstanceList() {
        return this.instanceList;
    }

    public AddCheckInstanceResultWhiteListRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public AddCheckInstanceResultWhiteListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public AddCheckInstanceResultWhiteListRequest setRuleType(String ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public String getRuleType() {
        return this.ruleType;
    }

    public static class AddCheckInstanceResultWhiteListRequestInstanceList extends TeaModel {
        /**
         * <p>The instance ID of the asset.</p>
         * <blockquote>
         * <p>Invoke the <a href="~~ListCheckInstanceResult~~">ListCheckInstanceResult</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>i-wz9fdluqx20mp2x7****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region where the asset resides.</p>
         * <blockquote>
         * <p>Call the <a href="~~ListCheckInstanceResult~~">ListCheckInstanceResult</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static AddCheckInstanceResultWhiteListRequestInstanceList build(java.util.Map<String, ?> map) throws Exception {
            AddCheckInstanceResultWhiteListRequestInstanceList self = new AddCheckInstanceResultWhiteListRequestInstanceList();
            return TeaModel.build(map, self);
        }

        public AddCheckInstanceResultWhiteListRequestInstanceList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public AddCheckInstanceResultWhiteListRequestInstanceList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
