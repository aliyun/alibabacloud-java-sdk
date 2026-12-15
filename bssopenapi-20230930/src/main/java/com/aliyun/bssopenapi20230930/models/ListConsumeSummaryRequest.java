// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeSummaryRequest extends TeaModel {
    /**
     * <p>The common filter conditions. Valid conditions for different fields take effect simultaneously. For supported fields and operations, see Common filtering in the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;ProductCode&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;ecs&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public java.util.List<ListConsumeSummaryRequestCommonFilters> commonFilters;

    /**
     * <p>The aggregation dimension. Valid values:</p>
     * <p><code>BILLING_ITEM</code>: aggregates data by billing item. This is the default value.</p>
     * <p><code>RESOURCE</code>: aggregates data by resource.</p>
     * <p><code>PRODUCT</code>: aggregates data by product.</p>
     * <p><code>ACCOUNT</code>: aggregates data by account.</p>
     * 
     * <strong>example:</strong>
     * <p>BILLING_ITEM</p>
     */
    @NameInMap("DimensionType")
    public String dimensionType;

    /**
     * <p>The query scope for enterprises and accounts. If you do not specify this parameter, the default bill scope of the current calling account is used. You can specify only one enterprise object per request, and the actual scope is limited by permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EcId&quot;:&quot;123456&quot;,&quot;AccountIds&quot;:[1234567890123456]}]</p>
     */
    @NameInMap("EcIdAccountIds")
    public java.util.List<ListConsumeSummaryRequestEcIdAccountIds> ecIdAccountIds;

    /**
     * <p>The maximum number of records expected to be returned for a single query. We recommend that you explicitly pass a positive integer. Keep this value unchanged during pagination. The actual number of returned records may be less than this value.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page query. Do not specify this parameter for the first query. For subsequent queries, pass the value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The query time range, which specifies the time granularity, start time, and end time.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Granularity&quot;:&quot;DAILY&quot;,&quot;StartTime&quot;:&quot;2026-10-01&quot;,&quot;EndTime&quot;:&quot;2026-10-07&quot;}</p>
     */
    @NameInMap("Period")
    public ListConsumeSummaryRequestPeriod period;

    public static ListConsumeSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeSummaryRequest self = new ListConsumeSummaryRequest();
        return TeaModel.build(map, self);
    }

    public ListConsumeSummaryRequest setCommonFilters(java.util.List<ListConsumeSummaryRequestCommonFilters> commonFilters) {
        this.commonFilters = commonFilters;
        return this;
    }
    public java.util.List<ListConsumeSummaryRequestCommonFilters> getCommonFilters() {
        return this.commonFilters;
    }

    public ListConsumeSummaryRequest setDimensionType(String dimensionType) {
        this.dimensionType = dimensionType;
        return this;
    }
    public String getDimensionType() {
        return this.dimensionType;
    }

    public ListConsumeSummaryRequest setEcIdAccountIds(java.util.List<ListConsumeSummaryRequestEcIdAccountIds> ecIdAccountIds) {
        this.ecIdAccountIds = ecIdAccountIds;
        return this;
    }
    public java.util.List<ListConsumeSummaryRequestEcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
    }

    public ListConsumeSummaryRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConsumeSummaryRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConsumeSummaryRequest setPeriod(ListConsumeSummaryRequestPeriod period) {
        this.period = period;
        return this;
    }
    public ListConsumeSummaryRequestPeriod getPeriod() {
        return this.period;
    }

    public static class ListConsumeSummaryRequestCommonFilters extends TeaModel {
        /**
         * <p>The name of the filter field. For supported fields and operations, see Common filtering in the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>ProductCode</p>
         */
        @NameInMap("FilterField")
        public String filterField;

        /**
         * <p>The operator. Default value: <code>IN</code>. <code>IN</code> indicates inclusion or exact match, <code>NOT</code> indicates exclusion, and <code>PREFIX</code> indicates prefix match. For the specific support scope, see Common filtering in the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The filter values always use a string array, even for single values, Boolean values, and account IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs&quot;]</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static ListConsumeSummaryRequestCommonFilters build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeSummaryRequestCommonFilters self = new ListConsumeSummaryRequestCommonFilters();
            return TeaModel.build(map, self);
        }

        public ListConsumeSummaryRequestCommonFilters setFilterField(String filterField) {
            this.filterField = filterField;
            return this;
        }
        public String getFilterField() {
            return this.filterField;
        }

        public ListConsumeSummaryRequestCommonFilters setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public ListConsumeSummaryRequestCommonFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class ListConsumeSummaryRequestEcIdAccountIds extends TeaModel {
        /**
         * <p>The list of account IDs to be queried. This parameter is required when an enterprise object is passed. If the entire EcIdAccountIds parameter is omitted, the data of the current calling account is queried by default.</p>
         * 
         * <strong>example:</strong>
         * <p>[1234567890123456]</p>
         */
        @NameInMap("AccountIds")
        public java.util.List<Long> accountIds;

        /**
         * <p>The ID of the enterprise entity.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("EcId")
        public String ecId;

        public static ListConsumeSummaryRequestEcIdAccountIds build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeSummaryRequestEcIdAccountIds self = new ListConsumeSummaryRequestEcIdAccountIds();
            return TeaModel.build(map, self);
        }

        public ListConsumeSummaryRequestEcIdAccountIds setAccountIds(java.util.List<Long> accountIds) {
            this.accountIds = accountIds;
            return this;
        }
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        public ListConsumeSummaryRequestEcIdAccountIds setEcId(String ecId) {
            this.ecId = ecId;
            return this;
        }
        public String getEcId() {
            return this.ecId;
        }

    }

    public static class ListConsumeSummaryRequestPeriod extends TeaModel {
        /**
         * <p>If you query data by month, only one month is supported per query. The value must be the same as the start month, and the format is <code>yyyy-MM</code>.</p>
         * <p>If you query data by day, this parameter is required, and the format is <code>yyyy-MM-dd</code>. The end date cannot be earlier than the start date, and the start and end dates must be in the same month.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-07</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>Valid values: <code>MONTHLY</code>: aggregates data by month. <code>DAILY</code>: aggregates data by day.</p>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        @NameInMap("Granularity")
        public String granularity;

        /**
         * <p>If you query data by month, the format is <code>yyyy-MM</code>.</p>
         * <p>If you query data by day, the format is <code>yyyy-MM-dd</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-01</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static ListConsumeSummaryRequestPeriod build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeSummaryRequestPeriod self = new ListConsumeSummaryRequestPeriod();
            return TeaModel.build(map, self);
        }

        public ListConsumeSummaryRequestPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListConsumeSummaryRequestPeriod setGranularity(String granularity) {
            this.granularity = granularity;
            return this;
        }
        public String getGranularity() {
            return this.granularity;
        }

        public ListConsumeSummaryRequestPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

}
