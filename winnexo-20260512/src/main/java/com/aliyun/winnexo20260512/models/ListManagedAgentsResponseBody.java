// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListManagedAgentsResponseBody extends TeaModel {
    /**
     * <p>The business execution status code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The summaries of the manageable digital employees on the current page. If no results are found, an empty array is returned.</p>
     */
    @NameInMap("items")
    public java.util.List<ListManagedAgentsResponseBodyItems> items;

    /**
     * <p>The business result description. If the request fails, this parameter contains the error message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The current page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>The number of entries per page. Default value: 20. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The tracking ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of records within the authorization scope and filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListManagedAgentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListManagedAgentsResponseBody self = new ListManagedAgentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListManagedAgentsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListManagedAgentsResponseBody setItems(java.util.List<ListManagedAgentsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListManagedAgentsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListManagedAgentsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListManagedAgentsResponseBody setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListManagedAgentsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListManagedAgentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListManagedAgentsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListManagedAgentsResponseBodyItems extends TeaModel {
        /**
         * <p>The ID of the digital employee, represented as a decimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The authorization mode. Valid values: SPECIFIED_USERS: Specified users. ALL_USERS: All users.</p>
         * 
         * <strong>example:</strong>
         * <p>SPECIFIED_USERS</p>
         */
        @NameInMap("authMode")
        public String authMode;

        /**
         * <p>The display name of the digital employee. Maximum length: 100 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Assistant</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name of the graph. This parameter is empty when no graph is bound.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_graph</p>
         */
        @NameInMap("graphName")
        public String graphName;

        /**
         * <p>Indicates whether the digital employee is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isActive")
        public Boolean isActive;

        /**
         * <p>The technical name of the digital employee, which is unique within the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_assistant</p>
         */
        @NameInMap("operatingObjectName")
        public String operatingObjectName;

        public static ListManagedAgentsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListManagedAgentsResponseBodyItems self = new ListManagedAgentsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListManagedAgentsResponseBodyItems setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public ListManagedAgentsResponseBodyItems setAuthMode(String authMode) {
            this.authMode = authMode;
            return this;
        }
        public String getAuthMode() {
            return this.authMode;
        }

        public ListManagedAgentsResponseBodyItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListManagedAgentsResponseBodyItems setGraphName(String graphName) {
            this.graphName = graphName;
            return this;
        }
        public String getGraphName() {
            return this.graphName;
        }

        public ListManagedAgentsResponseBodyItems setIsActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }
        public Boolean getIsActive() {
            return this.isActive;
        }

        public ListManagedAgentsResponseBodyItems setOperatingObjectName(String operatingObjectName) {
            this.operatingObjectName = operatingObjectName;
            return this;
        }
        public String getOperatingObjectName() {
            return this.operatingObjectName;
        }

    }

}
