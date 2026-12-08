// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListResourceCategoriesRequest extends TeaModel {
    /**
     * <p>The maximum number of records to return in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. If there is a next page, this field has a return value. As long as this parameter returns data, there is a next page. You can use the returned NextToken as a request parameter to retrieve the next page of data until the return value is Null, which indicates that all data has been retrieved.</p>
     * 
     * <strong>example:</strong>
     * <p>cae**********699</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The resource category ID. Optional. If specified, only the specified resource category is queried. If not specified, all resource categories are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>rc-123****7890</p>
     */
    @NameInMap("ResourceCategoryId")
    public String resourceCategoryId;

    public static ListResourceCategoriesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListResourceCategoriesRequest self = new ListResourceCategoriesRequest();
        return TeaModel.build(map, self);
    }

    public ListResourceCategoriesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListResourceCategoriesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListResourceCategoriesRequest setResourceCategoryId(String resourceCategoryId) {
        this.resourceCategoryId = resourceCategoryId;
        return this;
    }
    public String getResourceCategoryId() {
        return this.resourceCategoryId;
    }

}
