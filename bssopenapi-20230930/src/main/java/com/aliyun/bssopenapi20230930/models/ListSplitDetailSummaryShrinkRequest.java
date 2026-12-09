// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitDetailSummaryShrinkRequest extends TeaModel {
    /**
     * <p>The list of common filter conditions. Each item specifies the filter field, matching operation, and values through FilterField, Operation, and Values. For supported combinations, refer to the supplementary description of request parameters below.</p>
     */
    @NameInMap("CommonFilters")
    public String commonFiltersShrink;

    /**
     * <p>Filters results by cost category. Each condition specifies a cost category name and the category values to match.</p>
     */
    @NameInMap("CostCategoriesFilters")
    public String costCategoriesFiltersShrink;

    /**
     * <p>The list of enterprises and accounts. If this parameter is empty, the current account is queried.</p>
     */
    @NameInMap("EcIdAccountIds")
    public String ecIdAccountIdsShrink;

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
    public String periodShrink;

    /**
     * <p>Filters results by custom tags on cloud resources. Each condition specifies a tag key and the values to match.</p>
     */
    @NameInMap("TagFilters")
    public String tagFiltersShrink;

    public static ListSplitDetailSummaryShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSplitDetailSummaryShrinkRequest self = new ListSplitDetailSummaryShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListSplitDetailSummaryShrinkRequest setCommonFiltersShrink(String commonFiltersShrink) {
        this.commonFiltersShrink = commonFiltersShrink;
        return this;
    }
    public String getCommonFiltersShrink() {
        return this.commonFiltersShrink;
    }

    public ListSplitDetailSummaryShrinkRequest setCostCategoriesFiltersShrink(String costCategoriesFiltersShrink) {
        this.costCategoriesFiltersShrink = costCategoriesFiltersShrink;
        return this;
    }
    public String getCostCategoriesFiltersShrink() {
        return this.costCategoriesFiltersShrink;
    }

    public ListSplitDetailSummaryShrinkRequest setEcIdAccountIdsShrink(String ecIdAccountIdsShrink) {
        this.ecIdAccountIdsShrink = ecIdAccountIdsShrink;
        return this;
    }
    public String getEcIdAccountIdsShrink() {
        return this.ecIdAccountIdsShrink;
    }

    public ListSplitDetailSummaryShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSplitDetailSummaryShrinkRequest setNbid(String nbid) {
        this.nbid = nbid;
        return this;
    }
    public String getNbid() {
        return this.nbid;
    }

    public ListSplitDetailSummaryShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSplitDetailSummaryShrinkRequest setPeriodShrink(String periodShrink) {
        this.periodShrink = periodShrink;
        return this;
    }
    public String getPeriodShrink() {
        return this.periodShrink;
    }

    public ListSplitDetailSummaryShrinkRequest setTagFiltersShrink(String tagFiltersShrink) {
        this.tagFiltersShrink = tagFiltersShrink;
        return this;
    }
    public String getTagFiltersShrink() {
        return this.tagFiltersShrink;
    }

}
