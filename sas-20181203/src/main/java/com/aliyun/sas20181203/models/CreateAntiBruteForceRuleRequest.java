// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateAntiBruteForceRuleRequest extends TeaModel {
    /**
     * <p>Specifies whether the protection rule against brute-force attacks is configured in the Settings as the default rule. Valid values:</p>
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
     * <p>Specifies the threshold for the number of account logon failures. Unit: attempts. Valid values: 2, 3, 4, 5, 10, 50, 80, and 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("FailCount")
    public Integer failCount;

    /**
     * <p>Specifies the duration for which an account is blocked from logging on, in minutes. Valid values:</p>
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
     * <p>The name of the protection rule against brute-force attacks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestAntiBruteForceRule</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The protocol types supported for interception by the protection rule against brute-force attacks.</p>
     */
    @NameInMap("ProtocolType")
    public CreateAntiBruteForceRuleRequestProtocolType protocolType;

    /**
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
     * <p>The Settings for the time threshold when account logon failed, in minutes. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: 1 minute</li>
     * <li><strong>2</strong>: 2 minutes</li>
     * <li><strong>5</strong>: 5 minutes</li>
     * <li><strong>10</strong>: 10 minutes</li>
     * <li><strong>15</strong>: 15 minutes</li>
     * </ul>
     * <blockquote>
     * <p>The Span, FailCount, and ForbiddenTime parameters form an array that combines into a protection rule against brute-force attacks. This rule specifies that if an account exceeds the allowed number of times when account logon failed within a specified time span, the account is blocked from logging on for a specified duration.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Span")
    public Integer span;

    /**
     * <p>The list of UUIDs of the servers to which the protection rule against brute-force attacks applies.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("UuidList")
    public java.util.List<String> uuidList;

    public static CreateAntiBruteForceRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAntiBruteForceRuleRequest self = new CreateAntiBruteForceRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateAntiBruteForceRuleRequest setDefaultRule(Boolean defaultRule) {
        this.defaultRule = defaultRule;
        return this;
    }
    public Boolean getDefaultRule() {
        return this.defaultRule;
    }

    public CreateAntiBruteForceRuleRequest setFailCount(Integer failCount) {
        this.failCount = failCount;
        return this;
    }
    public Integer getFailCount() {
        return this.failCount;
    }

    public CreateAntiBruteForceRuleRequest setForbiddenTime(Integer forbiddenTime) {
        this.forbiddenTime = forbiddenTime;
        return this;
    }
    public Integer getForbiddenTime() {
        return this.forbiddenTime;
    }

    public CreateAntiBruteForceRuleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAntiBruteForceRuleRequest setProtocolType(CreateAntiBruteForceRuleRequestProtocolType protocolType) {
        this.protocolType = protocolType;
        return this;
    }
    public CreateAntiBruteForceRuleRequestProtocolType getProtocolType() {
        return this.protocolType;
    }

    public CreateAntiBruteForceRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateAntiBruteForceRuleRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateAntiBruteForceRuleRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public CreateAntiBruteForceRuleRequest setSpan(Integer span) {
        this.span = span;
        return this;
    }
    public Integer getSpan() {
        return this.span;
    }

    public CreateAntiBruteForceRuleRequest setUuidList(java.util.List<String> uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static class CreateAntiBruteForceRuleRequestProtocolType extends TeaModel {
        /**
         * <p>Specifies whether to enable RDP interception. Enabled by default. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("Rdp")
        public String rdp;

        /**
         * <p>Specifies whether to enable SQL Server interception. Disabled by default. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("SqlServer")
        public String sqlServer;

        /**
         * <p>Specifies whether to enable SSH interception. Enabled by default. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("Ssh")
        public String ssh;

        public static CreateAntiBruteForceRuleRequestProtocolType build(java.util.Map<String, ?> map) throws Exception {
            CreateAntiBruteForceRuleRequestProtocolType self = new CreateAntiBruteForceRuleRequestProtocolType();
            return TeaModel.build(map, self);
        }

        public CreateAntiBruteForceRuleRequestProtocolType setRdp(String rdp) {
            this.rdp = rdp;
            return this;
        }
        public String getRdp() {
            return this.rdp;
        }

        public CreateAntiBruteForceRuleRequestProtocolType setSqlServer(String sqlServer) {
            this.sqlServer = sqlServer;
            return this;
        }
        public String getSqlServer() {
            return this.sqlServer;
        }

        public CreateAntiBruteForceRuleRequestProtocolType setSsh(String ssh) {
            this.ssh = ssh;
            return this;
        }
        public String getSsh() {
            return this.ssh;
        }

    }

}
