// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class BatchUpdateMaliciousFileWhitelistConfigRequest extends TeaModel {
    /**
     * <p>The list of whitelist rules for sensitive file alerts in agentless detection.</p>
     */
    @NameInMap("ConfigList")
    public java.util.List<BatchUpdateMaliciousFileWhitelistConfigRequestConfigList> configList;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static BatchUpdateMaliciousFileWhitelistConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUpdateMaliciousFileWhitelistConfigRequest self = new BatchUpdateMaliciousFileWhitelistConfigRequest();
        return TeaModel.build(map, self);
    }

    public BatchUpdateMaliciousFileWhitelistConfigRequest setConfigList(java.util.List<BatchUpdateMaliciousFileWhitelistConfigRequestConfigList> configList) {
        this.configList = configList;
        return this;
    }
    public java.util.List<BatchUpdateMaliciousFileWhitelistConfigRequestConfigList> getConfigList() {
        return this.configList;
    }

    public BatchUpdateMaliciousFileWhitelistConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class BatchUpdateMaliciousFileWhitelistConfigRequestConfigList extends TeaModel {
        /**
         * <p>The ID of the whitelist rule for sensitive file alerts in agentless detection. This parameter is optional. If you do not specify this parameter, a new rule is created. You can call the <a href="~~ListMaliciousFileWhitelistConfigs~~">ListMaliciousFileWhitelistConfigs</a> operation to obtain the ID of the whitelist rule for sensitive files.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ConfigId")
        public Long configId;

        /**
         * <p>The alerting name. Valid values:</p>
         * <ul>
         * <li><strong>ALL</strong>: All Alarm Metrics.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("EventName")
        public String eventName;

        /**
         * <p>The field used for whitelist determination in sensitive file alerts.</p>
         * 
         * <strong>example:</strong>
         * <p>fileMd5</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The expected field value to be whitelisted.</p>
         * 
         * <strong>example:</strong>
         * <p>b2cf9747ee49d8d9b105cf16e078cc16</p>
         */
        @NameInMap("FieldValue")
        public String fieldValue;

        /**
         * <p>The operator used for rule determination. Valid values:</p>
         * <ul>
         * <li>strEqual: String equality.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>strEqual</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The business source. Valid values:</p>
         * <ul>
         * <li>agentless: Agentless detection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>agentless</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The type of the target to which the rule applies. Valid values:</p>
         * <ul>
         * <li>ALL: All assets.</li>
         * <li>SELECTION_KEY: Assets selected by using the asset selection component.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("TargetType")
        public String targetType;

        /**
         * <p>The target scope to which the rule applies. Valid values:</p>
         * <ul>
         * <li>ALL: All assets.</li>
         * <li>Other values: The key of the asset scope selected by using the asset selection component.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("TargetValue")
        public String targetValue;

        public static BatchUpdateMaliciousFileWhitelistConfigRequestConfigList build(java.util.Map<String, ?> map) throws Exception {
            BatchUpdateMaliciousFileWhitelistConfigRequestConfigList self = new BatchUpdateMaliciousFileWhitelistConfigRequestConfigList();
            return TeaModel.build(map, self);
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setConfigId(Long configId) {
            this.configId = configId;
            return this;
        }
        public Long getConfigId() {
            return this.configId;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setFieldValue(String fieldValue) {
            this.fieldValue = fieldValue;
            return this;
        }
        public String getFieldValue() {
            return this.fieldValue;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setTargetType(String targetType) {
            this.targetType = targetType;
            return this;
        }
        public String getTargetType() {
            return this.targetType;
        }

        public BatchUpdateMaliciousFileWhitelistConfigRequestConfigList setTargetValue(String targetValue) {
            this.targetValue = targetValue;
            return this;
        }
        public String getTargetValue() {
            return this.targetValue;
        }

    }

}
