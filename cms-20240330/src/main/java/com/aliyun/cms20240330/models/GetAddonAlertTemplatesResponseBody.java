// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAddonAlertTemplatesResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7B8C9281-2EF4-4E5C-91A3-6CA31415A8F0</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of add-on alert rule templates. Each element corresponds to an alert rule.</p>
     */
    @NameInMap("rules")
    public java.util.List<GetAddonAlertTemplatesResponseBodyRules> rules;

    public static GetAddonAlertTemplatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAddonAlertTemplatesResponseBody self = new GetAddonAlertTemplatesResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAddonAlertTemplatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAddonAlertTemplatesResponseBody setRules(java.util.List<GetAddonAlertTemplatesResponseBodyRules> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.List<GetAddonAlertTemplatesResponseBodyRules> getRules() {
        return this.rules;
    }

    public static class GetAddonAlertTemplatesResponseBodyRules extends TeaModel {
        /**
         * <p>The annotations of the alert rule. Both keys and values are strings, which are used to supplement information such as alert descriptions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;summary&quot;:&quot;Scrape target unreachable&quot;}</p>
         */
        @NameInMap("annotations")
        public java.util.Map<String, String> annotations;

        /**
         * <p>The duration for which the alert condition must be continuously met.</p>
         * 
         * <strong>example:</strong>
         * <p>5m</p>
         */
        @NameInMap("duration")
        public String duration;

        /**
         * <p>The name of the group to which the alert rule belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>infra_targets</p>
         */
        @NameInMap("group")
        public String group;

        /**
         * <p>The labels of the alert rule. Both keys and values are strings, which can be used to filter rules.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;team&quot;:&quot;platform&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The severity level of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>P4</p>
         */
        @NameInMap("level")
        public String level;

        /**
         * <p>The message content in the alert rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>Scrape target unreachable for 5 consecutive minutes</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The name of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>InstanceDown</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The PromQL expression used to determine whether the alert condition is met.</p>
         * 
         * <strong>example:</strong>
         * <p>up == 0</p>
         */
        @NameInMap("promQL")
        public String promQL;

        public static GetAddonAlertTemplatesResponseBodyRules build(java.util.Map<String, ?> map) throws Exception {
            GetAddonAlertTemplatesResponseBodyRules self = new GetAddonAlertTemplatesResponseBodyRules();
            return TeaModel.build(map, self);
        }

        public GetAddonAlertTemplatesResponseBodyRules setAnnotations(java.util.Map<String, String> annotations) {
            this.annotations = annotations;
            return this;
        }
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        public GetAddonAlertTemplatesResponseBodyRules setDuration(String duration) {
            this.duration = duration;
            return this;
        }
        public String getDuration() {
            return this.duration;
        }

        public GetAddonAlertTemplatesResponseBodyRules setGroup(String group) {
            this.group = group;
            return this;
        }
        public String getGroup() {
            return this.group;
        }

        public GetAddonAlertTemplatesResponseBodyRules setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public GetAddonAlertTemplatesResponseBodyRules setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public GetAddonAlertTemplatesResponseBodyRules setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetAddonAlertTemplatesResponseBodyRules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAddonAlertTemplatesResponseBodyRules setPromQL(String promQL) {
            this.promQL = promQL;
            return this;
        }
        public String getPromQL() {
            return this.promQL;
        }

    }

}
