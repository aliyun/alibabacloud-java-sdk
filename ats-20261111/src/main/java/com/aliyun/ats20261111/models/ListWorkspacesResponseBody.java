// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListWorkspacesResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListWorkspacesResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListWorkspacesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspacesResponseBody self = new ListWorkspacesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspacesResponseBody setData(ListWorkspacesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListWorkspacesResponseBodyData getData() {
        return this.data;
    }

    public ListWorkspacesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListWorkspacesResponseBodyDataItems extends TeaModel {
        /**
         * <p>客户VPC ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1example00000000001</p>
         */
        @NameInMap("CustomerVpcId")
        public String customerVpcId;

        /**
         * <p>客户VPC地域。</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("CustomerVpcRegion")
        public String customerVpcRegion;

        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>地域 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>工作空间的唯一标识，可用于查询该空间下的测试资源。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static ListWorkspacesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItems self = new ListWorkspacesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItems setCustomerVpcId(String customerVpcId) {
            this.customerVpcId = customerVpcId;
            return this;
        }
        public String getCustomerVpcId() {
            return this.customerVpcId;
        }

        public ListWorkspacesResponseBodyDataItems setCustomerVpcRegion(String customerVpcRegion) {
            this.customerVpcRegion = customerVpcRegion;
            return this;
        }
        public String getCustomerVpcRegion() {
            return this.customerVpcRegion;
        }

        public ListWorkspacesResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListWorkspacesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListWorkspacesResponseBodyDataItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListWorkspacesResponseBodyDataItems setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class ListWorkspacesResponseBodyData extends TeaModel {
        /**
         * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>本页查询返回的记录列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListWorkspacesResponseBodyDataItems> items;

        /**
         * <p>单页最多返回的记录数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>分页令牌。继续查询时沿用上一页返回的值，并保持筛选条件一致。</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwYWdlIjoyfQ</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListWorkspacesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyData self = new ListWorkspacesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListWorkspacesResponseBodyData setItems(java.util.List<ListWorkspacesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListWorkspacesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListWorkspacesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListWorkspacesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
