// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class IncidentResponsePlanForSNSModify extends TeaModel {
    @NameInMap("autoRecoverSeconds")
    public Long autoRecoverSeconds;

    @NameInMap("escalationId")
    public java.util.List<String> escalationId;

    @NameInMap("pushingSetting")
    public IncidentResponsePlanForSNSModifyPushingSetting pushingSetting;

    @NameInMap("repeatNotifySetting")
    public IncidentResponsePlanForSNSModifyRepeatNotifySetting repeatNotifySetting;

    public static IncidentResponsePlanForSNSModify build(java.util.Map<String, ?> map) throws Exception {
        IncidentResponsePlanForSNSModify self = new IncidentResponsePlanForSNSModify();
        return TeaModel.build(map, self);
    }

    public IncidentResponsePlanForSNSModify setAutoRecoverSeconds(Long autoRecoverSeconds) {
        this.autoRecoverSeconds = autoRecoverSeconds;
        return this;
    }
    public Long getAutoRecoverSeconds() {
        return this.autoRecoverSeconds;
    }

    public IncidentResponsePlanForSNSModify setEscalationId(java.util.List<String> escalationId) {
        this.escalationId = escalationId;
        return this;
    }
    public java.util.List<String> getEscalationId() {
        return this.escalationId;
    }

    public IncidentResponsePlanForSNSModify setPushingSetting(IncidentResponsePlanForSNSModifyPushingSetting pushingSetting) {
        this.pushingSetting = pushingSetting;
        return this;
    }
    public IncidentResponsePlanForSNSModifyPushingSetting getPushingSetting() {
        return this.pushingSetting;
    }

    public IncidentResponsePlanForSNSModify setRepeatNotifySetting(IncidentResponsePlanForSNSModifyRepeatNotifySetting repeatNotifySetting) {
        this.repeatNotifySetting = repeatNotifySetting;
        return this;
    }
    public IncidentResponsePlanForSNSModifyRepeatNotifySetting getRepeatNotifySetting() {
        return this.repeatNotifySetting;
    }

    public static class IncidentResponsePlanForSNSModifyPushingSetting extends TeaModel {
        @NameInMap("alertActionIds")
        public java.util.List<String> alertActionIds;

        @NameInMap("restoreActionIds")
        public java.util.List<String> restoreActionIds;

        @NameInMap("templateUuid")
        public String templateUuid;

        public static IncidentResponsePlanForSNSModifyPushingSetting build(java.util.Map<String, ?> map) throws Exception {
            IncidentResponsePlanForSNSModifyPushingSetting self = new IncidentResponsePlanForSNSModifyPushingSetting();
            return TeaModel.build(map, self);
        }

        public IncidentResponsePlanForSNSModifyPushingSetting setAlertActionIds(java.util.List<String> alertActionIds) {
            this.alertActionIds = alertActionIds;
            return this;
        }
        public java.util.List<String> getAlertActionIds() {
            return this.alertActionIds;
        }

        public IncidentResponsePlanForSNSModifyPushingSetting setRestoreActionIds(java.util.List<String> restoreActionIds) {
            this.restoreActionIds = restoreActionIds;
            return this;
        }
        public java.util.List<String> getRestoreActionIds() {
            return this.restoreActionIds;
        }

        public IncidentResponsePlanForSNSModifyPushingSetting setTemplateUuid(String templateUuid) {
            this.templateUuid = templateUuid;
            return this;
        }
        public String getTemplateUuid() {
            return this.templateUuid;
        }

    }

    public static class IncidentResponsePlanForSNSModifyRepeatNotifySetting extends TeaModel {
        @NameInMap("endIncidentState")
        public String endIncidentState;

        @NameInMap("repeatInterval")
        public Integer repeatInterval;

        public static IncidentResponsePlanForSNSModifyRepeatNotifySetting build(java.util.Map<String, ?> map) throws Exception {
            IncidentResponsePlanForSNSModifyRepeatNotifySetting self = new IncidentResponsePlanForSNSModifyRepeatNotifySetting();
            return TeaModel.build(map, self);
        }

        public IncidentResponsePlanForSNSModifyRepeatNotifySetting setEndIncidentState(String endIncidentState) {
            this.endIncidentState = endIncidentState;
            return this;
        }
        public String getEndIncidentState() {
            return this.endIncidentState;
        }

        public IncidentResponsePlanForSNSModifyRepeatNotifySetting setRepeatInterval(Integer repeatInterval) {
            this.repeatInterval = repeatInterval;
            return this;
        }
        public Integer getRepeatInterval() {
            return this.repeatInterval;
        }

    }

}
