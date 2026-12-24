// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusMetricsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records returned.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The list of metrics.</p>
     */
    @NameInMap("prometheusMetrics")
    public java.util.List<ListPrometheusMetricsResponseBodyPrometheusMetrics> prometheusMetrics;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8FDE2569-626B-5176-9844-28877A*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of metrics.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListPrometheusMetricsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusMetricsResponseBody self = new ListPrometheusMetricsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPrometheusMetricsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPrometheusMetricsResponseBody setPrometheusMetrics(java.util.List<ListPrometheusMetricsResponseBodyPrometheusMetrics> prometheusMetrics) {
        this.prometheusMetrics = prometheusMetrics;
        return this;
    }
    public java.util.List<ListPrometheusMetricsResponseBodyPrometheusMetrics> getPrometheusMetrics() {
        return this.prometheusMetrics;
    }

    public ListPrometheusMetricsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPrometheusMetricsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListPrometheusMetricsResponseBodyPrometheusMetrics extends TeaModel {
        /**
         * <p>The number of metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>14</p>
         */
        @NameInMap("count")
        public String count;

        /**
         * <p>The billing type. Valid values: Basic, Custom.</p>
         * 
         * <strong>example:</strong>
         * <p>Basic</p>
         */
        @NameInMap("feeType")
        public String feeType;

        /**
         * <p>The job to which the metric belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("job")
        public String job;

        /**
         * <p>The metric name.</p>
         * 
         * <strong>example:</strong>
         * <p>pg_ms_memusage_mem_usage</p>
         */
        @NameInMap("metric")
        public String metric;

        /**
         * <p>The percentage of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>10%</p>
         */
        @NameInMap("percent")
        public String percent;

        public static ListPrometheusMetricsResponseBodyPrometheusMetrics build(java.util.Map<String, ?> map) throws Exception {
            ListPrometheusMetricsResponseBodyPrometheusMetrics self = new ListPrometheusMetricsResponseBodyPrometheusMetrics();
            return TeaModel.build(map, self);
        }

        public ListPrometheusMetricsResponseBodyPrometheusMetrics setCount(String count) {
            this.count = count;
            return this;
        }
        public String getCount() {
            return this.count;
        }

        public ListPrometheusMetricsResponseBodyPrometheusMetrics setFeeType(String feeType) {
            this.feeType = feeType;
            return this;
        }
        public String getFeeType() {
            return this.feeType;
        }

        public ListPrometheusMetricsResponseBodyPrometheusMetrics setJob(String job) {
            this.job = job;
            return this;
        }
        public String getJob() {
            return this.job;
        }

        public ListPrometheusMetricsResponseBodyPrometheusMetrics setMetric(String metric) {
            this.metric = metric;
            return this;
        }
        public String getMetric() {
            return this.metric;
        }

        public ListPrometheusMetricsResponseBodyPrometheusMetrics setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

    }

}
