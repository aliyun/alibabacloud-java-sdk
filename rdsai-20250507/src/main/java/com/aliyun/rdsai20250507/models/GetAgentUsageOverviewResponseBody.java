// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetAgentUsageOverviewResponseBody extends TeaModel {
    /**
     * <p>The total settled Credit usage and daily trends for the specified month. Credit values are returned as strings with one decimal place.</p>
     */
    @NameInMap("Data")
    public GetAgentUsageOverviewResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>20B57C06-AB61-4A87-9F43-D3AD4399319F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAgentUsageOverviewResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentUsageOverviewResponseBody self = new GetAgentUsageOverviewResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentUsageOverviewResponseBody setData(GetAgentUsageOverviewResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAgentUsageOverviewResponseBodyData getData() {
        return this.data;
    }

    public GetAgentUsageOverviewResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAgentUsageOverviewResponseBodyDataSeries extends TeaModel {
        /**
         * <p>The settled usage for the grouping item on the specified day, measured in Credits.</p>
         * 
         * <strong>example:</strong>
         * <p>48.5</p>
         */
        @NameInMap("Credits")
        public String credits;

        /**
         * <p>The date to which the usage belongs in YYYY-MM-DD format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02</p>
         */
        @NameInMap("Day")
        public String day;

        /**
         * <p>The grouping item. The value is determined by GroupBy. For example, when grouped by source, chat indicates a regular conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>chat</p>
         */
        @NameInMap("Key")
        public String key;

        public static GetAgentUsageOverviewResponseBodyDataSeries build(java.util.Map<String, ?> map) throws Exception {
            GetAgentUsageOverviewResponseBodyDataSeries self = new GetAgentUsageOverviewResponseBodyDataSeries();
            return TeaModel.build(map, self);
        }

        public GetAgentUsageOverviewResponseBodyDataSeries setCredits(String credits) {
            this.credits = credits;
            return this;
        }
        public String getCredits() {
            return this.credits;
        }

        public GetAgentUsageOverviewResponseBodyDataSeries setDay(String day) {
            this.day = day;
            return this;
        }
        public String getDay() {
            return this.day;
        }

        public GetAgentUsageOverviewResponseBodyDataSeries setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

    }

    public static class GetAgentUsageOverviewResponseBodyDataTotals extends TeaModel {
        /**
         * <p>The free quota deducted for the specified month, measured in Credits.</p>
         * 
         * <strong>example:</strong>
         * <p>162.4</p>
         */
        @NameInMap("Free")
        public String free;

        /**
         * <p>The settled plan-included usage for the specified month, measured in Credits.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0</p>
         */
        @NameInMap("Included")
        public String included;

        /**
         * <p>The settled pay-as-you-go usage for the specified month, measured in Credits.</p>
         * 
         * <strong>example:</strong>
         * <p>86.4</p>
         */
        @NameInMap("Postpay")
        public String postpay;

        public static GetAgentUsageOverviewResponseBodyDataTotals build(java.util.Map<String, ?> map) throws Exception {
            GetAgentUsageOverviewResponseBodyDataTotals self = new GetAgentUsageOverviewResponseBodyDataTotals();
            return TeaModel.build(map, self);
        }

        public GetAgentUsageOverviewResponseBodyDataTotals setFree(String free) {
            this.free = free;
            return this;
        }
        public String getFree() {
            return this.free;
        }

        public GetAgentUsageOverviewResponseBodyDataTotals setIncluded(String included) {
            this.included = included;
            return this;
        }
        public String getIncluded() {
            return this.included;
        }

        public GetAgentUsageOverviewResponseBodyDataTotals setPostpay(String postpay) {
            this.postpay = postpay;
            return this;
        }
        public String getPostpay() {
            return this.postpay;
        }

    }

    public static class GetAgentUsageOverviewResponseBodyData extends TeaModel {
        /**
         * <p>The grouping dimension for usage trends. Valid values: source (source), model (model), or usage_type (usage type).</p>
         * 
         * <strong>example:</strong>
         * <p>source</p>
         */
        @NameInMap("GroupBy")
        public String groupBy;

        /**
         * <p>The month to which the usage belongs in YYYY-MM format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12</p>
         */
        @NameInMap("Month")
        public String month;

        /**
         * <p>The usage records grouped by day and the specified dimension.</p>
         */
        @NameInMap("Series")
        public java.util.List<GetAgentUsageOverviewResponseBodyDataSeries> series;

        /**
         * <p>The sum of free, pay-as-you-go, and plan-included usage for the specified month, measured in Credits.</p>
         * 
         * <strong>example:</strong>
         * <p>248.8</p>
         */
        @NameInMap("TotalCredits")
        public String totalCredits;

        /**
         * <p>The Credits aggregated by usage type for the specified month.</p>
         */
        @NameInMap("Totals")
        public GetAgentUsageOverviewResponseBodyDataTotals totals;

        public static GetAgentUsageOverviewResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAgentUsageOverviewResponseBodyData self = new GetAgentUsageOverviewResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAgentUsageOverviewResponseBodyData setGroupBy(String groupBy) {
            this.groupBy = groupBy;
            return this;
        }
        public String getGroupBy() {
            return this.groupBy;
        }

        public GetAgentUsageOverviewResponseBodyData setMonth(String month) {
            this.month = month;
            return this;
        }
        public String getMonth() {
            return this.month;
        }

        public GetAgentUsageOverviewResponseBodyData setSeries(java.util.List<GetAgentUsageOverviewResponseBodyDataSeries> series) {
            this.series = series;
            return this;
        }
        public java.util.List<GetAgentUsageOverviewResponseBodyDataSeries> getSeries() {
            return this.series;
        }

        public GetAgentUsageOverviewResponseBodyData setTotalCredits(String totalCredits) {
            this.totalCredits = totalCredits;
            return this;
        }
        public String getTotalCredits() {
            return this.totalCredits;
        }

        public GetAgentUsageOverviewResponseBodyData setTotals(GetAgentUsageOverviewResponseBodyDataTotals totals) {
            this.totals = totals;
            return this;
        }
        public GetAgentUsageOverviewResponseBodyDataTotals getTotals() {
            return this.totals;
        }

    }

}
