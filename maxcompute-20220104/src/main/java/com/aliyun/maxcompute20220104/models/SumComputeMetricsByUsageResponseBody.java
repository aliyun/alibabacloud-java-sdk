// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SumComputeMetricsByUsageResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public java.util.List<SumComputeMetricsByUsageResponseBodyData> data;

    /**
     * <p>The HTTP status code.</p>
     * <ul>
     * <li>1xx: Informational - The request was received and is being processed.</li>
     * <li>2xx: Success - The request was successfully received, understood, and accepted.</li>
     * <li>3xx: Redirection - Further action is needed to complete the request.</li>
     * <li>4xx: Client error - The request contains bad syntax or cannot be fulfilled.</li>
     * <li>5xx: Server error - The server failed to fulfill an apparently valid request.</li>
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
     * <p>0bc0598d17544456742466519e6611</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SumComputeMetricsByUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SumComputeMetricsByUsageResponseBody self = new SumComputeMetricsByUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public SumComputeMetricsByUsageResponseBody setData(java.util.List<SumComputeMetricsByUsageResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<SumComputeMetricsByUsageResponseBodyData> getData() {
        return this.data;
    }

    public SumComputeMetricsByUsageResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public SumComputeMetricsByUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics extends TeaModel {
        /**
         * <p>The statistics date. The format is yyyyMMdd.</p>
         * 
         * <strong>example:</strong>
         * <p>20260413</p>
         */
        @NameInMap("dateTime")
        public String dateTime;

        /**
         * <p>The unit of computing usage.</p>
         * 
         * <strong>example:</strong>
         * <p>GBCplx</p>
         */
        @NameInMap("unit")
        public String unit;

        /**
         * <p>The usage.</p>
         * 
         * <strong>example:</strong>
         * <p>1.149683987</p>
         */
        @NameInMap("usage")
        public String usage;

        public static SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics build(java.util.Map<String, ?> map) throws Exception {
            SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics self = new SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics();
            return TeaModel.build(map, self);
        }

        public SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics setDateTime(String dateTime) {
            this.dateTime = dateTime;
            return this;
        }
        public String getDateTime() {
            return this.dateTime;
        }

        public SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

        public SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

    }

    public static class SumComputeMetricsByUsageResponseBodyData extends TeaModel {
        /**
         * <p>The list of daily usage statistics.</p>
         */
        @NameInMap("dailyComputeMetrics")
        public java.util.List<SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics> dailyComputeMetrics;

        /**
         * <p>The metering type.</p>
         * <ul>
         * <li>ComputationSql: Metering data for SQL jobs that operate on internal tables.</li>
         * <li>ComputationSqlOTS: Metering data for SQL jobs that operate on OTS external tables.</li>
         * <li>ComputationSqlOSS: Metering data for SQL jobs that operate on OSS external tables.</li>
         * <li>MapReduce: Metering data for MapReduce jobs.</li>
         * <li>spark: Metering data for Spark jobs.</li>
         * <li>mars: Metering data for Mars jobs.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ComputationSql</p>
         */
        @NameInMap("type")
        public String type;

        public static SumComputeMetricsByUsageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SumComputeMetricsByUsageResponseBodyData self = new SumComputeMetricsByUsageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SumComputeMetricsByUsageResponseBodyData setDailyComputeMetrics(java.util.List<SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics> dailyComputeMetrics) {
            this.dailyComputeMetrics = dailyComputeMetrics;
            return this;
        }
        public java.util.List<SumComputeMetricsByUsageResponseBodyDataDailyComputeMetrics> getDailyComputeMetrics() {
            return this.dailyComputeMetrics;
        }

        public SumComputeMetricsByUsageResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
