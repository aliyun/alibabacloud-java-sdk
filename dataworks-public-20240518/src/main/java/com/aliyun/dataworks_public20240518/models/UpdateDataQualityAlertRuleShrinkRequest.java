// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateDataQualityAlertRuleShrinkRequest extends TeaModel {
    /**
     * <p>The alert condition of the data quality monitoring alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>results.any { r -&gt; r.status == &quot;fail&quot; &amp;&amp; r.rule.severity == &quot;High&quot; }</p>
     */
    @NameInMap("Condition")
    public String condition;

    /**
     * <p>The ID of the data quality monitoring alert rule. You can obtain the ID from the <code>PageInfo.DataQualityAlertRules[].Id</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataQualityAlertRules">ListDataQualityAlertRules</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>105412</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The alert notification configuration.</p>
     */
    @NameInMap("Notification")
    public String notificationShrink;

    /**
     * <p>The ID of the DataWorks workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The target of the data quality monitoring alert rule.</p>
     */
    @NameInMap("Target")
    public String targetShrink;

    public static UpdateDataQualityAlertRuleShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataQualityAlertRuleShrinkRequest self = new UpdateDataQualityAlertRuleShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDataQualityAlertRuleShrinkRequest setCondition(String condition) {
        this.condition = condition;
        return this;
    }
    public String getCondition() {
        return this.condition;
    }

    public UpdateDataQualityAlertRuleShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateDataQualityAlertRuleShrinkRequest setNotificationShrink(String notificationShrink) {
        this.notificationShrink = notificationShrink;
        return this;
    }
    public String getNotificationShrink() {
        return this.notificationShrink;
    }

    public UpdateDataQualityAlertRuleShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public UpdateDataQualityAlertRuleShrinkRequest setTargetShrink(String targetShrink) {
        this.targetShrink = targetShrink;
        return this;
    }
    public String getTargetShrink() {
        return this.targetShrink;
    }

}
