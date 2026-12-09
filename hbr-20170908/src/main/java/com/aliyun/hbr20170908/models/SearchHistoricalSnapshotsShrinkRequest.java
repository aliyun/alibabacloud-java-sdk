// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class SearchHistoricalSnapshotsShrinkRequest extends TeaModel {
    /**
     * <p>The edition type. Valid values: BASIC and STANDARD. Default value: STANDARD.</p>
     * 
     * <strong>example:</strong>
     * <p>BASIC</p>
     */
    @NameInMap("Edition")
    public String edition;

    /**
     * <p>The maximum number of entries to return for this query. If you only want to obtain the total number of entries without retrieving specific data, set Limit to 0. In this case, no entries are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The token that is used to retrieve the next page of snapshots.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sort order. Default value: ASC. Valid values:</p>
     * <ul>
     * <li>ASC: ascending order.</li>
     * <li>DESC: descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ASC</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The query conditions. The following code provides an example of the Query parameter:</p>
     * <pre><code>[
     *   {
     *     &quot;field&quot;: &quot;VaultId&quot;,
     *     &quot;value&quot;: &quot;v-0003rf9m*****qx5&quot;,
     *     &quot;operation&quot;: &quot;MATCH_TERM&quot;
     *   },
     *   {
     *     &quot;field&quot;: &quot;InstanceId&quot;,
     *     &quot;value&quot;: &quot;i-bp1i20zq2*****e9368m&quot;,
     *     &quot;operation&quot;: &quot;MATCH_TERM&quot;
     *   },
     *   {
     *     &quot;field&quot;: &quot;PlanId&quot;,
     *     &quot;value&quot;: &quot;plan-0005vk*****gkd1iu4f&quot;,
     *     &quot;operation&quot;: &quot;MATCH_TERM&quot;
     *   },
     *   {
     *     &quot;field&quot;: &quot;CompleteTime&quot;,
     *     &quot;value&quot;: &quot;1626769913&quot;,
     *     &quot;operation&quot;: &quot;GREATER_THAN_OR_EQUAL&quot;
     *   }
     * ]
     * </code></pre>
     * <ul>
     * <li><p>Supported fields:</p>
     * <ul>
     * <li>VaultId: required. The vault ID.</li>
     * <li>InstanceId: required only when SourceType is set to ECS_FILE. The ECS instance ID.</li>
     * <li>Bucket: required only when SourceType is set to OSS. The OSS bucket name.</li>
     * <li>FileSystemId: required only when SourceType is set to NAS. The NAS file system ID.</li>
     * <li>CreateTime: required only when SourceType is set to NAS. The time when the NAS file system was created.</li>
     * <li>CompleteTime: the time when the snapshot was completed.</li>
     * <li>PlanId: the backup plan ID.</li>
     * </ul>
     * </li>
     * <li><p>Supported operations:</p>
     * <ul>
     * <li>MATCH_TERM: exact match.</li>
     * <li>GREATER_THAN: greater than.</li>
     * <li>GREATER_THAN_OR_EQUAL: greater than or equal to.</li>
     * <li>LESS_THAN: less than.</li>
     * <li>LESS_THAN_OR_EQUAL: less than or equal to.</li>
     * <li>BETWEEN: range. The value is a JSON array in the format of <code>[lower bound, upper bound]</code>.</li>
     * <li>IN: in a set. The value is an array.</li>
     * <li>NOT_IN: not in a set. The value is an array.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[   {     &quot;field&quot;: &quot;VaultId&quot;,     &quot;value&quot;: &quot;v-0003rf9m17pap3ltpqx5&quot;,     &quot;operation&quot;: &quot;MATCH_TERM&quot;   },   {     &quot;field&quot;: &quot;InstanceId&quot;,     &quot;value&quot;: &quot;i-bp1i20zq2wuzdie9368m&quot;,     &quot;operation&quot;: &quot;MATCH_TERM&quot;   },   {     &quot;field&quot;: &quot;PlanId&quot;,     &quot;value&quot;: &quot;plan-0005vkqhpesqgkd1iu4f&quot;,     &quot;operation&quot;: &quot;MATCH_TERM&quot;   },   {     &quot;field&quot;: &quot;CompleteTime&quot;,     &quot;value&quot;: 1626769913,     &quot;operation&quot;: &quot;GREATER_THAN_OR_EQUAL&quot;   } ]</p>
     */
    @NameInMap("Query")
    public String queryShrink;

    /**
     * <p>The field used for sorting.</p>
     * 
     * <strong>example:</strong>
     * <p>CreatedTime</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The data source type. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: ECS file backup snapshots.</li>
     * <li><strong>OSS</strong>: Alibaba Cloud OSS backup snapshots.</li>
     * <li><strong>NAS</strong>: Alibaba Cloud NAS backup snapshots.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    public static SearchHistoricalSnapshotsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchHistoricalSnapshotsShrinkRequest self = new SearchHistoricalSnapshotsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SearchHistoricalSnapshotsShrinkRequest setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public SearchHistoricalSnapshotsShrinkRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public SearchHistoricalSnapshotsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public SearchHistoricalSnapshotsShrinkRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public SearchHistoricalSnapshotsShrinkRequest setQueryShrink(String queryShrink) {
        this.queryShrink = queryShrink;
        return this;
    }
    public String getQueryShrink() {
        return this.queryShrink;
    }

    public SearchHistoricalSnapshotsShrinkRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public SearchHistoricalSnapshotsShrinkRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

}
