// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListContextStoresResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries per page specified in the request. This value is echoed in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page. An empty string indicates that the current page is the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg5MA==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID, which can be used to locate the request during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of context stores.</p>
     */
    @NameInMap("results")
    public java.util.List<ListContextStoresResponseBodyResults> results;

    /**
     * <p>The total number of context stores that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListContextStoresResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListContextStoresResponseBody self = new ListContextStoresResponseBody();
        return TeaModel.build(map, self);
    }

    public ListContextStoresResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListContextStoresResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListContextStoresResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListContextStoresResponseBody setResults(java.util.List<ListContextStoresResponseBodyResults> results) {
        this.results = results;
        return this;
    }
    public java.util.List<ListContextStoresResponseBodyResults> getResults() {
        return this.results;
    }

    public ListContextStoresResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class ListContextStoresResponseBodyResults extends TeaModel {
        /**
         * <p>The name of the AgentSpace to which the context store belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>The name of the context store.</p>
         * 
         * <strong>example:</strong>
         * <p>my-context-store</p>
         */
        @NameInMap("contextStoreName")
        public String contextStoreName;

        /**
         * <p>The type of the context store, such as experience or memory.</p>
         * 
         * <strong>example:</strong>
         * <p>experience</p>
         */
        @NameInMap("contextType")
        public String contextType;

        /**
         * <p>The time when the context store was created. The time is displayed in ISO 8601 UTC format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The description of the context store.</p>
         * 
         * <strong>example:</strong>
         * <p>My context store</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The ID of the region where the context store resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The list of service names. This parameter has a value only for the experience type. It is used together with the data source AgentSpace to locate the trace data source.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;order-service&quot;,&quot;payment-service&quot;]</p>
         */
        @NameInMap("serviceNames")
        public java.util.List<String> serviceNames;

        /**
         * <p>The memory data source type. Valid values: manual, trajectory, and dataset. This parameter has a value only for the memory type.</p>
         * 
         * <strong>example:</strong>
         * <p>trajectory</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The status of the context store. Valid values include ACTIVE, INITIALIZING, and FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The memory storage mode. Valid values: event and upsert. This parameter has a value only for the memory type.</p>
         * 
         * <strong>example:</strong>
         * <p>upsert</p>
         */
        @NameInMap("storageMode")
        public String storageMode;

        /**
         * <p>The actual storage modes of each policy. A hybrid store includes both event and upsert.</p>
         */
        @NameInMap("storageModes")
        public java.util.List<String> storageModes;

        /**
         * <p>The time when the context store was last updated. The time is displayed in ISO 8601 UTC format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-02T00:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static ListContextStoresResponseBodyResults build(java.util.Map<String, ?> map) throws Exception {
            ListContextStoresResponseBodyResults self = new ListContextStoresResponseBodyResults();
            return TeaModel.build(map, self);
        }

        public ListContextStoresResponseBodyResults setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public ListContextStoresResponseBodyResults setContextStoreName(String contextStoreName) {
            this.contextStoreName = contextStoreName;
            return this;
        }
        public String getContextStoreName() {
            return this.contextStoreName;
        }

        public ListContextStoresResponseBodyResults setContextType(String contextType) {
            this.contextType = contextType;
            return this;
        }
        public String getContextType() {
            return this.contextType;
        }

        public ListContextStoresResponseBodyResults setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListContextStoresResponseBodyResults setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListContextStoresResponseBodyResults setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListContextStoresResponseBodyResults setServiceNames(java.util.List<String> serviceNames) {
            this.serviceNames = serviceNames;
            return this;
        }
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

        public ListContextStoresResponseBodyResults setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public ListContextStoresResponseBodyResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListContextStoresResponseBodyResults setStorageMode(String storageMode) {
            this.storageMode = storageMode;
            return this;
        }
        public String getStorageMode() {
            return this.storageMode;
        }

        public ListContextStoresResponseBodyResults setStorageModes(java.util.List<String> storageModes) {
            this.storageModes = storageModes;
            return this;
        }
        public java.util.List<String> getStorageModes() {
            return this.storageModes;
        }

        public ListContextStoresResponseBodyResults setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
