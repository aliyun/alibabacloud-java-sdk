// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitDetailSummaryRequest extends TeaModel {
    /**
     * <p>The list of common filter conditions. Each item specifies the filter field, matching operation, and values through FilterField, Operation, and Values. For supported combinations, refer to the supplementary description of request parameters below.</p>
     */
    @NameInMap("CommonFilters")
    public java.util.List<ListSplitDetailSummaryRequestCommonFilters> commonFilters;

    /**
     * <p>Filters results by cost category. Each condition specifies a cost category name and the category values to match.</p>
     */
    @NameInMap("CostCategoriesFilters")
    public java.util.List<ListSplitDetailSummaryRequestCostCategoriesFilters> costCategoriesFilters;

    /**
     * <p>The list of enterprises and accounts. If this parameter is empty, the current account is queried.</p>
     */
    @NameInMap("EcIdAccountIds")
    public java.util.List<ListSplitDetailSummaryRequestEcIdAccountIds> ecIdAccountIds;

    /**
     * <p>The maximum number of split bill summary records returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The ID of the primary sales site. If this parameter is empty, the ID of the sales site to which the current user belongs is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>26842</p>
     */
    @NameInMap("Nbid")
    public String nbid;

    /**
     * <p>The pagination cursor. Omit this parameter for the first query. To query the next page, pass the NextToken returned from the previous page as is, and keep the billing cycle and filter conditions consistent.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The billing cycle and time granularity for the query. For daily queries, specify a date range within the same billing month. For monthly queries, specify a single billing month.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Period")
    public ListSplitDetailSummaryRequestPeriod period;

    /**
     * <p>Filters results by custom tags on cloud resources. Each condition specifies a tag key and the values to match.</p>
     */
    @NameInMap("TagFilters")
    public java.util.List<ListSplitDetailSummaryRequestTagFilters> tagFilters;

    public static ListSplitDetailSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSplitDetailSummaryRequest self = new ListSplitDetailSummaryRequest();
        return TeaModel.build(map, self);
    }

    public ListSplitDetailSummaryRequest setCommonFilters(java.util.List<ListSplitDetailSummaryRequestCommonFilters> commonFilters) {
        this.commonFilters = commonFilters;
        return this;
    }
    public java.util.List<ListSplitDetailSummaryRequestCommonFilters> getCommonFilters() {
        return this.commonFilters;
    }

    public ListSplitDetailSummaryRequest setCostCategoriesFilters(java.util.List<ListSplitDetailSummaryRequestCostCategoriesFilters> costCategoriesFilters) {
        this.costCategoriesFilters = costCategoriesFilters;
        return this;
    }
    public java.util.List<ListSplitDetailSummaryRequestCostCategoriesFilters> getCostCategoriesFilters() {
        return this.costCategoriesFilters;
    }

    public ListSplitDetailSummaryRequest setEcIdAccountIds(java.util.List<ListSplitDetailSummaryRequestEcIdAccountIds> ecIdAccountIds) {
        this.ecIdAccountIds = ecIdAccountIds;
        return this;
    }
    public java.util.List<ListSplitDetailSummaryRequestEcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
    }

    public ListSplitDetailSummaryRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSplitDetailSummaryRequest setNbid(String nbid) {
        this.nbid = nbid;
        return this;
    }
    public String getNbid() {
        return this.nbid;
    }

    public ListSplitDetailSummaryRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSplitDetailSummaryRequest setPeriod(ListSplitDetailSummaryRequestPeriod period) {
        this.period = period;
        return this;
    }
    public ListSplitDetailSummaryRequestPeriod getPeriod() {
        return this.period;
    }

    public ListSplitDetailSummaryRequest setTagFilters(java.util.List<ListSplitDetailSummaryRequestTagFilters> tagFilters) {
        this.tagFilters = tagFilters;
        return this;
    }
    public java.util.List<ListSplitDetailSummaryRequestTagFilters> getTagFilters() {
        return this.tagFilters;
    }

    public static class ListSplitDetailSummaryRequestCommonFilters extends TeaModel {
        /**
         * <p>The name of the field used for filtering. For example, ProductCode represents the product code, and FinanceUnitId represents the financial unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ProductCode</p>
         */
        @NameInMap("FilterField")
        public String filterField;

        /**
         * <p>The matching operation. IN matches the given values. NOT excludes the given values. PREFIX matches by literal prefix. If omitted, IN is used. For the operations supported by each field, refer to the description below.</p>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The list of string values to match with the FilterField. For example, to query Elastic Compute Service (ECS) by ProductCode, pass <code>[&quot;ecs&quot;]</code>.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static ListSplitDetailSummaryRequestCommonFilters build(java.util.Map<String, ?> map) throws Exception {
            ListSplitDetailSummaryRequestCommonFilters self = new ListSplitDetailSummaryRequestCommonFilters();
            return TeaModel.build(map, self);
        }

        public ListSplitDetailSummaryRequestCommonFilters setFilterField(String filterField) {
            this.filterField = filterField;
            return this;
        }
        public String getFilterField() {
            return this.filterField;
        }

        public ListSplitDetailSummaryRequestCommonFilters setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public ListSplitDetailSummaryRequestCommonFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class ListSplitDetailSummaryRequestCostCategoriesFilters extends TeaModel {
        /**
         * <p>The cost category name used for filtering.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Business line</p>
         */
        @NameInMap("CostCategoriesKey")
        public String costCategoriesKey;

        /**
         * <p>The list of cost category values to match. If this parameter is omitted or an empty array is passed, records are filtered by the CostCategoriesKey, matching all records that have this cost category.</p>
         */
        @NameInMap("CostCategoriesValues")
        public java.util.List<String> costCategoriesValues;

        public static ListSplitDetailSummaryRequestCostCategoriesFilters build(java.util.Map<String, ?> map) throws Exception {
            ListSplitDetailSummaryRequestCostCategoriesFilters self = new ListSplitDetailSummaryRequestCostCategoriesFilters();
            return TeaModel.build(map, self);
        }

        public ListSplitDetailSummaryRequestCostCategoriesFilters setCostCategoriesKey(String costCategoriesKey) {
            this.costCategoriesKey = costCategoriesKey;
            return this;
        }
        public String getCostCategoriesKey() {
            return this.costCategoriesKey;
        }

        public ListSplitDetailSummaryRequestCostCategoriesFilters setCostCategoriesValues(java.util.List<String> costCategoriesValues) {
            this.costCategoriesValues = costCategoriesValues;
            return this;
        }
        public java.util.List<String> getCostCategoriesValues() {
            return this.costCategoriesValues;
        }

    }

    public static class ListSplitDetailSummaryRequestEcIdAccountIds extends TeaModel {
        /**
         * <p>The list of account IDs to access. If this parameter is empty, all accounts under the current entity ID are selected.</p>
         */
        @NameInMap("AccountIds")
        public java.util.List<Long> accountIds;

        /**
         * <p>The ID of the enterprise entity.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        @NameInMap("EcId")
        public String ecId;

        public static ListSplitDetailSummaryRequestEcIdAccountIds build(java.util.Map<String, ?> map) throws Exception {
            ListSplitDetailSummaryRequestEcIdAccountIds self = new ListSplitDetailSummaryRequestEcIdAccountIds();
            return TeaModel.build(map, self);
        }

        public ListSplitDetailSummaryRequestEcIdAccountIds setAccountIds(java.util.List<Long> accountIds) {
            this.accountIds = accountIds;
            return this;
        }
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        public ListSplitDetailSummaryRequestEcIdAccountIds setEcId(String ecId) {
            this.ecId = ecId;
            return this;
        }
        public String getEcId() {
            return this.ecId;
        }

    }

    public static class ListSplitDetailSummaryRequestPeriod extends TeaModel {
        /**
         * <p>Required for daily aggregation. Specify the end date in the YYYY-MM-DD format. The end date can be the same as the start date, but it must fall within the same billing month and cannot be earlier than the start date. For monthly aggregation, this parameter is optional. If specified, it must be the same as StartTime.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-06</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The aggregation granularity. DAILY aggregates data by billing date. MONTHLY aggregates data by billing month.</p>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        @NameInMap("Granularity")
        public String granularity;

        /**
         * <p>Required. For daily aggregation, specify the start date in the YYYY-MM-DD format. For monthly aggregation, specify the billing month in the YYYY-MM format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-06</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static ListSplitDetailSummaryRequestPeriod build(java.util.Map<String, ?> map) throws Exception {
            ListSplitDetailSummaryRequestPeriod self = new ListSplitDetailSummaryRequestPeriod();
            return TeaModel.build(map, self);
        }

        public ListSplitDetailSummaryRequestPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListSplitDetailSummaryRequestPeriod setGranularity(String granularity) {
            this.granularity = granularity;
            return this;
        }
        public String getGranularity() {
            return this.granularity;
        }

        public ListSplitDetailSummaryRequestPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

    public static class ListSplitDetailSummaryRequestTagFilters extends TeaModel {
        /**
         * <p>The resource tag key used for filtering.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The list of tag values to match. If this parameter is omitted or an empty array is passed, resources are filtered by the TagKey, matching all resources that have this tag key.</p>
         */
        @NameInMap("TagValues")
        public java.util.List<String> tagValues;

        public static ListSplitDetailSummaryRequestTagFilters build(java.util.Map<String, ?> map) throws Exception {
            ListSplitDetailSummaryRequestTagFilters self = new ListSplitDetailSummaryRequestTagFilters();
            return TeaModel.build(map, self);
        }

        public ListSplitDetailSummaryRequestTagFilters setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public ListSplitDetailSummaryRequestTagFilters setTagValues(java.util.List<String> tagValues) {
            this.tagValues = tagValues;
            return this;
        }
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

    }

}
