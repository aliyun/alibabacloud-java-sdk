// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitSummaryRequest extends TeaModel {
    /**
     * <p>The common filter conditions. Supports filtering by product, commodity, region, billing item, fee type, resource, account, financial unit, resource group, and split item. Different fields are combined by using the AND operator. Pass only one object for the same field. For more information, see the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;SplitItemId&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;example-bucket&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public java.util.List<ListSplitSummaryRequestCommonFilters> commonFilters;

    /**
     * <p>The cost category filter conditions. Different objects in the list and multiple values of the same cost category are matched by using the OR operator. The cost category filters are combined with the tag filters and CommonFilters by using the AND operator.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CostCategoriesKey&quot;:&quot;business&quot;,&quot;CostCategoriesValues&quot;:[&quot;commerce&quot;]}]</p>
     */
    @NameInMap("CostCategoriesFilters")
    public java.util.List<ListSplitSummaryRequestCostCategoriesFilters> costCategoriesFilters;

    /**
     * <p>The query scope for enterprises and accounts. If this parameter is not specified, the billing scope of the current account is queried. Specify only one enterprise object per request. The actual accessible scope is limited by permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EcId&quot;:&quot;123456&quot;,&quot;AccountIds&quot;:[1234567890123456]}]</p>
     */
    @NameInMap("EcIdAccountIds")
    public java.util.List<ListSplitSummaryRequestEcIdAccountIds> ecIdAccountIds;

    /**
     * <p>The maximum number of records expected to return per page. This parameter is used together with <code>NextToken</code>. Pass a positive integer. Explicitly set this parameter and keep it unchanged during pagination. The actual number of returned records may be less than this value.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for querying the next page. Do not specify this parameter for the first query. For subsequent queries, pass the <code>NextToken</code> value returned in the previous response. The query ends when the token is empty or no longer returned. Do not construct or parse the token yourself. Keep <code>Period</code>, account scope, all filter conditions, and <code>MaxResults</code> consistent during pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-example</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The query time range. This parameter is required for business logic and includes Granularity, StartTime, and EndTime. You can query only one billing month per request. If specified, this parameter overrides the legacy flat time parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Granularity&quot;:&quot;DAILY&quot;,&quot;StartTime&quot;:&quot;2026-09-01&quot;,&quot;EndTime&quot;:&quot;2026-09-07&quot;}</p>
     */
    @NameInMap("Period")
    public ListSplitSummaryRequestPeriod period;

    /**
     * <p>The resource tag filter conditions. Different objects in the list and multiple values of the same tag key are matched by using the OR operator. The tag filters are combined with the cost category filters and CommonFilters by using the AND operator.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TagKey&quot;:&quot;env&quot;,&quot;TagValues&quot;:[&quot;prod&quot;]}]</p>
     */
    @NameInMap("TagFilters")
    public java.util.List<ListSplitSummaryRequestTagFilters> tagFilters;

    public static ListSplitSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSplitSummaryRequest self = new ListSplitSummaryRequest();
        return TeaModel.build(map, self);
    }

    public ListSplitSummaryRequest setCommonFilters(java.util.List<ListSplitSummaryRequestCommonFilters> commonFilters) {
        this.commonFilters = commonFilters;
        return this;
    }
    public java.util.List<ListSplitSummaryRequestCommonFilters> getCommonFilters() {
        return this.commonFilters;
    }

    public ListSplitSummaryRequest setCostCategoriesFilters(java.util.List<ListSplitSummaryRequestCostCategoriesFilters> costCategoriesFilters) {
        this.costCategoriesFilters = costCategoriesFilters;
        return this;
    }
    public java.util.List<ListSplitSummaryRequestCostCategoriesFilters> getCostCategoriesFilters() {
        return this.costCategoriesFilters;
    }

    public ListSplitSummaryRequest setEcIdAccountIds(java.util.List<ListSplitSummaryRequestEcIdAccountIds> ecIdAccountIds) {
        this.ecIdAccountIds = ecIdAccountIds;
        return this;
    }
    public java.util.List<ListSplitSummaryRequestEcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
    }

    public ListSplitSummaryRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSplitSummaryRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSplitSummaryRequest setPeriod(ListSplitSummaryRequestPeriod period) {
        this.period = period;
        return this;
    }
    public ListSplitSummaryRequestPeriod getPeriod() {
        return this.period;
    }

    public ListSplitSummaryRequest setTagFilters(java.util.List<ListSplitSummaryRequestTagFilters> tagFilters) {
        this.tagFilters = tagFilters;
        return this;
    }
    public java.util.List<ListSplitSummaryRequestTagFilters> getTagFilters() {
        return this.tagFilters;
    }

    public static class ListSplitSummaryRequestCommonFilters extends TeaModel {
        /**
         * <p>The name of the filter field. This parameter is required when setting conditions. For supported fields and matching rules, see the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>SplitItemId</p>
         */
        @NameInMap("FilterField")
        public String filterField;

        /**
         * <p>The matching method, which is case-insensitive. If this parameter is not specified or is empty, the default value is IN. Valid values: IN (includes), NOT (excludes), and PREFIX (literal prefix match). For the supported scope of each field, see the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The filter values. This parameter is always a string array. Use an array even for a single value, a Boolean value, or an account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example-bucket&quot;]</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static ListSplitSummaryRequestCommonFilters build(java.util.Map<String, ?> map) throws Exception {
            ListSplitSummaryRequestCommonFilters self = new ListSplitSummaryRequestCommonFilters();
            return TeaModel.build(map, self);
        }

        public ListSplitSummaryRequestCommonFilters setFilterField(String filterField) {
            this.filterField = filterField;
            return this;
        }
        public String getFilterField() {
            return this.filterField;
        }

        public ListSplitSummaryRequestCommonFilters setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public ListSplitSummaryRequestCommonFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class ListSplitSummaryRequestCostCategoriesFilters extends TeaModel {
        /**
         * <p>The cost category name. It cannot be empty or contain only whitespace characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>business</p>
         */
        @NameInMap("CostCategoriesKey")
        public String costCategoriesKey;

        /**
         * <p>The list of cost category values. The system matches any given value under the specified cost category. If this parameter is not specified or an empty array is passed, only the existence of the cost category is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;commerce&quot;]</p>
         */
        @NameInMap("CostCategoriesValues")
        public java.util.List<String> costCategoriesValues;

        public static ListSplitSummaryRequestCostCategoriesFilters build(java.util.Map<String, ?> map) throws Exception {
            ListSplitSummaryRequestCostCategoriesFilters self = new ListSplitSummaryRequestCostCategoriesFilters();
            return TeaModel.build(map, self);
        }

        public ListSplitSummaryRequestCostCategoriesFilters setCostCategoriesKey(String costCategoriesKey) {
            this.costCategoriesKey = costCategoriesKey;
            return this;
        }
        public String getCostCategoriesKey() {
            return this.costCategoriesKey;
        }

        public ListSplitSummaryRequestCostCategoriesFilters setCostCategoriesValues(java.util.List<String> costCategoriesValues) {
            this.costCategoriesValues = costCategoriesValues;
            return this;
        }
        public java.util.List<String> getCostCategoriesValues() {
            return this.costCategoriesValues;
        }

    }

    public static class ListSplitSummaryRequestEcIdAccountIds extends TeaModel {
        /**
         * <p>The list of account IDs to access. If this parameter is empty, all accounts under the current enterprise entity are selected. The actual scope is limited by permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>[1234567890123456]</p>
         */
        @NameInMap("AccountIds")
        public java.util.List<Long> accountIds;

        /**
         * <p>The enterprise entity ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("EcId")
        public String ecId;

        public static ListSplitSummaryRequestEcIdAccountIds build(java.util.Map<String, ?> map) throws Exception {
            ListSplitSummaryRequestEcIdAccountIds self = new ListSplitSummaryRequestEcIdAccountIds();
            return TeaModel.build(map, self);
        }

        public ListSplitSummaryRequestEcIdAccountIds setAccountIds(java.util.List<Long> accountIds) {
            this.accountIds = accountIds;
            return this;
        }
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        public ListSplitSummaryRequestEcIdAccountIds setEcId(String ecId) {
            this.ecId = ecId;
            return this;
        }
        public String getEcId() {
            return this.ecId;
        }

    }

    public static class ListSplitSummaryRequestPeriod extends TeaModel {
        /**
         * <p>The end time, which is inclusive. This parameter is required for <code>DAILY</code> and must be in the <code>yyyy-MM-dd</code> format. It cannot be earlier than <code>StartTime</code> and must be in the same month as <code>StartTime</code>. For <code>MONTHLY</code>, this parameter is optional. If specified, it must be the same as <code>StartTime</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-07</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The time granularity. This parameter is required for business logic and is case-insensitive. Valid values: DAILY (aggregates by day) and MONTHLY (aggregates by month).</p>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        @NameInMap("Granularity")
        public String granularity;

        /**
         * <p>The start time. This parameter is required for business logic and is inclusive. The format is yyyy-MM for MONTHLY and yyyy-MM-dd for DAILY.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-01</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static ListSplitSummaryRequestPeriod build(java.util.Map<String, ?> map) throws Exception {
            ListSplitSummaryRequestPeriod self = new ListSplitSummaryRequestPeriod();
            return TeaModel.build(map, self);
        }

        public ListSplitSummaryRequestPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListSplitSummaryRequestPeriod setGranularity(String granularity) {
            this.granularity = granularity;
            return this;
        }
        public String getGranularity() {
            return this.granularity;
        }

        public ListSplitSummaryRequestPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

    public static class ListSplitSummaryRequestTagFilters extends TeaModel {
        /**
         * <p>The tag key. It cannot be empty or contain only whitespace characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>env</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The list of tag values. The system matches any given value under the specified tag key. If this parameter is not specified or an empty array is passed, only the existence of the tag key is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;prod&quot;]</p>
         */
        @NameInMap("TagValues")
        public java.util.List<String> tagValues;

        public static ListSplitSummaryRequestTagFilters build(java.util.Map<String, ?> map) throws Exception {
            ListSplitSummaryRequestTagFilters self = new ListSplitSummaryRequestTagFilters();
            return TeaModel.build(map, self);
        }

        public ListSplitSummaryRequestTagFilters setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public ListSplitSummaryRequestTagFilters setTagValues(java.util.List<String> tagValues) {
            this.tagValues = tagValues;
            return this;
        }
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

    }

}
