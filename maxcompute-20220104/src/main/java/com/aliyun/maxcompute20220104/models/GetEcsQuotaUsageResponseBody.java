// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetEcsQuotaUsageResponseBody extends TeaModel {
    /**
     * <p>The metric data and chart configurations for ECS quota usage.</p>
     */
    @NameInMap("data")
    public GetEcsQuotaUsageResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID. You can use this ID to locate server call logs.</p>
     * 
     * <strong>example:</strong>
     * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetEcsQuotaUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEcsQuotaUsageResponseBody self = new GetEcsQuotaUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEcsQuotaUsageResponseBody setData(GetEcsQuotaUsageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetEcsQuotaUsageResponseBodyData getData() {
        return this.data;
    }

    public GetEcsQuotaUsageResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetEcsQuotaUsageResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetEcsQuotaUsageResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetEcsQuotaUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetEcsQuotaUsageResponseBodyDataPlot extends TeaModel {
        /**
         * <p>The title of the chart.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU resources</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The resource type of the chart. Valid values: cpu (CPU) and memory (memory).</p>
         * 
         * <strong>example:</strong>
         * <p>cpu</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The name of the metric displayed in the chart.</p>
         */
        @NameInMap("yAxis")
        public java.util.List<String> yAxis;

        public static GetEcsQuotaUsageResponseBodyDataPlot build(java.util.Map<String, ?> map) throws Exception {
            GetEcsQuotaUsageResponseBodyDataPlot self = new GetEcsQuotaUsageResponseBodyDataPlot();
            return TeaModel.build(map, self);
        }

        public GetEcsQuotaUsageResponseBodyDataPlot setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public GetEcsQuotaUsageResponseBodyDataPlot setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetEcsQuotaUsageResponseBodyDataPlot setYAxis(java.util.List<String> yAxis) {
            this.yAxis = yAxis;
            return this;
        }
        public java.util.List<String> getYAxis() {
            return this.yAxis;
        }

    }

    public static class GetEcsQuotaUsageResponseBodyData extends TeaModel {
        /**
         * <p>The time series of ECS quota usage, including the sampling time and the corresponding planned and actual resource usage.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;timestamps&quot;:[1726790400000],&quot;planCount&quot;:[16],&quot;runningCount&quot;:[12],&quot;planCountMem&quot;:[64],&quot;runningCountMem&quot;:[48]}</p>
         */
        @NameInMap("metrics")
        public java.util.Map<String, ?> metrics;

        /**
         * <p>The chart configurations used to display CPU and memory usage.</p>
         */
        @NameInMap("plot")
        public java.util.List<GetEcsQuotaUsageResponseBodyDataPlot> plot;

        public static GetEcsQuotaUsageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetEcsQuotaUsageResponseBodyData self = new GetEcsQuotaUsageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetEcsQuotaUsageResponseBodyData setMetrics(java.util.Map<String, ?> metrics) {
            this.metrics = metrics;
            return this;
        }
        public java.util.Map<String, ?> getMetrics() {
            return this.metrics;
        }

        public GetEcsQuotaUsageResponseBodyData setPlot(java.util.List<GetEcsQuotaUsageResponseBodyDataPlot> plot) {
            this.plot = plot;
            return this;
        }
        public java.util.List<GetEcsQuotaUsageResponseBodyDataPlot> getPlot() {
            return this.plot;
        }

    }

}
