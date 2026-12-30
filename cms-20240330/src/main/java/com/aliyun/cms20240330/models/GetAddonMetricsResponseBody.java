// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAddonMetricsResponseBody extends TeaModel {
    /**
     * <p>The list of metric groups for the add-on.</p>
     */
    @NameInMap("groups")
    public java.util.List<GetAddonMetricsResponseBodyGroups> groups;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAddonMetricsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAddonMetricsResponseBody self = new GetAddonMetricsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAddonMetricsResponseBody setGroups(java.util.List<GetAddonMetricsResponseBodyGroups> groups) {
        this.groups = groups;
        return this;
    }
    public java.util.List<GetAddonMetricsResponseBodyGroups> getGroups() {
        return this.groups;
    }

    public GetAddonMetricsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAddonMetricsResponseBodyGroupsLabels extends TeaModel {
        /**
         * <p>The description of the group label.</p>
         * 
         * <strong>example:</strong>
         * <p>Application ID</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The key of the group label.</p>
         * 
         * <strong>example:</strong>
         * <p>appId</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The source identifier of the group label. This field is returned when the source value is not empty and is omitted when the value is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>console</p>
         */
        @NameInMap("source")
        public String source;

        public static GetAddonMetricsResponseBodyGroupsLabels build(java.util.Map<String, ?> map) throws Exception {
            GetAddonMetricsResponseBodyGroupsLabels self = new GetAddonMetricsResponseBodyGroupsLabels();
            return TeaModel.build(map, self);
        }

        public GetAddonMetricsResponseBodyGroupsLabels setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetAddonMetricsResponseBodyGroupsLabels setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetAddonMetricsResponseBodyGroupsLabels setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

    public static class GetAddonMetricsResponseBodyGroupsMetricsLabels extends TeaModel {
        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Application ID</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The key of the metric label.</p>
         * 
         * <strong>example:</strong>
         * <p>appId</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The business source.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("source")
        public String source;

        public static GetAddonMetricsResponseBodyGroupsMetricsLabels build(java.util.Map<String, ?> map) throws Exception {
            GetAddonMetricsResponseBodyGroupsMetricsLabels self = new GetAddonMetricsResponseBodyGroupsMetricsLabels();
            return TeaModel.build(map, self);
        }

        public GetAddonMetricsResponseBodyGroupsMetricsLabels setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetAddonMetricsResponseBodyGroupsMetricsLabels setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetAddonMetricsResponseBodyGroupsMetricsLabels setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

    public static class GetAddonMetricsResponseBodyGroupsMetrics extends TeaModel {
        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Task execution duration</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The list of label definitions for the metric.</p>
         */
        @NameInMap("labels")
        public java.util.List<GetAddonMetricsResponseBodyGroupsMetricsLabels> labels;

        /**
         * <p>The name of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>job_cost_time</p>
         */
        @NameInMap("metric")
        public String metric;

        /**
         * <p>The metric type, such as <code>Counter</code> or <code>Gauge</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Gauge</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The unit.</p>
         * 
         * <strong>example:</strong>
         * <p>s</p>
         */
        @NameInMap("unit")
        public String unit;

        public static GetAddonMetricsResponseBodyGroupsMetrics build(java.util.Map<String, ?> map) throws Exception {
            GetAddonMetricsResponseBodyGroupsMetrics self = new GetAddonMetricsResponseBodyGroupsMetrics();
            return TeaModel.build(map, self);
        }

        public GetAddonMetricsResponseBodyGroupsMetrics setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetAddonMetricsResponseBodyGroupsMetrics setLabels(java.util.List<GetAddonMetricsResponseBodyGroupsMetricsLabels> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.List<GetAddonMetricsResponseBodyGroupsMetricsLabels> getLabels() {
            return this.labels;
        }

        public GetAddonMetricsResponseBodyGroupsMetrics setMetric(String metric) {
            this.metric = metric;
            return this;
        }
        public String getMetric() {
            return this.metric;
        }

        public GetAddonMetricsResponseBodyGroupsMetrics setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetAddonMetricsResponseBodyGroupsMetrics setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetAddonMetricsResponseBodyGroups extends TeaModel {
        /**
         * <p>The name of the metric group.</p>
         * 
         * <strong>example:</strong>
         * <p>app_overview</p>
         */
        @NameInMap("group")
        public String group;

        /**
         * <p>The list of label definitions for the metric group.</p>
         */
        @NameInMap("labels")
        public java.util.List<GetAddonMetricsResponseBodyGroupsLabels> labels;

        /**
         * <p>The list of metrics in the group.</p>
         */
        @NameInMap("metrics")
        public java.util.List<GetAddonMetricsResponseBodyGroupsMetrics> metrics;

        public static GetAddonMetricsResponseBodyGroups build(java.util.Map<String, ?> map) throws Exception {
            GetAddonMetricsResponseBodyGroups self = new GetAddonMetricsResponseBodyGroups();
            return TeaModel.build(map, self);
        }

        public GetAddonMetricsResponseBodyGroups setGroup(String group) {
            this.group = group;
            return this;
        }
        public String getGroup() {
            return this.group;
        }

        public GetAddonMetricsResponseBodyGroups setLabels(java.util.List<GetAddonMetricsResponseBodyGroupsLabels> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.List<GetAddonMetricsResponseBodyGroupsLabels> getLabels() {
            return this.labels;
        }

        public GetAddonMetricsResponseBodyGroups setMetrics(java.util.List<GetAddonMetricsResponseBodyGroupsMetrics> metrics) {
            this.metrics = metrics;
            return this;
        }
        public java.util.List<GetAddonMetricsResponseBodyGroupsMetrics> getMetrics() {
            return this.metrics;
        }

    }

}
