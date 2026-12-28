// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAddonMetricsResponseBody extends TeaModel {
    @NameInMap("groups")
    public java.util.List<GetAddonMetricsResponseBodyGroups> groups;

    /**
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
         * <strong>example:</strong>
         * <p>应用ID</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>appId</p>
         */
        @NameInMap("key")
        public String key;

        /**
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
         * <strong>example:</strong>
         * <p>应用ID</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>appId</p>
         */
        @NameInMap("key")
        public String key;

        /**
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
         * <strong>example:</strong>
         * <p>任务执行耗时</p>
         */
        @NameInMap("description")
        public String description;

        @NameInMap("labels")
        public java.util.List<GetAddonMetricsResponseBodyGroupsMetricsLabels> labels;

        /**
         * <strong>example:</strong>
         * <p>job_cost_time</p>
         */
        @NameInMap("metric")
        public String metric;

        /**
         * <strong>example:</strong>
         * <p>Gauge</p>
         */
        @NameInMap("type")
        public String type;

        /**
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
         * <strong>example:</strong>
         * <p>app_overview</p>
         */
        @NameInMap("group")
        public String group;

        @NameInMap("labels")
        public java.util.List<GetAddonMetricsResponseBodyGroupsLabels> labels;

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
