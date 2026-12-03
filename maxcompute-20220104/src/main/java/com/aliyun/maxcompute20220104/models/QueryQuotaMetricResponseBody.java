// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryQuotaMetricResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public QueryQuotaMetricResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>plan &quot;***&quot; does not exist</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code.</p>
     * <ul>
     * <li>1xx: Informational. The request was received and is being processed.</li>
     * <li>2xx: Success. The request was successfully received, understood, and accepted by the server.</li>
     * <li>3xx: Redirection. The request was redirected, and further action is required to complete it.</li>
     * <li>4xx: Client error. The request contains invalid parameters or bad syntax, or specific request conditions cannot be met.</li>
     * <li>5xx: Server error. The server cannot fulfill the request due to other reasons.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0b87b7b316643495896551555e855b</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static QueryQuotaMetricResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryQuotaMetricResponseBody self = new QueryQuotaMetricResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryQuotaMetricResponseBody setData(QueryQuotaMetricResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryQuotaMetricResponseBodyData getData() {
        return this.data;
    }

    public QueryQuotaMetricResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public QueryQuotaMetricResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public QueryQuotaMetricResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public QueryQuotaMetricResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class QueryQuotaMetricResponseBodyDataMetrics extends TeaModel {
        /**
         * <p>The metric metadata information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;unit&quot;:&quot;Core&quot;,&quot;type&quot;:&quot;totalUsedCpu&quot;}</p>
         */
        @NameInMap("metric")
        public java.util.Map<String, String> metric;

        /**
         * <p>The time series data.</p>
         */
        @NameInMap("values")
        public java.util.List<java.util.List<Double>> values;

        public static QueryQuotaMetricResponseBodyDataMetrics build(java.util.Map<String, ?> map) throws Exception {
            QueryQuotaMetricResponseBodyDataMetrics self = new QueryQuotaMetricResponseBodyDataMetrics();
            return TeaModel.build(map, self);
        }

        public QueryQuotaMetricResponseBodyDataMetrics setMetric(java.util.Map<String, String> metric) {
            this.metric = metric;
            return this;
        }
        public java.util.Map<String, String> getMetric() {
            return this.metric;
        }

        public QueryQuotaMetricResponseBodyDataMetrics setValues(java.util.List<java.util.List<Double>> values) {
            this.values = values;
            return this;
        }
        public java.util.List<java.util.List<Double>> getValues() {
            return this.values;
        }

    }

    public static class QueryQuotaMetricResponseBodyData extends TeaModel {
        /**
         * <p>Not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Not supported</p>
         */
        @NameInMap("category")
        public String category;

        /**
         * <p>The metric values.</p>
         */
        @NameInMap("metrics")
        public java.util.List<QueryQuotaMetricResponseBodyDataMetrics> metrics;

        /**
         * <p>The name of the monitoring metric.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The step size of the monitoring data.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("period")
        public Long period;

        public static QueryQuotaMetricResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryQuotaMetricResponseBodyData self = new QueryQuotaMetricResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryQuotaMetricResponseBodyData setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public QueryQuotaMetricResponseBodyData setMetrics(java.util.List<QueryQuotaMetricResponseBodyDataMetrics> metrics) {
            this.metrics = metrics;
            return this;
        }
        public java.util.List<QueryQuotaMetricResponseBodyDataMetrics> getMetrics() {
            return this.metrics;
        }

        public QueryQuotaMetricResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public QueryQuotaMetricResponseBodyData setPeriod(Long period) {
            this.period = period;
            return this;
        }
        public Long getPeriod() {
            return this.period;
        }

    }

}
