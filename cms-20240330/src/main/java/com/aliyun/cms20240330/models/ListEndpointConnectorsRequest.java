// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEndpointConnectorsRequest extends TeaModel {
    /**
     * <p>The maximum number of endpoint connectors to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The configuration name used to filter endpoint connectors.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-model</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The pagination token used to retrieve the next page of results. The value is a string. To retrieve the next page, pass the nextToken returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>VGhpcy1pcy1hLXNhbXBsZQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The connector type used for filtering. Valid values: <code>model_service</code> (model service) and <code>agent_app</code> (agent application).</p>
     * 
     * <strong>example:</strong>
     * <p>model_service</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The name of the workspace where the endpoint connectors are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListEndpointConnectorsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEndpointConnectorsRequest self = new ListEndpointConnectorsRequest();
        return TeaModel.build(map, self);
    }

    public ListEndpointConnectorsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEndpointConnectorsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListEndpointConnectorsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEndpointConnectorsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public ListEndpointConnectorsRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
