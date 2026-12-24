// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncAlertRulesByGroupResponseBody extends TeaModel {
    /**
     * <p>The list of alert rules that are created or updated in the current synchronization.</p>
     */
    @NameInMap("data")
    public java.util.List<SyncAlertRulesByGroupResponseBodyData> data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>C9A183F2-8B73-4216-A6B3-5AD21F679B40</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SyncAlertRulesByGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SyncAlertRulesByGroupResponseBody self = new SyncAlertRulesByGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public SyncAlertRulesByGroupResponseBody setData(java.util.List<SyncAlertRulesByGroupResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<SyncAlertRulesByGroupResponseBodyData> getData() {
        return this.data;
    }

    public SyncAlertRulesByGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SyncAlertRulesByGroupResponseBodyData extends TeaModel {
        /**
         * <p>The unique identifier of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>3b78c862-a4d9-4e68-9e05-1c6d8ef29837</p>
         */
        @NameInMap("alertRuleId")
        public String alertRuleId;

        /**
         * <p>The display name of the alert rule in the synchronization result.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu-usage-high</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The enabling status of the alert rule after synchronization. A value of <code>true</code> indicates that the rule is enabled. A value of <code>false</code> indicates that the rule is disabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the group to which the alert rule belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-cpu</p>
         */
        @NameInMap("group")
        public String group;

        /**
         * <p>The severity level of the alert rule. For example, <code>WARNING</code> indicates a warning alert.</p>
         * 
         * <strong>example:</strong>
         * <p>WARNING</p>
         */
        @NameInMap("level")
        public String level;

        /**
         * <p>The status of the alert rule. The initial status of a newly created rule is <code>Ok</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        @NameInMap("status")
        public String status;

        public static SyncAlertRulesByGroupResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SyncAlertRulesByGroupResponseBodyData self = new SyncAlertRulesByGroupResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SyncAlertRulesByGroupResponseBodyData setAlertRuleId(String alertRuleId) {
            this.alertRuleId = alertRuleId;
            return this;
        }
        public String getAlertRuleId() {
            return this.alertRuleId;
        }

        public SyncAlertRulesByGroupResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public SyncAlertRulesByGroupResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public SyncAlertRulesByGroupResponseBodyData setGroup(String group) {
            this.group = group;
            return this;
        }
        public String getGroup() {
            return this.group;
        }

        public SyncAlertRulesByGroupResponseBodyData setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public SyncAlertRulesByGroupResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
