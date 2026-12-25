// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeLoadBalancerListenersResponseBody extends TeaModel {
    @NameInMap("Listeners")
    public DescribeLoadBalancerListenersResponseBodyListeners listeners;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page during paging in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F3B261DD-3858-4D3C-877D-303ADF374600</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>49</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeLoadBalancerListenersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeLoadBalancerListenersResponseBody self = new DescribeLoadBalancerListenersResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeLoadBalancerListenersResponseBody setListeners(DescribeLoadBalancerListenersResponseBodyListeners listeners) {
        this.listeners = listeners;
        return this;
    }
    public DescribeLoadBalancerListenersResponseBodyListeners getListeners() {
        return this.listeners;
    }

    public DescribeLoadBalancerListenersResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeLoadBalancerListenersResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeLoadBalancerListenersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeLoadBalancerListenersResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds extends TeaModel {
        @NameInMap("AclId")
        public java.util.List<String> aclId;

        public static DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds build(java.util.Map<String, ?> map) throws Exception {
            DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds self = new DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds();
            return TeaModel.build(map, self);
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds setAclId(java.util.List<String> aclId) {
            this.aclId = aclId;
            return this;
        }
        public java.util.List<String> getAclId() {
            return this.aclId;
        }

    }

    public static class DescribeLoadBalancerListenersResponseBodyListenersListener extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>[&quot;lbacl-5l6z7htcvy5hjrrfap2gt9vxb&quot;]</p>
         */
        @NameInMap("AclIds")
        public DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds aclIds;

        /**
         * <strong>example:</strong>
         * <p>success</p>
         */
        @NameInMap("AclOpStatus")
        public String aclOpStatus;

        /**
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("AclStatus")
        public String aclStatus;

        /**
         * <strong>example:</strong>
         * <p>white</p>
         */
        @NameInMap("AclType")
        public String aclType;

        @NameInMap("BackendServerPort")
        public Integer backendServerPort;

        @NameInMap("CreateTime")
        public String createTime;

        @NameInMap("Description")
        public String description;

        @NameInMap("ForwardPort")
        public String forwardPort;

        @NameInMap("ListenerForward")
        public String listenerForward;

        @NameInMap("ListenerPort")
        public String listenerPort;

        @NameInMap("LoadBalancerId")
        public String loadBalancerId;

        @NameInMap("Protocol")
        public String protocol;

        @NameInMap("Status")
        public String status;

        public static DescribeLoadBalancerListenersResponseBodyListenersListener build(java.util.Map<String, ?> map) throws Exception {
            DescribeLoadBalancerListenersResponseBodyListenersListener self = new DescribeLoadBalancerListenersResponseBodyListenersListener();
            return TeaModel.build(map, self);
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setAclIds(DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds aclIds) {
            this.aclIds = aclIds;
            return this;
        }
        public DescribeLoadBalancerListenersResponseBodyListenersListenerAclIds getAclIds() {
            return this.aclIds;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setAclOpStatus(String aclOpStatus) {
            this.aclOpStatus = aclOpStatus;
            return this;
        }
        public String getAclOpStatus() {
            return this.aclOpStatus;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setAclStatus(String aclStatus) {
            this.aclStatus = aclStatus;
            return this;
        }
        public String getAclStatus() {
            return this.aclStatus;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setAclType(String aclType) {
            this.aclType = aclType;
            return this;
        }
        public String getAclType() {
            return this.aclType;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setBackendServerPort(Integer backendServerPort) {
            this.backendServerPort = backendServerPort;
            return this;
        }
        public Integer getBackendServerPort() {
            return this.backendServerPort;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setForwardPort(String forwardPort) {
            this.forwardPort = forwardPort;
            return this;
        }
        public String getForwardPort() {
            return this.forwardPort;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setListenerForward(String listenerForward) {
            this.listenerForward = listenerForward;
            return this;
        }
        public String getListenerForward() {
            return this.listenerForward;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setListenerPort(String listenerPort) {
            this.listenerPort = listenerPort;
            return this;
        }
        public String getListenerPort() {
            return this.listenerPort;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setLoadBalancerId(String loadBalancerId) {
            this.loadBalancerId = loadBalancerId;
            return this;
        }
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public DescribeLoadBalancerListenersResponseBodyListenersListener setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeLoadBalancerListenersResponseBodyListeners extends TeaModel {
        @NameInMap("Listener")
        public java.util.List<DescribeLoadBalancerListenersResponseBodyListenersListener> listener;

        public static DescribeLoadBalancerListenersResponseBodyListeners build(java.util.Map<String, ?> map) throws Exception {
            DescribeLoadBalancerListenersResponseBodyListeners self = new DescribeLoadBalancerListenersResponseBodyListeners();
            return TeaModel.build(map, self);
        }

        public DescribeLoadBalancerListenersResponseBodyListeners setListener(java.util.List<DescribeLoadBalancerListenersResponseBodyListenersListener> listener) {
            this.listener = listener;
            return this;
        }
        public java.util.List<DescribeLoadBalancerListenersResponseBodyListenersListener> getListener() {
            return this.listener;
        }

    }

}
