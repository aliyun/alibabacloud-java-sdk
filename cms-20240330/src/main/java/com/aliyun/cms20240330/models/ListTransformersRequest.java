// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTransformersRequest extends TeaModel {
    /**
     * <p>The sort order of the returned versions. Valid values:</p>
     * <ul>
     * <li>asc: Ascending order. </li>
     * <li>desc: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("direction")
    public String direction;

    /**
     * <p>Specifies whether the event processing flow is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enable")
    public Boolean enable;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>OCAQV0pBqldexv7EidbIZw==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The sort field.</p>
     * 
     * <strong>example:</strong>
     * <p>id</p>
     */
    @NameInMap("orderBy")
    public String orderBy;

    /**
     * <p>The ID of the event processing flow.</p>
     * 
     * <strong>example:</strong>
     * <p>1123123123123</p>
     */
    @NameInMap("transformerId")
    public String transformerId;

    /**
     * <p>The name of the event processing flow.</p>
     * 
     * <strong>example:</strong>
     * <p>Test processing flow</p>
     */
    @NameInMap("transformerName")
    public String transformerName;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListTransformersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTransformersRequest self = new ListTransformersRequest();
        return TeaModel.build(map, self);
    }

    public ListTransformersRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ListTransformersRequest setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public ListTransformersRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTransformersRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTransformersRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListTransformersRequest setTransformerId(String transformerId) {
        this.transformerId = transformerId;
        return this;
    }
    public String getTransformerId() {
        return this.transformerId;
    }

    public ListTransformersRequest setTransformerName(String transformerName) {
        this.transformerName = transformerName;
        return this;
    }
    public String getTransformerName() {
        return this.transformerName;
    }

    public ListTransformersRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
