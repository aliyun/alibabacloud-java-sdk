// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeSummaryRequest extends TeaModel {
    /**
     * <p>The common filter conditions. Valid conditions for different fields take effect simultaneously. For supported fields and operations, see &quot;Common filtering&quot; in the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;ProductCode&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;ecs&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public java.util.List<ListConsumeSummaryRequestCommonFilters> commonFilters;

    /**
     * <p>The summary dimension. Valid values:</p>
     * <p><code>BILLING_ITEM</code>: Summarizes by billing item. This is the default value.</p>
     * <p><code>RESOURCE</code>: Summarizes by resource.</p>
     * <p><code>PRODUCT</code>: Summarizes by product.</p>
     * <p><code>ACCOUNT</code>: Summarizes by account.</p>
     * 
     * <strong>example:</strong>
     * <p>BILLING_ITEM</p>
     */
    @NameInMap("DimensionType")
    public String dimensionType;

    /**
     * <p>The query scope for enterprises and accounts. If not specified, the default billing scope of the current calling account is used. You can specify only one enterprise object in a single request. The actual scope is limited by permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EcId&quot;:&quot;123456&quot;,&quot;AccountIds&quot;:[1234567890123456]}]</p>
     */
    @NameInMap("EcIdAccountIds")
    public java.util.List<ListConsumeSummaryRequestEcIdAccountIds> ecIdAccountIds;

    /**
     * <p>The maximum number of records expected to be returned in a single query. Explicitly pass a positive integer. Keep this value unchanged during pagination. The actual number of returned records may be less than this value.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page query. Omit this parameter for the first query. For subsequent queries, pass the value returned in the previous response.</p>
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
         * <p>The name of the filter field. For supported fields and operations, see &quot;Common filtering&quot; in the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>ProductCode</p>
         */
        @NameInMap("FilterField")
        public String filterField;

        /**
         * <p>The operator. Default value: <code>IN</code>. <code>IN</code> indicates inclusion or exact match. <code>NOT</code> indicates exclusion. <code>PREFIX</code> indicates prefix match. For the specific support scope, see &quot;Common filtering&quot; in the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The filter values. String arrays are always used, even for single values, Boolean values, and account IDs.</p>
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
         * <p>The list of account IDs to query. This parameter is required when an enterprise object is passed. If the entire EcIdAccountIds parameter is omitted, the data of the current calling account is queried by default.</p>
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
         * <p>The end time. For a monthly query, only one month is supported at a time. The value must be the same as the start month and formatted as <code>yyyy-MM</code>.</p>
         * <p>For a daily query, this parameter is required and formatted as <code>yyyy-MM-dd</code>. It cannot be earlier than the start date, and the start and end dates must be in the same month.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-07</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The time granularity. Valid values: <code>MONTHLY</code>: Summarizes by month. <code>DAILY</code>: Summarizes by day.</p>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        @NameInMap("Granularity")
        public String granularity;

        /**
         * <p>The start time. Format for monthly query: <code>yyyy-MM</code>.</p>
         * <p>Format for daily query: <code>yyyy-MM-dd</code>.</p>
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
