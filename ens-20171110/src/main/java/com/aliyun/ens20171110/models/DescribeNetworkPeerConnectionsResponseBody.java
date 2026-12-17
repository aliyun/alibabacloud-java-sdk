// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeNetworkPeerConnectionsResponseBody extends TeaModel {
    /**
     * <p>The details of the queried network peer connections.</p>
     */
    @NameInMap("NetworkPeerConnects")
    public java.util.List<DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects> networkPeerConnects;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public String pageNumber;

    /**
     * <p>The number of entries per page during paging for a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public String pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CEF72CEB-54B6-4AE8-B225-F876FF7BA984</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public String totalCount;

    public static DescribeNetworkPeerConnectionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNetworkPeerConnectionsResponseBody self = new DescribeNetworkPeerConnectionsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNetworkPeerConnectionsResponseBody setNetworkPeerConnects(java.util.List<DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects> networkPeerConnects) {
        this.networkPeerConnects = networkPeerConnects;
        return this;
    }
    public java.util.List<DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects> getNetworkPeerConnects() {
        return this.networkPeerConnects;
    }

    public DescribeNetworkPeerConnectionsResponseBody setPageNumber(String pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public String getPageNumber() {
        return this.pageNumber;
    }

    public DescribeNetworkPeerConnectionsResponseBody setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public String getPageSize() {
        return this.pageSize;
    }

    public DescribeNetworkPeerConnectionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNetworkPeerConnectionsResponseBody setTotalCount(String totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public String getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork extends TeaModel {
        /**
         * <p>The CIDR block information of the acceptor.</p>
         */
        @NameInMap("Ipv4Cidrs")
        public java.util.List<String> ipv4Cidrs;

        /**
         * <p>The network ID of the acceptor.</p>
         * 
         * <strong>example:</strong>
         * <p>n-5q28114****</p>
         */
        @NameInMap("NetworkId")
        public String networkId;

        public static DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork build(java.util.Map<String, ?> map) throws Exception {
            DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork self = new DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork();
            return TeaModel.build(map, self);
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork setIpv4Cidrs(java.util.List<String> ipv4Cidrs) {
            this.ipv4Cidrs = ipv4Cidrs;
            return this;
        }
        public java.util.List<String> getIpv4Cidrs() {
            return this.ipv4Cidrs;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork setNetworkId(String networkId) {
            this.networkId = networkId;
            return this;
        }
        public String getNetworkId() {
            return this.networkId;
        }

    }

    public static class DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork extends TeaModel {
        /**
         * <p>The IPv4 CIDR block information of the initiator.</p>
         */
        @NameInMap("Ipv4Cidrs")
        public java.util.List<String> ipv4Cidrs;

        /**
         * <p>The network ID of the initiator.</p>
         * 
         * <strong>example:</strong>
         * <p>n-5q73bm****</p>
         */
        @NameInMap("NetworkId")
        public String networkId;

        public static DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork build(java.util.Map<String, ?> map) throws Exception {
            DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork self = new DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork();
            return TeaModel.build(map, self);
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork setIpv4Cidrs(java.util.List<String> ipv4Cidrs) {
            this.ipv4Cidrs = ipv4Cidrs;
            return this;
        }
        public java.util.List<String> getIpv4Cidrs() {
            return this.ipv4Cidrs;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork setNetworkId(String networkId) {
            this.networkId = networkId;
            return this;
        }
        public String getNetworkId() {
            return this.networkId;
        }

    }

    public static class DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects extends TeaModel {
        /**
         * <p>The CIDR block information of the acceptor.</p>
         */
        @NameInMap("AcceptingNetwork")
        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork acceptingNetwork;

        /**
         * <p>The network ID of the acceptor end of the network peer connection.</p>
         * 
         * <strong>example:</strong>
         * <p>n-5q28114****</p>
         */
        @NameInMap("AcceptingNetworkId")
        public String acceptingNetworkId;

        /**
         * <p>The creation time in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-05-31T06:43:29Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ENS edge zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-dongguan-9</p>
         */
        @NameInMap("EnsRegionId")
        public String ensRegionId;

        /**
         * <p>The instance ID of the network peer connection.</p>
         * 
         * <strong>example:</strong>
         * <p>pcc-521pzxdg****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The name of the network peer connection instance.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The details of the initiator network instance.</p>
         */
        @NameInMap("Network")
        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork network;

        /**
         * <p>The network ID of the initiator end of the network peer connection.</p>
         * 
         * <strong>example:</strong>
         * <p>n-5q73bm****</p>
         */
        @NameInMap("NetworkId")
        public String networkId;

        /**
         * <p>The status of the network peer connection instance. Valid values:</p>
         * <ul>
         * <li>Creating: The network peer connection is being created.</li>
         * <li>Activated: The network peer connection is activated.</li>
         * <li>Deleting: The network peer connection is being deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Activated</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects build(java.util.Map<String, ?> map) throws Exception {
            DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects self = new DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects();
            return TeaModel.build(map, self);
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setAcceptingNetwork(DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork acceptingNetwork) {
            this.acceptingNetwork = acceptingNetwork;
            return this;
        }
        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsAcceptingNetwork getAcceptingNetwork() {
            return this.acceptingNetwork;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setAcceptingNetworkId(String acceptingNetworkId) {
            this.acceptingNetworkId = acceptingNetworkId;
            return this;
        }
        public String getAcceptingNetworkId() {
            return this.acceptingNetworkId;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setEnsRegionId(String ensRegionId) {
            this.ensRegionId = ensRegionId;
            return this;
        }
        public String getEnsRegionId() {
            return this.ensRegionId;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setNetwork(DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork network) {
            this.network = network;
            return this;
        }
        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnectsNetwork getNetwork() {
            return this.network;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setNetworkId(String networkId) {
            this.networkId = networkId;
            return this;
        }
        public String getNetworkId() {
            return this.networkId;
        }

        public DescribeNetworkPeerConnectionsResponseBodyNetworkPeerConnects setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
