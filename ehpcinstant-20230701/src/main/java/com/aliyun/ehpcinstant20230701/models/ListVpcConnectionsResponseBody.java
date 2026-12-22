// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListVpcConnectionsResponseBody extends TeaModel {
    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the request conditions. This parameter is optional and is not returned by default.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The array of network connections.</p>
     */
    @NameInMap("VpcConnections")
    public java.util.List<ListVpcConnectionsResponseBodyVpcConnections> vpcConnections;

    public static ListVpcConnectionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListVpcConnectionsResponseBody self = new ListVpcConnectionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListVpcConnectionsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVpcConnectionsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVpcConnectionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListVpcConnectionsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListVpcConnectionsResponseBody setVpcConnections(java.util.List<ListVpcConnectionsResponseBodyVpcConnections> vpcConnections) {
        this.vpcConnections = vpcConnections;
        return this;
    }
    public java.util.List<ListVpcConnectionsResponseBodyVpcConnections> getVpcConnections() {
        return this.vpcConnections;
    }

    public static class ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc extends TeaModel {
        /**
         * <p>The CIDR block of the managed VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("VpcCidr")
        public String vpcCidr;

        /**
         * <p>The ID of the managed VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-xxx</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc build(java.util.Map<String, ?> map) throws Exception {
            ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc self = new ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc();
            return TeaModel.build(map, self);
        }

        public ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc setVpcCidr(String vpcCidr) {
            this.vpcCidr = vpcCidr;
            return this;
        }
        public String getVpcCidr() {
            return this.vpcCidr;
        }

        public ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class ListVpcConnectionsResponseBodyVpcConnectionsUserVpc extends TeaModel {
        /**
         * <p>The CIDR block of the user VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("VpcCidr")
        public String vpcCidr;

        /**
         * <p>The ID of the user VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-xxx</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static ListVpcConnectionsResponseBodyVpcConnectionsUserVpc build(java.util.Map<String, ?> map) throws Exception {
            ListVpcConnectionsResponseBodyVpcConnectionsUserVpc self = new ListVpcConnectionsResponseBodyVpcConnectionsUserVpc();
            return TeaModel.build(map, self);
        }

        public ListVpcConnectionsResponseBodyVpcConnectionsUserVpc setVpcCidr(String vpcCidr) {
            this.vpcCidr = vpcCidr;
            return this;
        }
        public String getVpcCidr() {
            return this.vpcCidr;
        }

        public ListVpcConnectionsResponseBodyVpcConnectionsUserVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class ListVpcConnectionsResponseBodyVpcConnections extends TeaModel {
        /**
         * <p>The creation time of the network connection.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25 16:25:31</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the network connection.</p>
         * 
         * <strong>example:</strong>
         * <p>connection1</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The VPC information on the managed side.</p>
         */
        @NameInMap("ManagedVpc")
        public ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc managedVpc;

        /**
         * <p>The name of the network connection.</p>
         * 
         * <strong>example:</strong>
         * <p>vpcconnection</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the network connection.</p>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The update time of the network connection.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25 16:25:31</p>
         */
        @NameInMap("UpdateTime")
        public String updateTime;

        /**
         * <p>The VPC information on the user side.</p>
         */
        @NameInMap("UserVpc")
        public ListVpcConnectionsResponseBodyVpcConnectionsUserVpc userVpc;

        /**
         * <p>The ID of the network connection.</p>
         * 
         * <strong>example:</strong>
         * <p>vc-xxx</p>
         */
        @NameInMap("VpcConnectionId")
        public String vpcConnectionId;

        public static ListVpcConnectionsResponseBodyVpcConnections build(java.util.Map<String, ?> map) throws Exception {
            ListVpcConnectionsResponseBodyVpcConnections self = new ListVpcConnectionsResponseBodyVpcConnections();
            return TeaModel.build(map, self);
        }

        public ListVpcConnectionsResponseBodyVpcConnections setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setManagedVpc(ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc managedVpc) {
            this.managedVpc = managedVpc;
            return this;
        }
        public ListVpcConnectionsResponseBodyVpcConnectionsManagedVpc getManagedVpc() {
            return this.managedVpc;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setUserVpc(ListVpcConnectionsResponseBodyVpcConnectionsUserVpc userVpc) {
            this.userVpc = userVpc;
            return this;
        }
        public ListVpcConnectionsResponseBodyVpcConnectionsUserVpc getUserVpc() {
            return this.userVpc;
        }

        public ListVpcConnectionsResponseBodyVpcConnections setVpcConnectionId(String vpcConnectionId) {
            this.vpcConnectionId = vpcConnectionId;
            return this;
        }
        public String getVpcConnectionId() {
            return this.vpcConnectionId;
        }

    }

}
