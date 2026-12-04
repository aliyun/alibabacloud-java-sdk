// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class DescribeInstanceResponseBody extends TeaModel {
    /**
     * <p>The capability type of the instance.<br>Valid values:<br>- DEFAULT: All capabilities.<br>- VOICE_ONLY: Voice capabilities only, excluding dialog intervention.</p>
     * 
     * <strong>example:</strong>
     * <p>VOICE_ONLY</p>
     */
    @NameInMap("AbilityType")
    public String abilityType;

    /**
     * <p>The list of applicable operations.</p>
     */
    @NameInMap("ApplicableOperations")
    public java.util.List<String> applicableOperations;

    /**
     * <p>The instance concurrency.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Concurrency")
    public Long concurrency;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>Description of the navigation test instance</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cd6fc91bc13445c2af7f2e3e31418520</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The configured concurrency upper limit of the navigation instance. This value equals the sum of the guaranteed concurrency, valid subscribed shared concurrency, and valid hybrid shared concurrency, and does not represent the real-time remaining concurrency. A value of -1 is returned when the parent concurrency configuration is insufficient to cover the configured guaranteed concurrency.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxAvailableConcurrency")
    public Long maxAvailableConcurrency;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1683216000000</p>
     */
    @NameInMap("ModifyTime")
    public Long modifyTime;

    /**
     * <p>The updater.</p>
     * 
     * <strong>example:</strong>
     * <p>2508711*******</p>
     */
    @NameInMap("ModifyUserName")
    public String modifyUserName;

    /**
     * <p>The instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>Navigation test instance</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The natural language understanding (NLU) service parameters, represented as a JSON object string. The specific content corresponds to the service type used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;agentId&quot;:&quot;3041140&quot;,&quot;agentLlm&quot;:&quot;true&quot;,&quot;isCCCAgent&quot;:&quot;false&quot;,&quot;agentKey&quot;:&quot;cc57558e0186d57c3911fd9c6d67effd&quot;}</p>
     */
    @NameInMap("NluServiceParamsJson")
    public String nluServiceParamsJson;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>790B5EA3-D251-1666-B1E0-4D1F4B33A592</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the navigation instance is allowed to use the subscribed shared concurrency of the associated Cloud Call Center instance. Valid values: true: Allowed. false: Not allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("SharedConcurrencyEnabled")
    public Boolean sharedConcurrencyEnabled;

    /**
     * <p>Specifies whether the navigation instance is allowed to use hybrid billing shared concurrency. A value of true is returned only when the tenant uses the hybrid billing mode and both the associated Cloud Call Center instance and the navigation instance have hybrid sharing enabled. Otherwise, false is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SharedHybridConcurrencyEnabled")
    public Boolean sharedHybridConcurrencyEnabled;

    /**
     * <p>The status.</p>
     * 
     * <strong>example:</strong>
     * <p>Published</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the associated source instance.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-llm-test</p>
     */
    @NameInMap("UnionInstanceId")
    public String unionInstanceId;

    /**
     * <p>The source of the associated instance.</p>
     * 
     * <strong>example:</strong>
     * <p>CCC</p>
     */
    @NameInMap("UnionSource")
    public String unionSource;

    public static DescribeInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInstanceResponseBody self = new DescribeInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInstanceResponseBody setAbilityType(String abilityType) {
        this.abilityType = abilityType;
        return this;
    }
    public String getAbilityType() {
        return this.abilityType;
    }

    public DescribeInstanceResponseBody setApplicableOperations(java.util.List<String> applicableOperations) {
        this.applicableOperations = applicableOperations;
        return this;
    }
    public java.util.List<String> getApplicableOperations() {
        return this.applicableOperations;
    }

    public DescribeInstanceResponseBody setConcurrency(Long concurrency) {
        this.concurrency = concurrency;
        return this;
    }
    public Long getConcurrency() {
        return this.concurrency;
    }

    public DescribeInstanceResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DescribeInstanceResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeInstanceResponseBody setMaxAvailableConcurrency(Long maxAvailableConcurrency) {
        this.maxAvailableConcurrency = maxAvailableConcurrency;
        return this;
    }
    public Long getMaxAvailableConcurrency() {
        return this.maxAvailableConcurrency;
    }

    public DescribeInstanceResponseBody setModifyTime(Long modifyTime) {
        this.modifyTime = modifyTime;
        return this;
    }
    public Long getModifyTime() {
        return this.modifyTime;
    }

    public DescribeInstanceResponseBody setModifyUserName(String modifyUserName) {
        this.modifyUserName = modifyUserName;
        return this;
    }
    public String getModifyUserName() {
        return this.modifyUserName;
    }

    public DescribeInstanceResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeInstanceResponseBody setNluServiceParamsJson(String nluServiceParamsJson) {
        this.nluServiceParamsJson = nluServiceParamsJson;
        return this;
    }
    public String getNluServiceParamsJson() {
        return this.nluServiceParamsJson;
    }

    public DescribeInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeInstanceResponseBody setSharedConcurrencyEnabled(Boolean sharedConcurrencyEnabled) {
        this.sharedConcurrencyEnabled = sharedConcurrencyEnabled;
        return this;
    }
    public Boolean getSharedConcurrencyEnabled() {
        return this.sharedConcurrencyEnabled;
    }

    public DescribeInstanceResponseBody setSharedHybridConcurrencyEnabled(Boolean sharedHybridConcurrencyEnabled) {
        this.sharedHybridConcurrencyEnabled = sharedHybridConcurrencyEnabled;
        return this;
    }
    public Boolean getSharedHybridConcurrencyEnabled() {
        return this.sharedHybridConcurrencyEnabled;
    }

    public DescribeInstanceResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeInstanceResponseBody setUnionInstanceId(String unionInstanceId) {
        this.unionInstanceId = unionInstanceId;
        return this;
    }
    public String getUnionInstanceId() {
        return this.unionInstanceId;
    }

    public DescribeInstanceResponseBody setUnionSource(String unionSource) {
        this.unionSource = unionSource;
        return this;
    }
    public String getUnionSource() {
        return this.unionSource;
    }

}
