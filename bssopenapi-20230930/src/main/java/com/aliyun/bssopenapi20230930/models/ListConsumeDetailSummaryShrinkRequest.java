// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeDetailSummaryShrinkRequest extends TeaModel {
    /**
     * <p>The list of billing filter conditions. Each item specifies a field, a matching method, and candidate values. Multiple fields can be combined for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;ProductCode&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;ecs&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public String commonFiltersShrink;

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
    public String ecIdAccountIdsShrink;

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
    public String periodShrink;

    public static ListConsumeDetailSummaryShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeDetailSummaryShrinkRequest self = new ListConsumeDetailSummaryShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListConsumeDetailSummaryShrinkRequest setCommonFiltersShrink(String commonFiltersShrink) {
        this.commonFiltersShrink = commonFiltersShrink;
        return this;
    }
    public String getCommonFiltersShrink() {
        return this.commonFiltersShrink;
    }

    public ListConsumeDetailSummaryShrinkRequest setDimensionType(String dimensionType) {
        this.dimensionType = dimensionType;
        return this;
    }
    public String getDimensionType() {
        return this.dimensionType;
    }

    public ListConsumeDetailSummaryShrinkRequest setEcIdAccountIdsShrink(String ecIdAccountIdsShrink) {
        this.ecIdAccountIdsShrink = ecIdAccountIdsShrink;
        return this;
    }
    public String getEcIdAccountIdsShrink() {
        return this.ecIdAccountIdsShrink;
    }

    public ListConsumeDetailSummaryShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConsumeDetailSummaryShrinkRequest setNbid(String nbid) {
        this.nbid = nbid;
        return this;
    }
    public String getNbid() {
        return this.nbid;
    }

    public ListConsumeDetailSummaryShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConsumeDetailSummaryShrinkRequest setPeriodShrink(String periodShrink) {
        this.periodShrink = periodShrink;
        return this;
    }
    public String getPeriodShrink() {
        return this.periodShrink;
    }

}
