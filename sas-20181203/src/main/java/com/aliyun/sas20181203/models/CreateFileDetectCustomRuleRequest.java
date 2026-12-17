// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateFileDetectCustomRuleRequest extends TeaModel {
    /**
     * <p>The asset scope. Valid values:</p>
     * <ul>
     * <li><strong>all_bucket</strong>: All assets.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>all_bucket</p>
     */
    @NameInMap("AssetSelectionFlag")
    public String assetSelectionFlag;

    /**
     * <p>The list of buckets to which the rule applies.</p>
     */
    @NameInMap("BucketList")
    public java.util.List<String> bucketList;

    /**
     * <p>The alert description.</p>
     * 
     * <strong>example:</strong>
     * <p>Suspicious script file detected in the core business directory</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the threat tag.</p>
     * 
     * <strong>example:</strong>
     * <p>WEBSHELL</p>
     */
    @NameInMap("EventName")
    public String eventName;

    /**
     * <p>The remark.</p>
     * 
     * <strong>example:</strong>
     * <p>Detection rule for core business directories</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The risk level. Valid values:</p>
     * <ul>
     * <li><p><strong>high</strong>: High risk.</p>
     * </li>
     * <li><p><strong>medium</strong>: Medium risk.</p>
     * </li>
     * <li><p><strong>low</strong>: Low risk.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>high</p>
     */
    @NameInMap("RiskLevel")
    public String riskLevel;

    /**
     * <p>The rule content.</p>
     */
    @NameInMap("RuleContent")
    public java.util.List<CreateFileDetectCustomRuleRequestRuleContent> ruleContent;

    /**
     * <p>The type of the service to which the rule applies. Valid values:</p>
     * <ul>
     * <li><strong>OSS</strong>: Object Storage Service (OSS).</li>
     * <li><strong>NAS</strong>: File Storage NAS.</li>
     * </ul>
     * <p>If you do not specify this parameter, the rule applies to file detection events of all service types.</p>
     * 
     * <strong>example:</strong>
     * <p>OSS</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The enabling status of the rule. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disabled.</li>
     * <li><strong>1</strong>: Enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static CreateFileDetectCustomRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFileDetectCustomRuleRequest self = new CreateFileDetectCustomRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateFileDetectCustomRuleRequest setAssetSelectionFlag(String assetSelectionFlag) {
        this.assetSelectionFlag = assetSelectionFlag;
        return this;
    }
    public String getAssetSelectionFlag() {
        return this.assetSelectionFlag;
    }

    public CreateFileDetectCustomRuleRequest setBucketList(java.util.List<String> bucketList) {
        this.bucketList = bucketList;
        return this;
    }
    public java.util.List<String> getBucketList() {
        return this.bucketList;
    }

    public CreateFileDetectCustomRuleRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateFileDetectCustomRuleRequest setEventName(String eventName) {
        this.eventName = eventName;
        return this;
    }
    public String getEventName() {
        return this.eventName;
    }

    public CreateFileDetectCustomRuleRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateFileDetectCustomRuleRequest setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public String getRiskLevel() {
        return this.riskLevel;
    }

    public CreateFileDetectCustomRuleRequest setRuleContent(java.util.List<CreateFileDetectCustomRuleRequestRuleContent> ruleContent) {
        this.ruleContent = ruleContent;
        return this;
    }
    public java.util.List<CreateFileDetectCustomRuleRequestRuleContent> getRuleContent() {
        return this.ruleContent;
    }

    public CreateFileDetectCustomRuleRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public CreateFileDetectCustomRuleRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public static class CreateFileDetectCustomRuleRequestRuleContent extends TeaModel {
        /**
         * <p>The type of the matching item. Valid values:</p>
         * <ul>
         * <li><strong>md5</strong>: The MD5 hash of the file.</li>
         * <li><strong>sha256</strong>: The SHA-256 hash of the file.</li>
         * <li><strong>path</strong>: The file path.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PATH</p>
         */
        @NameInMap("ItemType")
        public String itemType;

        /**
         * <p>The value of the matching item.</p>
         * 
         * <strong>example:</strong>
         * <p>/root/1.sh</p>
         */
        @NameInMap("ItemValue")
        public String itemValue;

        /**
         * <p>The matching operator. Valid values:</p>
         * <ul>
         * <li><strong>str_equal</strong>: Equal to.</li>
         * <li><strong>str_not_equal</strong>: Not equal to.</li>
         * <li><strong>contains</strong>: Contains.</li>
         * <li><strong>not_contains</strong>: Does not contain.</li>
         * <li><strong>regex</strong>: Regular expression match.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>contains</p>
         */
        @NameInMap("Operator")
        public String operator;

        public static CreateFileDetectCustomRuleRequestRuleContent build(java.util.Map<String, ?> map) throws Exception {
            CreateFileDetectCustomRuleRequestRuleContent self = new CreateFileDetectCustomRuleRequestRuleContent();
            return TeaModel.build(map, self);
        }

        public CreateFileDetectCustomRuleRequestRuleContent setItemType(String itemType) {
            this.itemType = itemType;
            return this;
        }
        public String getItemType() {
            return this.itemType;
        }

        public CreateFileDetectCustomRuleRequestRuleContent setItemValue(String itemValue) {
            this.itemValue = itemValue;
            return this;
        }
        public String getItemValue() {
            return this.itemValue;
        }

        public CreateFileDetectCustomRuleRequestRuleContent setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

    }

}
