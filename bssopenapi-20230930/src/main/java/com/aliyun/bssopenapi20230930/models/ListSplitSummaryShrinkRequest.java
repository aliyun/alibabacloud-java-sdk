// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitSummaryShrinkRequest extends TeaModel {
    /**
     * <p>The common filter conditions. Supports filtering by product, commodity, region, billing item, fee type, resource, account, financial unit, resource group, and split item. Different fields are combined by using the AND operator. Pass only one object for the same field. For more information, see the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;SplitItemId&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;example-bucket&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public String commonFiltersShrink;

    /**
     * <p>The cost category filter conditions. Different objects in the list and multiple values of the same cost category are matched by using the OR operator. The cost category filters are combined with the tag filters and CommonFilters by using the AND operator.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CostCategoriesKey&quot;:&quot;business&quot;,&quot;CostCategoriesValues&quot;:[&quot;commerce&quot;]}]</p>
     */
    @NameInMap("CostCategoriesFilters")
    public String costCategoriesFiltersShrink;

    /**
     * <p>The query scope for enterprises and accounts. If this parameter is not specified, the billing scope of the current account is queried. Specify only one enterprise object per request. The actual accessible scope is limited by permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EcId&quot;:&quot;123456&quot;,&quot;AccountIds&quot;:[1234567890123456]}]</p>
     */
    @NameInMap("EcIdAccountIds")
    public String ecIdAccountIdsShrink;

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
    public String periodShrink;

    /**
     * <p>The resource tag filter conditions. Different objects in the list and multiple values of the same tag key are matched by using the OR operator. The tag filters are combined with the cost category filters and CommonFilters by using the AND operator.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TagKey&quot;:&quot;env&quot;,&quot;TagValues&quot;:[&quot;prod&quot;]}]</p>
     */
    @NameInMap("TagFilters")
    public String tagFiltersShrink;

    public static ListSplitSummaryShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSplitSummaryShrinkRequest self = new ListSplitSummaryShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListSplitSummaryShrinkRequest setCommonFiltersShrink(String commonFiltersShrink) {
        this.commonFiltersShrink = commonFiltersShrink;
        return this;
    }
    public String getCommonFiltersShrink() {
        return this.commonFiltersShrink;
    }

    public ListSplitSummaryShrinkRequest setCostCategoriesFiltersShrink(String costCategoriesFiltersShrink) {
        this.costCategoriesFiltersShrink = costCategoriesFiltersShrink;
        return this;
    }
    public String getCostCategoriesFiltersShrink() {
        return this.costCategoriesFiltersShrink;
    }

    public ListSplitSummaryShrinkRequest setEcIdAccountIdsShrink(String ecIdAccountIdsShrink) {
        this.ecIdAccountIdsShrink = ecIdAccountIdsShrink;
        return this;
    }
    public String getEcIdAccountIdsShrink() {
        return this.ecIdAccountIdsShrink;
    }

    public ListSplitSummaryShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSplitSummaryShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSplitSummaryShrinkRequest setPeriodShrink(String periodShrink) {
        this.periodShrink = periodShrink;
        return this;
    }
    public String getPeriodShrink() {
        return this.periodShrink;
    }

    public ListSplitSummaryShrinkRequest setTagFiltersShrink(String tagFiltersShrink) {
        this.tagFiltersShrink = tagFiltersShrink;
        return this;
    }
    public String getTagFiltersShrink() {
        return this.tagFiltersShrink;
    }

}
