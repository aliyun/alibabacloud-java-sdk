// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateMaliciousFileWhitelistConfigRequest extends TeaModel {
    /**
     * <p>The alert name. Valid values:</p>
     * <ul>
     * <li>ALL: all alerts.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("EventName")
    public String eventName;

    /**
     * <p>The field used to determine the whitelist for sensitive file alerts.</p>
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
     * <p>The rule evaluation operator. Valid values:</p>
     * <ul>
     * <li>strEqual: string equality.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>strEqual</p>
     */
    @NameInMap("Operator")
    public String operator;

    /**
     * <p>The remark.</p>
     * 
     * <strong>example:</strong>
     * <p>whitelist</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The business source. Valid values:</p>
     * <ul>
     * <li>agentless: agentless detection.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>agentless</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The target type for the rule to take effect. Valid values:</p>
     * <ul>
     * <li>ALL: all assets.</li>
     * <li>SELECTION_KEY: assets selected by using the asset selection component.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("TargetType")
    public String targetType;

    /**
     * <p>The target scope. Valid values:</p>
     * <ul>
     * <li>ALL: all assets.</li>
     * <li>Other values: the key of the asset scope selected by using the asset selection component.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("TargetValue")
    public String targetValue;

    public static CreateMaliciousFileWhitelistConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMaliciousFileWhitelistConfigRequest self = new CreateMaliciousFileWhitelistConfigRequest();
        return TeaModel.build(map, self);
    }

    public CreateMaliciousFileWhitelistConfigRequest setEventName(String eventName) {
        this.eventName = eventName;
        return this;
    }
    public String getEventName() {
        return this.eventName;
    }

    public CreateMaliciousFileWhitelistConfigRequest setField(String field) {
        this.field = field;
        return this;
    }
    public String getField() {
        return this.field;
    }

    public CreateMaliciousFileWhitelistConfigRequest setFieldValue(String fieldValue) {
        this.fieldValue = fieldValue;
        return this;
    }
    public String getFieldValue() {
        return this.fieldValue;
    }

    public CreateMaliciousFileWhitelistConfigRequest setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public CreateMaliciousFileWhitelistConfigRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateMaliciousFileWhitelistConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateMaliciousFileWhitelistConfigRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public CreateMaliciousFileWhitelistConfigRequest setTargetType(String targetType) {
        this.targetType = targetType;
        return this;
    }
    public String getTargetType() {
        return this.targetType;
    }

    public CreateMaliciousFileWhitelistConfigRequest setTargetValue(String targetValue) {
        this.targetValue = targetValue;
        return this;
    }
    public String getTargetValue() {
        return this.targetValue;
    }

}
