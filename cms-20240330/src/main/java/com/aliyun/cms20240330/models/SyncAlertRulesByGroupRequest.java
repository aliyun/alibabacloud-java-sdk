// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncAlertRulesByGroupRequest extends TeaModel {
    /**
     * <p>The business source (monitoring type), which serves as the identifier for the business source of the rule. This value is consistent with the app code in CloudMonitor 2.0. If you do not specify this parameter, the system attempts to obtain the value from labels._cms_app_name.</p>
     * 
     * <strong>example:</strong>
     * <p>managed_service_for_prometheus</p>
     */
    @NameInMap("bizSource")
    public String bizSource;

    /**
     * <p>The shared datasource config for the rules. Rules in the list often share the same data source. In this case, you can specify the datasource config in the top-level datasource field instead of specifying it in individual rules. This parameter is of the object type. For more information about each field, see the descriptions of the datasource.* fields.</p>
     */
    @NameInMap("datasource")
    public AlertRuleDataSource datasource;

    /**
     * <p>The group to which the rules belong. A group is the minimum unit for batch rule synchronization. Within the same group under the same user ID, the display name of an alert rule must be unique. The API uses the combination of the user ID, group, and rule display name to determine whether each rule provided in the rules parameter should be created, updated, or deleted.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-cpu</p>
     */
    @NameInMap("group")
    public String group;

    /**
     * <p>The list of alert rule objects for the batch synchronization operation. These alert rules must belong to the same group. The API compares all existing rules in the group with the rules provided in the list to ensure that the rule configurations in the group under the user ID are synchronized with the provided rules after the API call:</p>
     * <ul>
     * <li>Create: If a rule exists in the provided list but not in the database, the rule is created.</li>
     * <li>Update: If a rule exists in both the provided list and the database, the rule is updated.</li>
     * <li>Delete: If a rule does not exist in the provided list but exists in the database, the rule is deleted.
     * The preceding operations use the combination of the user ID, group, and rule display name as the unique identifier of the rule.
     * The rules parameter is a list of objects. For more information about the detailed attributes of the rule objects, see the descriptions of the rule.* fields.
     * A single group can contain up to 50 rules.</li>
     * </ul>
     */
    @NameInMap("rules")
    public java.util.List<SyncAlertRulesByGroupRequestRules> rules;

    /**
     * <p>The ID of the workspace to which the rules belong. If you do not specify this parameter, the default workspace is used. The default workspace is named in the format of default-cms-userId-regionId.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-ap-southeast-1</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static SyncAlertRulesByGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        SyncAlertRulesByGroupRequest self = new SyncAlertRulesByGroupRequest();
        return TeaModel.build(map, self);
    }

    public SyncAlertRulesByGroupRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public SyncAlertRulesByGroupRequest setDatasource(AlertRuleDataSource datasource) {
        this.datasource = datasource;
        return this;
    }
    public AlertRuleDataSource getDatasource() {
        return this.datasource;
    }

    public SyncAlertRulesByGroupRequest setGroup(String group) {
        this.group = group;
        return this;
    }
    public String getGroup() {
        return this.group;
    }

    public SyncAlertRulesByGroupRequest setRules(java.util.List<SyncAlertRulesByGroupRequestRules> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.List<SyncAlertRulesByGroupRequestRules> getRules() {
        return this.rules;
    }

    public SyncAlertRulesByGroupRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class SyncAlertRulesByGroupRequestRules extends TeaModel {
        /**
         * <p>The annotations of the rule. The key is the annotation key, and the value is the annotation value.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;description&quot;:&quot;CPU usage remains high&quot;}</p>
         */
        @NameInMap("annotations")
        public java.util.Map<String, String> annotations;

        /**
         * <p>The alert trigger condition for the rule.</p>
         */
        @NameInMap("condition")
        public AlertRuleCondition condition;

        /**
         * <p>The datasource config for the rule. If no specific data source is configured for the rule, the shared data source provided in the request body is used.</p>
         */
        @NameInMap("datasource")
        public AlertRuleDataSource datasource;

        /**
         * <p>The display name of the alert rule. This name is used to match existing rules in the same group during synchronization.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu-usage-high</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Specifies whether to enable the alert rule. A value of <code>true</code> indicates that the rule is enabled. A value of <code>false</code> indicates that the rule is disabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The alert check interval. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("interval")
        public Long interval;

        /**
         * <p>The labels of the rule. The key is the label key, and the value is the label value. You can use labels to filter the rule list when you query rules.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The severity level of the alert. Common values include <code>CRITICAL</code>, <code>ERROR</code>, <code>WARNING</code>, and <code>INFO</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>WARNING</p>
         */
        @NameInMap("level")
        public String level;

        /**
         * <p>The alert message that is sent when the alert rule is triggered.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU usage remains high</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The query configuration for the rule. This configuration is used to obtain the data required to determine whether to trigger the alert.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("query")
        public AlertRuleQuery query;

        /**
         * <p>The alert notification configuration for the rule.</p>
         */
        @NameInMap("send")
        public AlertRuleSend send;

        public static SyncAlertRulesByGroupRequestRules build(java.util.Map<String, ?> map) throws Exception {
            SyncAlertRulesByGroupRequestRules self = new SyncAlertRulesByGroupRequestRules();
            return TeaModel.build(map, self);
        }

        public SyncAlertRulesByGroupRequestRules setAnnotations(java.util.Map<String, String> annotations) {
            this.annotations = annotations;
            return this;
        }
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        public SyncAlertRulesByGroupRequestRules setCondition(AlertRuleCondition condition) {
            this.condition = condition;
            return this;
        }
        public AlertRuleCondition getCondition() {
            return this.condition;
        }

        public SyncAlertRulesByGroupRequestRules setDatasource(AlertRuleDataSource datasource) {
            this.datasource = datasource;
            return this;
        }
        public AlertRuleDataSource getDatasource() {
            return this.datasource;
        }

        public SyncAlertRulesByGroupRequestRules setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public SyncAlertRulesByGroupRequestRules setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public SyncAlertRulesByGroupRequestRules setInterval(Long interval) {
            this.interval = interval;
            return this;
        }
        public Long getInterval() {
            return this.interval;
        }

        public SyncAlertRulesByGroupRequestRules setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public SyncAlertRulesByGroupRequestRules setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public SyncAlertRulesByGroupRequestRules setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public SyncAlertRulesByGroupRequestRules setQuery(AlertRuleQuery query) {
            this.query = query;
            return this;
        }
        public AlertRuleQuery getQuery() {
            return this.query;
        }

        public SyncAlertRulesByGroupRequestRules setSend(AlertRuleSend send) {
            this.send = send;
            return this;
        }
        public AlertRuleSend getSend() {
            return this.send;
        }

    }

}
