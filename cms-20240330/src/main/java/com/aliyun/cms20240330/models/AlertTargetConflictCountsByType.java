// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictCountsByType extends TeaModel {
    /**
     * <p>The number of conflicting objects of the ALERT_ROBOT type.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("alertRobot")
    public Long alertRobot;

    /**
     * <p>The number of conflicting objects of the CONTACT type.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("contact")
    public Long contact;

    /**
     * <p>The number of conflicting objects of the CONTACT_GROUP type.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("contactGroup")
    public Long contactGroup;

    /**
     * <p>The number of conflicting objects of the WEBHOOK type.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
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
