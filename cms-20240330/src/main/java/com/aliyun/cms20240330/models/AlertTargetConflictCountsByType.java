// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictCountsByType extends TeaModel {
    /**
     * <p>ALERT_ROBOT 类型的冲突对象数。</p>
     */
    @NameInMap("alertRobot")
    public Long alertRobot;

    /**
     * <p>CONTACT 类型的冲突对象数。</p>
     */
    @NameInMap("contact")
    public Long contact;

    /**
     * <p>CONTACT_GROUP 类型的冲突对象数。</p>
     */
    @NameInMap("contactGroup")
    public Long contactGroup;

    /**
     * <p>WEBHOOK 类型的冲突对象数。</p>
     */
    @NameInMap("webhook")
    public Long webhook;

    public static AlertTargetConflictCountsByType build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictCountsByType self = new AlertTargetConflictCountsByType();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictCountsByType setAlertRobot(Long alertRobot) {
        this.alertRobot = alertRobot;
        return this;
    }
    public Long getAlertRobot() {
        return this.alertRobot;
    }

    public AlertTargetConflictCountsByType setContact(Long contact) {
        this.contact = contact;
        return this;
    }
    public Long getContact() {
        return this.contact;
    }

    public AlertTargetConflictCountsByType setContactGroup(Long contactGroup) {
        this.contactGroup = contactGroup;
        return this;
    }
    public Long getContactGroup() {
        return this.contactGroup;
    }

    public AlertTargetConflictCountsByType setWebhook(Long webhook) {
        this.webhook = webhook;
        return this;
    }
    public Long getWebhook() {
        return this.webhook;
    }

}
