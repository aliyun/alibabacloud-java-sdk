// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListManagedAgentsResponseBody extends TeaModel {
    /**
     * <p>业务执行状态码，成功时为 200</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>本页可管理的数字员工摘要，无结果时为空数组</p>
     */
    @NameInMap("items")
    public java.util.List<ListManagedAgentsResponseBodyItems> items;

    /**
     * <p>业务结果描述，失败时包含错误说明</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>当前页码。请求从 1 开始，默认第 1 页</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>每页条数，默认 20，最大 100</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>本次请求的追踪标识</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>授权范围和筛选条件内的总记录数</p>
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
         * <p>数字员工 ID，使用十进制字符串</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>使用授权模式，SPECIFIED_USERS 为指定用户，ALL_USERS 为所有用户</p>
         * 
         * <strong>example:</strong>
         * <p>SPECIFIED_USERS</p>
         */
        @NameInMap("authMode")
        public String authMode;

        /**
         * <p>数字员工展示名，最长 100 字符</p>
         * 
         * <strong>example:</strong>
         * <p>销售助理</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>图谱技术名。未绑定时为空</p>
         * 
         * <strong>example:</strong>
         * <p>sales_graph</p>
         */
        @NameInMap("graphName")
        public String graphName;

        /**
         * <p>数字员工是否启用</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isActive")
        public Boolean isActive;

        /**
         * <p>租户内唯一的数字员工技术名</p>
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
