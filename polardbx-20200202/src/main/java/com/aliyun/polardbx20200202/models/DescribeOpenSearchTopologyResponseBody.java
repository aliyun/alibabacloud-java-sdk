// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class DescribeOpenSearchTopologyResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The data structure.</p>
     */
    @NameInMap("Data")
    public DescribeOpenSearchTopologyResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9B2F3840-5C98-475C-B269-2D5C3A31797C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeOpenSearchTopologyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeOpenSearchTopologyResponseBody self = new DescribeOpenSearchTopologyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeOpenSearchTopologyResponseBody setAccessDeniedDetail(DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public DescribeOpenSearchTopologyResponseBody setData(DescribeOpenSearchTopologyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeOpenSearchTopologyResponseBodyData getData() {
        return this.data;
    }

    public DescribeOpenSearchTopologyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The authentication action.</p>
         * 
         * <strong>example:</strong>
         * <p>polardbx:DescribeOpenSearchTopology</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The display name of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample RAM user</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The owner ID of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>111</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>222</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>AQEAAAAAaKPfwjY0MzMyODRGLUZCQkQtNTA1RS04MUUxLTc5NTkzODk2MUIzMg==</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The type of the cause for insufficient permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>ImplicitDeny</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The policy type.</p>
         * 
         * <strong>example:</strong>
         * <p>PRIORITY</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail self = new DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public DescribeOpenSearchTopologyResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class DescribeOpenSearchTopologyResponseBodyDataHistoryNodes extends TeaModel {
        /**
         * <p>The zone ID of the historical node.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-f</p>
         */
        @NameInMap("AvailabilityZone")
        public String availabilityZone;

        /**
         * <p>The logical ID of the historical node. The same node uses the same ID in both the current node list and the historical node list.</p>
         * 
         * <strong>example:</strong>
         * <p>pxs-os-s-0a1b2c3d4e</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The role of the historical node. A value of data indicates a data node, master indicates a master node, and dashboard indicates a dashboard node.</p>
         * 
         * <strong>example:</strong>
         * <p>data</p>
         */
        @NameInMap("Role")
        public String role;

        public static DescribeOpenSearchTopologyResponseBodyDataHistoryNodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeOpenSearchTopologyResponseBodyDataHistoryNodes self = new DescribeOpenSearchTopologyResponseBodyDataHistoryNodes();
            return TeaModel.build(map, self);
        }

        public DescribeOpenSearchTopologyResponseBodyDataHistoryNodes setAvailabilityZone(String availabilityZone) {
            this.availabilityZone = availabilityZone;
            return this;
        }
        public String getAvailabilityZone() {
            return this.availabilityZone;
        }

        public DescribeOpenSearchTopologyResponseBodyDataHistoryNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public DescribeOpenSearchTopologyResponseBodyDataHistoryNodes setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

    public static class DescribeOpenSearchTopologyResponseBodyDataNodes extends TeaModel {
        /**
         * <p>The zone ID of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-f</p>
         */
        @NameInMap("AvailabilityZone")
        public String availabilityZone;

        /**
         * <p>The number of CPU cores of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Cpu")
        public Integer cpu;

        /**
         * <p>The host address of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("Host")
        public String host;

        /**
         * <p>Indicates whether the current node is the leader node.</p>
         */
        @NameInMap("IsLeader")
        public Boolean isLeader;

        /**
         * <p>The memory capacity of the node, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("MemoryGB")
        public Integer memoryGB;

        /**
         * <p>The logical ID of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>pxs-os-s-0a1b2c3d4e</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The name of the physical sub-instance to which the data node belongs. This parameter is returned only when the mapping between the data node and the sub-instance can be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>pxs-bjr1a2b3c4d5e6-s</p>
         */
        @NameInMap("PhyInstanceName")
        public String phyInstanceName;

        /**
         * <p>The role of the current node.</p>
         * 
         * <strong>example:</strong>
         * <p>data</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>The current running status of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeOpenSearchTopologyResponseBodyDataNodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeOpenSearchTopologyResponseBodyDataNodes self = new DescribeOpenSearchTopologyResponseBodyDataNodes();
            return TeaModel.build(map, self);
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setAvailabilityZone(String availabilityZone) {
            this.availabilityZone = availabilityZone;
            return this;
        }
        public String getAvailabilityZone() {
            return this.availabilityZone;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setCpu(Integer cpu) {
            this.cpu = cpu;
            return this;
        }
        public Integer getCpu() {
            return this.cpu;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setIsLeader(Boolean isLeader) {
            this.isLeader = isLeader;
            return this;
        }
        public Boolean getIsLeader() {
            return this.isLeader;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setMemoryGB(Integer memoryGB) {
            this.memoryGB = memoryGB;
            return this;
        }
        public Integer getMemoryGB() {
            return this.memoryGB;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setPhyInstanceName(String phyInstanceName) {
            this.phyInstanceName = phyInstanceName;
            return this;
        }
        public String getPhyInstanceName() {
            return this.phyInstanceName;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public DescribeOpenSearchTopologyResponseBodyDataNodes setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeOpenSearchTopologyResponseBodyDataStorage extends TeaModel {
        /**
         * <p>The number of replicas.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ReplicaCount")
        public Integer replicaCount;

        /**
         * <p>The total storage capacity of the node, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("StorageTotalGB")
        public Integer storageTotalGB;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static DescribeOpenSearchTopologyResponseBodyDataStorage build(java.util.Map<String, ?> map) throws Exception {
            DescribeOpenSearchTopologyResponseBodyDataStorage self = new DescribeOpenSearchTopologyResponseBodyDataStorage();
            return TeaModel.build(map, self);
        }

        public DescribeOpenSearchTopologyResponseBodyDataStorage setReplicaCount(Integer replicaCount) {
            this.replicaCount = replicaCount;
            return this;
        }
        public Integer getReplicaCount() {
            return this.replicaCount;
        }

        public DescribeOpenSearchTopologyResponseBodyDataStorage setStorageTotalGB(Integer storageTotalGB) {
            this.storageTotalGB = storageTotalGB;
            return this;
        }
        public Integer getStorageTotalGB() {
            return this.storageTotalGB;
        }

        public DescribeOpenSearchTopologyResponseBodyDataStorage setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

    public static class DescribeOpenSearchTopologyResponseBodyData extends TeaModel {
        /**
         * <p>The list of nodes that existed within the queried time range. This list includes only the node ID, role, and zone.</p>
         */
        @NameInMap("HistoryNodes")
        public java.util.List<DescribeOpenSearchTopologyResponseBodyDataHistoryNodes> historyNodes;

        /**
         * <p>The list of current nodes.</p>
         */
        @NameInMap("Nodes")
        public java.util.List<DescribeOpenSearchTopologyResponseBodyDataNodes> nodes;

        /**
         * <p>The storage information of the instance.</p>
         */
        @NameInMap("Storage")
        public DescribeOpenSearchTopologyResponseBodyDataStorage storage;

        public static DescribeOpenSearchTopologyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeOpenSearchTopologyResponseBodyData self = new DescribeOpenSearchTopologyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeOpenSearchTopologyResponseBodyData setHistoryNodes(java.util.List<DescribeOpenSearchTopologyResponseBodyDataHistoryNodes> historyNodes) {
            this.historyNodes = historyNodes;
            return this;
        }
        public java.util.List<DescribeOpenSearchTopologyResponseBodyDataHistoryNodes> getHistoryNodes() {
            return this.historyNodes;
        }

        public DescribeOpenSearchTopologyResponseBodyData setNodes(java.util.List<DescribeOpenSearchTopologyResponseBodyDataNodes> nodes) {
            this.nodes = nodes;
            return this;
        }
        public java.util.List<DescribeOpenSearchTopologyResponseBodyDataNodes> getNodes() {
            return this.nodes;
        }

        public DescribeOpenSearchTopologyResponseBodyData setStorage(DescribeOpenSearchTopologyResponseBodyDataStorage storage) {
            this.storage = storage;
            return this;
        }
        public DescribeOpenSearchTopologyResponseBodyDataStorage getStorage() {
            return this.storage;
        }

    }

}
