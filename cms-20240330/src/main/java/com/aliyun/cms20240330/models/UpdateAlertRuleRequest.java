// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleRequest extends TeaModel {
    /**
     * <p>The rule annotations.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;owner&quot;:&quot;integration-test&quot;}</p>
     */
    @NameInMap("annotations")
    public java.util.Map<String, String> annotations;

    /**
     * <p>The alert condition.</p>
     */
    @NameInMap("condition")
    public AlertRuleCondition condition;

    /**
     * <p>The display name of the rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CrashLooping exception in cluster pod</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The alert check interval, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("interval")
    public Long interval;

    /**
     * <p>The labels.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;integration&quot;}</p>
     */
    @NameInMap("labels")
    public java.util.Map<String, String> labels;

    /**
     * <p>The alert level.</p>
     * 
     * <strong>example:</strong>
     * <p>INFO</p>
     */
    @NameInMap("level")
    public String level;

    /**
     * <p>The notification message content of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>The number of zombie child processes for the process {{$tags.comm}} [Username: {{$tags.user}}, PID: {{$tags.pid}}] running on instance {{$tags.instanceId}} is greater than 128. Current value: {{ printf &quot;%.0f&quot; $value }}</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The query configuration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("query")
    public AlertRuleQuery query;

    /**
     * <p>The alert sending configuration. If you do not specify this parameter, only alert events are generated.</p>
     */
    @NameInMap("send")
    public AlertRuleSend send;

    /**
     * <p>The partition key of the alert rule. When specified, it is used together with <code>alertRuleId</code> to locate the rule to be updated. Use the existing partition key of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>it-pk-20260101T093000</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    public static UpdateAlertRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleRequest self = new UpdateAlertRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleRequest setAnnotations(java.util.Map<String, String> annotations) {
        this.annotations = annotations;
        return this;
    }
    public java.util.Map<String, String> getAnnotations() {
        return this.annotations;
    }

    public UpdateAlertRuleRequest setCondition(AlertRuleCondition condition) {
        this.condition = condition;
        return this;
    }
    public AlertRuleCondition getCondition() {
        return this.condition;
    }

    public UpdateAlertRuleRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateAlertRuleRequest setInterval(Long interval) {
        this.interval = interval;
        return this;
    }
    public Long getInterval() {
        return this.interval;
    }

    public UpdateAlertRuleRequest setLabels(java.util.Map<String, String> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.Map<String, String> getLabels() {
        return this.labels;
    }

    public UpdateAlertRuleRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public UpdateAlertRuleRequest setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateAlertRuleRequest setQuery(AlertRuleQuery query) {
        this.query = query;
        return this;
    }
    public AlertRuleQuery getQuery() {
        return this.query;
    }

    public UpdateAlertRuleRequest setSend(AlertRuleSend send) {
        this.send = send;
        return this;
    }
    public AlertRuleSend getSend() {
        return this.send;
    }

    public UpdateAlertRuleRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

}
