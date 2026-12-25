// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateAntiBruteForceRuleShrinkRequest extends TeaModel {
    /**
     * <p>Specifies whether the anti-brute-force rule is set as the default rule. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * <blockquote>
     * <p>If an asset is not covered by other rules, the default rule is applied.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DefaultRule")
    public Boolean defaultRule;

    /**
     * <p>Specifies the threshold for the number of account logon failures. Unit: times. Valid values: 2, 3, 4, 5, 10, 50, 80, and 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("FailCount")
    public Integer failCount;

    /**
     * <p>Specifies the duration for which an account is prohibited from logging on, in minutes. Valid values:</p>
     * <ul>
     * <li><strong>5</strong>: 5 minutes</li>
     * <li><strong>15</strong>: 15 minutes</li>
     * <li><strong>30</strong>: 30 minutes</li>
     * <li><strong>60</strong>: 1 hour</li>
     * <li><strong>120</strong>: 2 hours</li>
     * <li><strong>360</strong>: 6 hours</li>
     * <li><strong>720</strong>: 12 hours</li>
     * <li><strong>1440</strong>: 24 hours</li>
     * <li><strong>10080</strong>: 7 days</li>
     * <li><strong>52560000</strong>: Permanent (100 years)</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("ForbiddenTime")
    public Integer forbiddenTime;

    /**
     * <p>The name of the anti-brute-force rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestAntiBruteForceRule</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The protocol types supported for interception by the anti-brute-force rule.</p>
     */
    @NameInMap("ProtocolType")
    public String protocolTypeShrink;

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

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>Specifies the time threshold for failed account logons, in minutes. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: 1 minute</li>
     * <li><strong>2</strong>: 2 minutes</li>
     * <li><strong>5</strong>: 5 minutes</li>
     * <li><strong>10</strong>: 10 minutes</li>
     * <li><strong>15</strong>: 15 minutes</li>
     * </ul>
     * <blockquote>
     * <p>The Span, FailCount, and ForbiddenTime parameters combine to form an anti-brute-force rule. This rule specifies that if the number of failed account logons exceeds the specified threshold within the specified time span, the account is prohibited from logging on for the specified duration.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Span")
    public Integer span;

    /**
     * <p>The array of UUIDs of the servers to which the anti-brute-force rule applies.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("UuidList")
    public java.util.List<String> uuidList;

    public static CreateAntiBruteForceRuleShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAntiBruteForceRuleShrinkRequest self = new CreateAntiBruteForceRuleShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAntiBruteForceRuleShrinkRequest setDefaultRule(Boolean defaultRule) {
        this.defaultRule = defaultRule;
        return this;
    }
    public Boolean getDefaultRule() {
        return this.defaultRule;
    }

    public CreateAntiBruteForceRuleShrinkRequest setFailCount(Integer failCount) {
        this.failCount = failCount;
        return this;
    }
    public Integer getFailCount() {
        return this.failCount;
    }

    public CreateAntiBruteForceRuleShrinkRequest setForbiddenTime(Integer forbiddenTime) {
        this.forbiddenTime = forbiddenTime;
        return this;
    }
    public Integer getForbiddenTime() {
        return this.forbiddenTime;
    }

    public CreateAntiBruteForceRuleShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAntiBruteForceRuleShrinkRequest setProtocolTypeShrink(String protocolTypeShrink) {
        this.protocolTypeShrink = protocolTypeShrink;
        return this;
    }
    public String getProtocolTypeShrink() {
        return this.protocolTypeShrink;
    }

    public CreateAntiBruteForceRuleShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateAntiBruteForceRuleShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateAntiBruteForceRuleShrinkRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public CreateAntiBruteForceRuleShrinkRequest setSpan(Integer span) {
        this.span = span;
        return this;
    }
    public Integer getSpan() {
        return this.span;
    }

    public CreateAntiBruteForceRuleShrinkRequest setUuidList(java.util.List<String> uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

}
