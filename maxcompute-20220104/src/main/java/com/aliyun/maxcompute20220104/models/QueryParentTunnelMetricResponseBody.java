// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryParentTunnelMetricResponseBody extends TeaModel {
    /**
     * <p>The level-1 Tunnel slot metrics and their time series data.</p>
     */
    @NameInMap("data")
    public QueryParentTunnelMetricResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request. You can provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static QueryParentTunnelMetricResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryParentTunnelMetricResponseBody self = new QueryParentTunnelMetricResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryParentTunnelMetricResponseBody setData(QueryParentTunnelMetricResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryParentTunnelMetricResponseBodyData getData() {
        return this.data;
    }

    public QueryParentTunnelMetricResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public QueryParentTunnelMetricResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public QueryParentTunnelMetricResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public QueryParentTunnelMetricResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class QueryParentTunnelMetricResponseBodyDataMetrics extends TeaModel {
        /**
         * <p>The dimension label of the time series. The actual key name varies depending on the grouping method.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;quota&quot;:&quot;default&quot;}</p>
         */
        @NameInMap("metric")
        public java.util.Map<String, String> metric;

        /**
         * <p>The list of time series data points. Each point contains a timestamp and a slot metric value in sequence.</p>
         */
        @NameInMap("values")
        public java.util.List<java.util.List<Double>> values;

        public static QueryParentTunnelMetricResponseBodyDataMetrics build(java.util.Map<String, ?> map) throws Exception {
            QueryParentTunnelMetricResponseBodyDataMetrics self = new QueryParentTunnelMetricResponseBodyDataMetrics();
            return TeaModel.build(map, self);
        }

        public QueryParentTunnelMetricResponseBodyDataMetrics setMetric(java.util.Map<String, String> metric) {
            this.metric = metric;
            return this;
        }
        public java.util.Map<String, String> getMetric() {
            return this.metric;
        }

        public QueryParentTunnelMetricResponseBodyDataMetrics setValues(java.util.List<java.util.List<Double>> values) {
            this.values = values;
            return this;
        }
        public java.util.List<java.util.List<Double>> getValues() {
            return this.values;
        }

    }

    public static class QueryParentTunnelMetricResponseBodyData extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This field is not populated by this operation.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("category")
        @Deprecated
        public String category;

        /**
         * <p>The metric time series grouped by dimension. An empty array is returned if no data is found.</p>
         */
        @NameInMap("metrics")
        public java.util.List<QueryParentTunnelMetricResponseBodyDataMetrics> metrics;

        /**
         * <p>The name of the requested metric.</p>
         * 
         * <strong>example:</strong>
         * <p>slot_usage</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The actual sampling interval used, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("period")
        public Long period;

        public static QueryParentTunnelMetricResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryParentTunnelMetricResponseBodyData self = new QueryParentTunnelMetricResponseBodyData();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public QueryParentTunnelMetricResponseBodyData setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public QueryParentTunnelMetricResponseBodyData setMetrics(java.util.List<QueryParentTunnelMetricResponseBodyDataMetrics> metrics) {
            this.metrics = metrics;
            return this;
        }
        public java.util.List<QueryParentTunnelMetricResponseBodyDataMetrics> getMetrics() {
            return this.metrics;
        }

        public QueryParentTunnelMetricResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public QueryParentTunnelMetricResponseBodyData setPeriod(Long period) {
            this.period = period;
            return this;
        }
        public Long getPeriod() {
            return this.period;
        }

    }

}
