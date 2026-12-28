// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEndpointConnectorsResponseBody extends TeaModel {
    /**
     * <p>The list of endpoint connectors returned in the current query.</p>
     */
    @NameInMap("endpointConnectors")
    public java.util.List<ListEndpointConnectorsResponseBodyEndpointConnectors> endpointConnectors;

    /**
     * <p>The maximum number of items returned per page during paging in the current paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to retrieve the next page of results. The value is a string. To retrieve the next page, pass the nextToken returned in the current response to the next request.</p>
     * 
     * <strong>example:</strong>
     * <p>c2FtcGxlLXBhZ2UtMw==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7D21C4A9-6BE3-4E50-92D8-157AC6B034FE</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of endpoint connectors that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListEndpointConnectorsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEndpointConnectorsResponseBody self = new ListEndpointConnectorsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEndpointConnectorsResponseBody setEndpointConnectors(java.util.List<ListEndpointConnectorsResponseBodyEndpointConnectors> endpointConnectors) {
        this.endpointConnectors = endpointConnectors;
        return this;
    }
    public java.util.List<ListEndpointConnectorsResponseBodyEndpointConnectors> getEndpointConnectors() {
        return this.endpointConnectors;
    }

    public ListEndpointConnectorsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEndpointConnectorsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEndpointConnectorsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEndpointConnectorsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListEndpointConnectorsResponseBodyEndpointConnectors extends TeaModel {
        /**
         * <p>The display alias of the endpoint connector.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo model</p>
         */
        @NameInMap("alias")
        public String alias;

        /**
         * <p>The ID of the endpoint connector.</p>
         * 
         * <strong>example:</strong>
         * <p>connector-demo-001</p>
         */
        @NameInMap("connectorId")
        public String connectorId;

        /**
         * <p>The time when the endpoint connector was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816000</p>
         */
        @NameInMap("createdAt")
        public Integer createdAt;

        /**
         * <p>The configuration description of the endpoint connector.</p>
         * 
         * <strong>example:</strong>
         * <p>Model service connector for demonstration</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The service endpoint URL configured for the endpoint connector.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://model.example.com">https://model.example.com</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The configuration name of the endpoint connector. The name is unique within the same workspace and connector type.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-model</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The extended configuration specific to the connector type. Each key represents a configuration item, and the value is a string. The actual properties depend on the connector configuration. The example shows the key-value structure of custom properties.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;model&quot;:&quot;demo-model&quot;}</p>
         */
        @NameInMap("properties")
        public java.util.Map<String, String> properties;

        /**
         * <p>The connector type. Valid values: <code>model_service</code> (model service) and <code>agent_app</code> (agent application).</p>
         * 
         * <strong>example:</strong>
         * <p>model_service</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The time when the endpoint connector was updated.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816600</p>
         */
        @NameInMap("updatedAt")
        public Integer updatedAt;

        /**
         * <p>The name of the workspace to which the endpoint connector belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListEndpointConnectorsResponseBodyEndpointConnectors build(java.util.Map<String, ?> map) throws Exception {
            ListEndpointConnectorsResponseBodyEndpointConnectors self = new ListEndpointConnectorsResponseBodyEndpointConnectors();
            return TeaModel.build(map, self);
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setConnectorId(String connectorId) {
            this.connectorId = connectorId;
            return this;
        }
        public String getConnectorId() {
            return this.connectorId;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setCreatedAt(Integer createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public Integer getCreatedAt() {
            return this.createdAt;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setProperties(java.util.Map<String, String> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, String> getProperties() {
            return this.properties;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setUpdatedAt(Integer updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public Integer getUpdatedAt() {
            return this.updatedAt;
        }

        public ListEndpointConnectorsResponseBodyEndpointConnectors setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
