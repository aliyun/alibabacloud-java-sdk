// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTagValuesRequest extends TeaModel {
    /**
     * <p>The tag category used for filtering. Valid values:</p>
     * <ul>
     * <li>all: All tags.</li>
     * <li>custom: Custom tags.</li>
     * <li>system: System tags.
     * Default value: all.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("category")
    public String category;

    /**
     * <p>The tag key for which to list values.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>env</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>The maximum number of tag values to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. This parameter is optional for the first query. To query the next page, pass the nextToken value from the previous response as is, and keep the resourceType, key, and category parameters unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>cGFnaW5hdGlvbi10b2tlbi1mb3JtYXQtZXhhbXBsZS1vbmx5</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The resource type for which to query tag values, such as Workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Workspace</p>
     */
    @NameInMap("resourceType")
    public String resourceType;

    public static ListTagValuesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTagValuesRequest self = new ListTagValuesRequest();
        return TeaModel.build(map, self);
    }

    public ListTagValuesRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public ListTagValuesRequest setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public ListTagValuesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTagValuesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTagValuesRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

}
