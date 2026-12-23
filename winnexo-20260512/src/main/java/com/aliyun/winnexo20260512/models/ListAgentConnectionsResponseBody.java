// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListAgentConnectionsResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code (ERR.* or InvalidParameter.*) indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The list of application connections on the current page.</p>
     */
    @NameInMap("items")
    public java.util.List<ListAgentConnectionsResponseBodyItems> items;

    /**
     * <p>The error message. This field is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of visible connections that meet the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListAgentConnectionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentConnectionsResponseBody self = new ListAgentConnectionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentConnectionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAgentConnectionsResponseBody setItems(java.util.List<ListAgentConnectionsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListAgentConnectionsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListAgentConnectionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAgentConnectionsResponseBody setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListAgentConnectionsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAgentConnectionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAgentConnectionsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListAgentConnectionsResponseBodyItems extends TeaModel {
        /**
         * <p>Indicates whether the current user can select this connection.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("available")
        public Boolean available;

        /**
         * <p>The connection code of the application snippet.</p>
         * 
         * <strong>example:</strong>
         * <p>quickbi</p>
         */
        @NameInMap("connectionCode")
        public String connectionCode;

        /**
         * <p>The environment identifier of the connection. If this field has a value, pass it along with the connection code.</p>
         * 
         * <strong>example:</strong>
         * <p>env_101</p>
         */
        @NameInMap("connectionId")
        public String connectionId;

        /**
         * <p>The description of the application connection.</p>
         * 
         * <strong>example:</strong>
         * <p>Query sales data</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the application connection.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Report</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The connection status of the current user. Valid values: ACTIVE: connected. INACTIVE: pending configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The reason why the connection is unavailable and the suggested solution.</p>
         * 
         * <strong>example:</strong>
         * <p>The connection is disabled. Enable it first</p>
         */
        @NameInMap("unavailableReason")
        public String unavailableReason;

        public static ListAgentConnectionsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListAgentConnectionsResponseBodyItems self = new ListAgentConnectionsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListAgentConnectionsResponseBodyItems setAvailable(Boolean available) {
            this.available = available;
            return this;
        }
        public Boolean getAvailable() {
            return this.available;
        }

        public ListAgentConnectionsResponseBodyItems setConnectionCode(String connectionCode) {
            this.connectionCode = connectionCode;
            return this;
        }
        public String getConnectionCode() {
            return this.connectionCode;
        }

        public ListAgentConnectionsResponseBodyItems setConnectionId(String connectionId) {
            this.connectionId = connectionId;
            return this;
        }
        public String getConnectionId() {
            return this.connectionId;
        }

        public ListAgentConnectionsResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAgentConnectionsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAgentConnectionsResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAgentConnectionsResponseBodyItems setUnavailableReason(String unavailableReason) {
            this.unavailableReason = unavailableReason;
            return this;
        }
        public String getUnavailableReason() {
            return this.unavailableReason;
        }

    }

}
