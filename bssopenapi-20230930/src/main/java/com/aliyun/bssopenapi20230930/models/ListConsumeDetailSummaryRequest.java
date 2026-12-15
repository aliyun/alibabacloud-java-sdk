// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeDetailSummaryRequest extends TeaModel {
    /**
     * <p>The list of billing filter conditions. Each item specifies a field, a matching method, and candidate values. Multiple fields can be combined for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;ProductCode&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;ecs&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public java.util.List<ListConsumeDetailSummaryRequestCommonFilters> commonFilters;

    /**
     * <p>The aggregation dimension. BILLING_ITEM aggregates by billing item, which is the default value. RESOURCE aggregates by resource. PRODUCT aggregates by product. ACCOUNT aggregates by account.</p>
     * 
     * <strong>example:</strong>
     * <p>BILLING_ITEM</p>
     */
    @NameInMap("DimensionType")
    public String dimensionType;

    /**
     * <p>The enterprises and their accounts to query. If omitted or an empty list is passed, the current account is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EcId&quot;:&quot;100001&quot;,&quot;AccountIds&quot;:[1234567890123456]}]</p>
     */
    @NameInMap("EcIdAccountIds")
    public java.util.List<ListConsumeDetailSummaryRequestEcIdAccountIds> ecIdAccountIds;

    /**
     * <p>The maximum number of summary records to return per page. Specify a positive integer.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The ID of the primary sales site. If omitted, the sales site to which the current user belongs is used.</p>
     * 
     * <strong>example:</strong>
     * <p>26842</p>
     */
    @NameInMap("Nbid")
    public String nbid;

    /**
     * <p>The pagination token. Omit this parameter for the first query. For subsequent queries, pass the NextToken returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJwYWdlIjoyfQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The billing period and time granularity for the query. Specify a date range within the same billing month for daily queries, or a single billing month for monthly queries.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Granularity&quot;:&quot;DAILY&quot;,&quot;StartTime&quot;:&quot;2025-08-06&quot;,&quot;EndTime&quot;:&quot;2025-08-06&quot;}</p>
     */
    @NameInMap("Period")
    public ListConsumeDetailSummaryRequestPeriod period;

    public static ListConsumeDetailSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeDetailSummaryRequest self = new ListConsumeDetailSummaryRequest();
        return TeaModel.build(map, self);
    }

    public ListConsumeDetailSummaryRequest setCommonFilters(java.util.List<ListConsumeDetailSummaryRequestCommonFilters> commonFilters) {
        this.commonFilters = commonFilters;
        return this;
    }
    public java.util.List<ListConsumeDetailSummaryRequestCommonFilters> getCommonFilters() {
        return this.commonFilters;
    }

    public ListConsumeDetailSummaryRequest setDimensionType(String dimensionType) {
        this.dimensionType = dimensionType;
        return this;
    }
    public String getDimensionType() {
        return this.dimensionType;
    }

    public ListConsumeDetailSummaryRequest setEcIdAccountIds(java.util.List<ListConsumeDetailSummaryRequestEcIdAccountIds> ecIdAccountIds) {
        this.ecIdAccountIds = ecIdAccountIds;
        return this;
    }
    public java.util.List<ListConsumeDetailSummaryRequestEcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
    }

    public ListConsumeDetailSummaryRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConsumeDetailSummaryRequest setNbid(String nbid) {
        this.nbid = nbid;
        return this;
    }
    public String getNbid() {
        return this.nbid;
    }

    public ListConsumeDetailSummaryRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConsumeDetailSummaryRequest setPeriod(ListConsumeDetailSummaryRequestPeriod period) {
        this.period = period;
        return this;
    }
    public ListConsumeDetailSummaryRequestPeriod getPeriod() {
        return this.period;
    }

    public static class ListConsumeDetailSummaryRequestCommonFilters extends TeaModel {
        /**
         * <p>The name of the filter field. For example, use ProductCode to filter cloud products and CommodityCode to filter commodities. For available fields and operations, refer to the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>ProductCode</p>
         */
        @NameInMap("FilterField")
        public String filterField;

        /**
         * <p>The matching method. The operator is case-insensitive. IN indicates including any candidate value, which is the default value. NOT indicates excluding candidate values. PREFIX indicates matching a specified prefix. For the operations supported by each field, refer to the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The candidate values for the field. The elements are strings. For example, pass the product code when filtering by cloud product.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs&quot;]</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static ListConsumeDetailSummaryRequestCommonFilters build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeDetailSummaryRequestCommonFilters self = new ListConsumeDetailSummaryRequestCommonFilters();
            return TeaModel.build(map, self);
        }

        public ListConsumeDetailSummaryRequestCommonFilters setFilterField(String filterField) {
            this.filterField = filterField;
            return this;
        }
        public String getFilterField() {
            return this.filterField;
        }

        public ListConsumeDetailSummaryRequestCommonFilters setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public ListConsumeDetailSummaryRequestCommonFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class ListConsumeDetailSummaryRequestEcIdAccountIds extends TeaModel {
        /**
         * <p>The list of account IDs to query under the enterprise. If left empty, all accounts that you have permission to query under the enterprise are selected.</p>
         * 
         * <strong>example:</strong>
         * <p>[1234567890123456]</p>
         */
        @NameInMap("AccountIds")
        public java.util.List<Long> accountIds;

        /**
         * <p>The ID of the enterprise entity to query. Use this parameter together with AccountIds in the same item.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        @NameInMap("EcId")
        public String ecId;

        public static ListConsumeDetailSummaryRequestEcIdAccountIds build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeDetailSummaryRequestEcIdAccountIds self = new ListConsumeDetailSummaryRequestEcIdAccountIds();
            return TeaModel.build(map, self);
        }

        public ListConsumeDetailSummaryRequestEcIdAccountIds setAccountIds(java.util.List<Long> accountIds) {
            this.accountIds = accountIds;
            return this;
        }
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        public ListConsumeDetailSummaryRequestEcIdAccountIds setEcId(String ecId) {
            this.ecId = ecId;
            return this;
        }
        public String getEcId() {
            return this.ecId;
        }

    }

    public static class ListConsumeDetailSummaryRequestPeriod extends TeaModel {
        /**
         * <p>Required for daily aggregation. Specify the end date in YYYY-MM-DD format. The end date can be the same as the start date, must be within the same billing month, and must not be earlier than the start date. Optional for monthly aggregation. If specified, it must be the same as StartTime.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-06</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>Required. DAILY indicates daily aggregation, and MONTHLY indicates monthly aggregation.</p>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        @NameInMap("Granularity")
        public String granularity;

        /**
         * <p>Required. Specify the start date in YYYY-MM-DD format for daily aggregation, or the billing month in YYYY-MM format for monthly aggregation.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-06</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static ListConsumeDetailSummaryRequestPeriod build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeDetailSummaryRequestPeriod self = new ListConsumeDetailSummaryRequestPeriod();
            return TeaModel.build(map, self);
        }

        public ListConsumeDetailSummaryRequestPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListConsumeDetailSummaryRequestPeriod setGranularity(String granularity) {
            this.granularity = granularity;
            return this;
        }
        public String getGranularity() {
            return this.granularity;
        }

        public ListConsumeDetailSummaryRequestPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

}
