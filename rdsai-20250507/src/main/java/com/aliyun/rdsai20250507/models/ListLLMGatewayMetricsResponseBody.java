// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListLLMGatewayMetricsResponseBody extends TeaModel {
    /**
     * <p>The time granularity of the returned metric data.</p>
     * 
     * <strong>example:</strong>
     * <p>minute</p>
     */
    @NameInMap("Granularity")
    public String granularity;

    /**
     * <p>The list of metric series. Each element contains the metric key, model name, unit, and list of data points.</p>
     */
    @NameInMap("MetricItems")
    public java.util.List<ListLLMGatewayMetricsResponseBodyMetricItems> metricItems;

    /**
     * <p>The metric type for the current request. Valid values: tokenPerMinute, requestPerMinute, errorRequestPerMinute, and timeToFirstToken.</p>
     * 
     * <strong>example:</strong>
     * <p>tokenPerMinute</p>
     */
    @NameInMap("MetricType")
    public String metricType;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>ABCDEF77-41B5-5F9E-81E8-93DFDD379024</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListLLMGatewayMetricsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLLMGatewayMetricsResponseBody self = new ListLLMGatewayMetricsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLLMGatewayMetricsResponseBody setGranularity(String granularity) {
        this.granularity = granularity;
        return this;
    }
    public String getGranularity() {
        return this.granularity;
    }

    public ListLLMGatewayMetricsResponseBody setMetricItems(java.util.List<ListLLMGatewayMetricsResponseBodyMetricItems> metricItems) {
        this.metricItems = metricItems;
        return this;
    }
    public java.util.List<ListLLMGatewayMetricsResponseBodyMetricItems> getMetricItems() {
        return this.metricItems;
    }

    public ListLLMGatewayMetricsResponseBody setMetricType(String metricType) {
        this.metricType = metricType;
        return this;
    }
    public String getMetricType() {
        return this.metricType;
    }

    public ListLLMGatewayMetricsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints extends TeaModel {
        /**
         * <p>The UNIX timestamp of the minute for the data point, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1779799200000</p>
         */
        @NameInMap("Timestamp")
        public Long timestamp;

        /**
         * <p>The metric value, returned as a string.</p>
         * 
         * <strong>example:</strong>
         * <p>16022</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints build(java.util.Map<String, ?> map) throws Exception {
            ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints self = new ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints();
            return TeaModel.build(map, self);
        }

        public ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public Long getTimestamp() {
            return this.timestamp;
        }

        public ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListLLMGatewayMetricsResponseBodyMetricItems extends TeaModel {
        /**
         * <p>The list of minute-level data points for the metric series.</p>
         */
        @NameInMap("DataPoints")
        public java.util.List<ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints> dataPoints;

        /**
         * <p>The metric key. For tokenPerMinute, the returned values can be inputTokens, outputTokens, implicitCachedTokens, explicitCachedTokens, and totalTokens. For requestPerMinute, the returned value is requestPerMinute. For errorRequestPerMinute, the returned value is the HTTP status code. For timeToFirstToken, the returned values can be averageTimeToFirstTokenMs, p50TimeToFirstTokenMs, p90TimeToFirstTokenMs, p95TimeToFirstTokenMs, and p99TimeToFirstTokenMs.</p>
         * 
         * <strong>example:</strong>
         * <p>inputTokens</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The name of the model corresponding to the metric series.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The unit of the metric value. The unit is tokens for token usage metrics, count for request and error request metrics, and ms for time to first token metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>tokens</p>
         */
        @NameInMap("Unit")
        public String unit;

        public static ListLLMGatewayMetricsResponseBodyMetricItems build(java.util.Map<String, ?> map) throws Exception {
            ListLLMGatewayMetricsResponseBodyMetricItems self = new ListLLMGatewayMetricsResponseBodyMetricItems();
            return TeaModel.build(map, self);
        }

        public ListLLMGatewayMetricsResponseBodyMetricItems setDataPoints(java.util.List<ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints> dataPoints) {
            this.dataPoints = dataPoints;
            return this;
        }
        public java.util.List<ListLLMGatewayMetricsResponseBodyMetricItemsDataPoints> getDataPoints() {
            return this.dataPoints;
        }

        public ListLLMGatewayMetricsResponseBodyMetricItems setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListLLMGatewayMetricsResponseBodyMetricItems setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public ListLLMGatewayMetricsResponseBodyMetricItems setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

}
