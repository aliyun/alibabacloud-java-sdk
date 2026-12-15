// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeSummaryShrinkRequest extends TeaModel {
    /**
     * <p>The common filter conditions. Valid conditions for different fields take effect simultaneously. For supported fields and operations, see Common filtering in the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;FilterField&quot;:&quot;ProductCode&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;ecs&quot;]}]</p>
     */
    @NameInMap("CommonFilters")
    public String commonFiltersShrink;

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
    public String ecIdAccountIdsShrink;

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
    public String periodShrink;

    public static ListConsumeSummaryShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeSummaryShrinkRequest self = new ListConsumeSummaryShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListConsumeSummaryShrinkRequest setCommonFiltersShrink(String commonFiltersShrink) {
        this.commonFiltersShrink = commonFiltersShrink;
        return this;
    }
    public String getCommonFiltersShrink() {
        return this.commonFiltersShrink;
    }

    public ListConsumeSummaryShrinkRequest setDimensionType(String dimensionType) {
        this.dimensionType = dimensionType;
        return this;
    }
    public String getDimensionType() {
        return this.dimensionType;
    }

    public ListConsumeSummaryShrinkRequest setEcIdAccountIdsShrink(String ecIdAccountIdsShrink) {
        this.ecIdAccountIdsShrink = ecIdAccountIdsShrink;
        return this;
    }
    public String getEcIdAccountIdsShrink() {
        return this.ecIdAccountIdsShrink;
    }

    public ListConsumeSummaryShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConsumeSummaryShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConsumeSummaryShrinkRequest setPeriodShrink(String periodShrink) {
        this.periodShrink = periodShrink;
        return this;
    }
    public String getPeriodShrink() {
        return this.periodShrink;
    }

}
