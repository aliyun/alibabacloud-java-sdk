// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleShrinkRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable the alert rule. This parameter is required. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>The ID of the alert rule to update. You can obtain the ID from the PagingInfo.AlertRules[].Id parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListAlertRules">ListAlertRules</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>105412</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The name of the alert rule. This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>collection_name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The alert notification configuration.</p>
     */
    @NameInMap("Notification")
    public String notificationShrink;

    /**
     * <p>The UID of the Alibaba Cloud account of the alert rule owner. This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>193379****</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The condition that triggers the alert. This parameter is required.</p>
     */
    @NameInMap("TriggerCondition")
    public String triggerConditionShrink;

    public static UpdateAlertRuleShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleShrinkRequest self = new UpdateAlertRuleShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleShrinkRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateAlertRuleShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateAlertRuleShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateAlertRuleShrinkRequest setNotificationShrink(String notificationShrink) {
        this.notificationShrink = notificationShrink;
        return this;
    }
    public String getNotificationShrink() {
        return this.notificationShrink;
    }

    public UpdateAlertRuleShrinkRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateAlertRuleShrinkRequest setTriggerConditionShrink(String triggerConditionShrink) {
        this.triggerConditionShrink = triggerConditionShrink;
        return this;
    }
    public String getTriggerConditionShrink() {
        return this.triggerConditionShrink;
    }

}
