// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyCheckRuleRequest extends TeaModel {
    /**
     * <p>The list of instances to be added in this rule update. If no instances need to be added, you do not need to specify this parameter.</p>
     */
    @NameInMap("AddInstanceList")
    public java.util.List<ModifyCheckRuleRequestAddInstanceList> addInstanceList;

    /**
     * <p>The list of instances to be removed in this rule update. If no instances need to be removed, you do not need to specify this parameter.</p>
     */
    @NameInMap("DeleteInstanceList")
    public java.util.List<ModifyCheckRuleRequestDeleteInstanceList> deleteInstanceList;

    /**
     * <p>The end time when the whitelist takes effect. The value is a UNIX timestamp in milliseconds. This parameter is required when EffectType is set to CUSTOM.</p>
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
     * <p>The whitelist effective mode.</p>
     * 
     * <strong>example:</strong>
     * <p>CUSTOM</p>
     */
    @NameInMap("EffectType")
    public String effectType;

    /**
     * <p>The remark.</p>
     * 
     * <strong>example:</strong>
     * <p>testRemark</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The rule ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2590599.html">ListCheckRule</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>9000**</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    /**
     * <p>The rule type. Default value: <strong>WHITE</strong>. Valid values:</p>
     * <ul>
     * <li><strong>WHITE</strong>: Adds to the whitelist.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>WHITE</p>
     */
    @NameInMap("RuleType")
    public String ruleType;

    /**
     * <p>The effective scope of the modified rule:</p>
     * <ul>
     * <li><strong>INSTNACE</strong>: instance.</li>
     * <li><strong>ITEM</strong>: check item.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>INSTANCE</p>
     */
    @NameInMap("ScopeType")
    public String scopeType;

    public static ModifyCheckRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyCheckRuleRequest self = new ModifyCheckRuleRequest();
        return TeaModel.build(map, self);
    }

    public ModifyCheckRuleRequest setAddInstanceList(java.util.List<ModifyCheckRuleRequestAddInstanceList> addInstanceList) {
        this.addInstanceList = addInstanceList;
        return this;
    }
    public java.util.List<ModifyCheckRuleRequestAddInstanceList> getAddInstanceList() {
        return this.addInstanceList;
    }

    public ModifyCheckRuleRequest setDeleteInstanceList(java.util.List<ModifyCheckRuleRequestDeleteInstanceList> deleteInstanceList) {
        this.deleteInstanceList = deleteInstanceList;
        return this;
    }
    public java.util.List<ModifyCheckRuleRequestDeleteInstanceList> getDeleteInstanceList() {
        return this.deleteInstanceList;
    }

    public ModifyCheckRuleRequest setEffectEndTime(Long effectEndTime) {
        this.effectEndTime = effectEndTime;
        return this;
    }
    public Long getEffectEndTime() {
        return this.effectEndTime;
    }

    public ModifyCheckRuleRequest setEffectStartTime(Long effectStartTime) {
        this.effectStartTime = effectStartTime;
        return this;
    }
    public Long getEffectStartTime() {
        return this.effectStartTime;
    }

    public ModifyCheckRuleRequest setEffectType(String effectType) {
        this.effectType = effectType;
        return this;
    }
    public String getEffectType() {
        return this.effectType;
    }

    public ModifyCheckRuleRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public ModifyCheckRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyCheckRuleRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

    public ModifyCheckRuleRequest setRuleType(String ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public String getRuleType() {
        return this.ruleType;
    }

    public ModifyCheckRuleRequest setScopeType(String scopeType) {
        this.scopeType = scopeType;
        return this;
    }
    public String getScopeType() {
        return this.scopeType;
    }

    public static class ModifyCheckRuleRequestAddInstanceList extends TeaModel {
        /**
         * <p>The instance ID of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>i-wz9g8ljygfqs1ez3****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region ID of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static ModifyCheckRuleRequestAddInstanceList build(java.util.Map<String, ?> map) throws Exception {
            ModifyCheckRuleRequestAddInstanceList self = new ModifyCheckRuleRequestAddInstanceList();
            return TeaModel.build(map, self);
        }

        public ModifyCheckRuleRequestAddInstanceList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ModifyCheckRuleRequestAddInstanceList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class ModifyCheckRuleRequestDeleteInstanceList extends TeaModel {
        /**
         * <p>The instance ID of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>i-8vb0e8qdaj0yyxjo****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region ID of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static ModifyCheckRuleRequestDeleteInstanceList build(java.util.Map<String, ?> map) throws Exception {
            ModifyCheckRuleRequestDeleteInstanceList self = new ModifyCheckRuleRequestDeleteInstanceList();
            return TeaModel.build(map, self);
        }

        public ModifyCheckRuleRequestDeleteInstanceList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ModifyCheckRuleRequestDeleteInstanceList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
