// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMetricResponseBody extends TeaModel {
    @NameInMap("data")
    public GetMetricResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static GetMetricResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMetricResponseBody self = new GetMetricResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMetricResponseBody setData(GetMetricResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMetricResponseBodyData getData() {
        return this.data;
    }

    public GetMetricResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMetricResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetMetricResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetMetricResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMetricResponseBodyDataMetrics extends TeaModel {
        @NameInMap("metric")
        public java.util.Map<String, String> metric;

        @NameInMap("values")
        public java.util.List<java.util.List<Double>> values;

        public static GetMetricResponseBodyDataMetrics build(java.util.Map<String, ?> map) throws Exception {
            GetMetricResponseBodyDataMetrics self = new GetMetricResponseBodyDataMetrics();
            return TeaModel.build(map, self);
        }

        public GetMetricResponseBodyDataMetrics setMetric(java.util.Map<String, String> metric) {
            this.metric = metric;
            return this;
        }
        public java.util.Map<String, String> getMetric() {
            return this.metric;
        }

        public GetMetricResponseBodyDataMetrics setValues(java.util.List<java.util.List<Double>> values) {
            this.values = values;
            return this;
        }
        public java.util.List<java.util.List<Double>> getValues() {
            return this.values;
        }

    }

    public static class GetMetricResponseBodyData extends TeaModel {
        @NameInMap("category")
        public String category;

        @NameInMap("metrics")
        public java.util.List<GetMetricResponseBodyDataMetrics> metrics;

        @NameInMap("name")
        public String name;

        @NameInMap("period")
        public Long period;

        public static GetMetricResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMetricResponseBodyData self = new GetMetricResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMetricResponseBodyData setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public GetMetricResponseBodyData setMetrics(java.util.List<GetMetricResponseBodyDataMetrics> metrics) {
            this.metrics = metrics;
            return this;
        }
        public java.util.List<GetMetricResponseBodyDataMetrics> getMetrics() {
            return this.metrics;
        }

        public GetMetricResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMetricResponseBodyData setPeriod(Long period) {
            this.period = period;
            return this;
        }
        public Long getPeriod() {
            return this.period;
        }

    }

}
