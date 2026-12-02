// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class Node extends TeaModel {
    /**
     * <p>The accelerator type of the resource node specifications (CPU/GPU).</p>
     * 
     * <strong>example:</strong>
     * <p>CPU</p>
     */
    @NameInMap("AcceleratorType")
    public String acceleratorType;

    /**
     * <p>The number of allocatable CPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("AllocatableCPU")
    public String allocatableCPU;

    /**
     * <p>The allocatable memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("AllocatableMemory")
    public String allocatableMemory;

    /**
     * <p>The number of workloads that use the ancestor quota.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AncestorQuotaWorkloadNum")
    public Long ancestorQuotaWorkloadNum;

    /**
     * <p>The zone.</p>
     * 
     * <strong>example:</strong>
     * <p>C</p>
     */
    @NameInMap("AvailabilityZone")
    public String availabilityZone;

    /**
     * <p>The list of bound quotas.</p>
     */
    @NameInMap("BoundQuotas")
    public java.util.List<QuotaIdName> boundQuotas;

    /**
     * <p>The number of CPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CPU")
    public String CPU;

    /**
     * <p>The creator ID of the resource node.</p>
     * 
     * <strong>example:</strong>
     * <p>281044699048527748</p>
     */
    @NameInMap("CreatorId")
    public String creatorId;

    /**
     * <p>The number of workloads that use the descendant quota.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DescendantQuotaWorkloadNum")
    public Long descendantQuotaWorkloadNum;

    /**
     * <p>The data cloud disk capacity.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DiskCapacity")
    public Long diskCapacity;

    /**
     * <p>The data cloud disk specification.</p>
     * 
     * <strong>example:</strong>
     * <p>PL2</p>
     */
    @NameInMap("DiskPL")
    public String diskPL;

    /**
     * <p>The number of GPUs.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("GPU")
    public String GPU;

    /**
     * <p>The GPU memory.</p>
     * 
     * <strong>example:</strong>
     * <p>32</p>
     */
    @NameInMap("GPUMemory")
    public String GPUMemory;

    /**
     * <p>The GPU model.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("GPUType")
    public String GPUType;

    /**
     * <p>The time when the resource node was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-10T11:49:47Z</p>
     */
    @NameInMap("GmtCreateTime")
    @Deprecated
    public String gmtCreateTime;

    /**
     * <p>The time when the resource node was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-06-22T00:00:00Z</p>
     */
    @NameInMap("GmtCreatedTime")
    public String gmtCreatedTime;

    /**
     * <p>The time when the resource node expires.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-06-22T00:00:00Z</p>
     */
    @NameInMap("GmtExpiredTime")
    public String gmtExpiredTime;

    /**
     * <p>The time when the resource node was updated.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-10T11:49:47Z</p>
     */
    @NameInMap("GmtModifiedTime")
    public String gmtModifiedTime;

    /**
     * <p>The high-speed interconnect zone.</p>
     * 
     * <strong>example:</strong>
     * <p>C3</p>
     */
    @NameInMap("HyperZone")
    public String hyperZone;

    /**
     * <p>Specifies whether a quota is bound.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsBound")
    public Boolean isBound;

    /**
     * <p>The limit on the number of CPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("LimitCPU")
    public String limitCPU;

    /**
     * <p>The limit on the number of GPUs.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("LimitGPU")
    public String limitGPU;

    /**
     * <p>The limit on the memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("LimitMemory")
    public String limitMemory;

    /**
     * <p>The ID of the machine group to which the resource node belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>mg1234456</p>
     */
    @NameInMap("MachineGroupId")
    public String machineGroupId;

    /**
     * <p>The memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("Memory")
    public String memory;

    /**
     * <p>The GPU memory of the node.</p>
     * 
     * <strong>example:</strong>
     * <p>640G</p>
     */
    @NameInMap("NodeGPUMemory")
    public String nodeGPUMemory;

    /**
     * <p>The GPU memory of the node in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>687194767360</p>
     */
    @NameInMap("NodeGPUMemoryBytes")
    public Long nodeGPUMemoryBytes;

    /**
     * <p>The name of the resource node.</p>
     * 
     * <strong>example:</strong>
     * <p>lingjxxxx</p>
     */
    @NameInMap("NodeName")
    public String nodeName;

    /**
     * <p>The status of the resource node.</p>
     * 
     * <strong>example:</strong>
     * <p>Ready</p>
     */
    @NameInMap("NodeStatus")
    public String nodeStatus;

    /**
     * <p>The type of the resource node specifications.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.c8i.xlarge</p>
     */
    @NameInMap("NodeType")
    public String nodeType;

    /**
     * <p>The order status of the resource node.</p>
     * 
     * <strong>example:</strong>
     * <p>Ready</p>
     */
    @NameInMap("OrderStatus")
    public String orderStatus;

    /**
     * <p>The number of pods on the node.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PodNum")
    public Long podNum;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("ReasonCode")
    public String reasonCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("ReasonMessage")
    public String reasonMessage;

    /**
     * <p>The number of requested CPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("RequestCPU")
    public String requestCPU;

    /**
     * <p>The number of requested GPUs.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RequestGPU")
    public String requestGPU;

    /**
     * <p>The requested memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("RequestMemory")
    public String requestMemory;

    /**
     * <p>The ID of the resource group to which the resource node belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>rgf0zhfqn1d4ity2</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The name of the resource group to which the resource node belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ResourceGroupName")
    public String resourceGroupName;

    /**
     * <p>The number of workloads that use the current quota.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SelfQuotaWorkloadNum")
    public Long selfQuotaWorkloadNum;

    /**
     * <p>The names of the child nodes.</p>
     */
    @NameInMap("SubNodes")
    public java.util.List<String> subNodes;

    /**
     * <p>The number of CPU cores reserved for the system.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SystemReservedCPU")
    public String systemReservedCPU;

    /**
     * <p>The size of the system reserved memory.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("SystemReservedMemory")
    public String systemReservedMemory;

    /**
     * <p>The user information.</p>
     */
    @NameInMap("Users")
    public java.util.List<UserInfo> users;

    /**
     * <p>The number of workloads on the node.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("WorkloadNum")
    public Long workloadNum;

    public static Node build(java.util.Map<String, ?> map) throws Exception {
        Node self = new Node();
        return TeaModel.build(map, self);
    }

    public Node setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }
    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    public Node setAllocatableCPU(String allocatableCPU) {
        this.allocatableCPU = allocatableCPU;
        return this;
    }
    public String getAllocatableCPU() {
        return this.allocatableCPU;
    }

    public Node setAllocatableMemory(String allocatableMemory) {
        this.allocatableMemory = allocatableMemory;
        return this;
    }
    public String getAllocatableMemory() {
        return this.allocatableMemory;
    }

    public Node setAncestorQuotaWorkloadNum(Long ancestorQuotaWorkloadNum) {
        this.ancestorQuotaWorkloadNum = ancestorQuotaWorkloadNum;
        return this;
    }
    public Long getAncestorQuotaWorkloadNum() {
        return this.ancestorQuotaWorkloadNum;
    }

    public Node setAvailabilityZone(String availabilityZone) {
        this.availabilityZone = availabilityZone;
        return this;
    }
    public String getAvailabilityZone() {
        return this.availabilityZone;
    }

    public Node setBoundQuotas(java.util.List<QuotaIdName> boundQuotas) {
        this.boundQuotas = boundQuotas;
        return this;
    }
    public java.util.List<QuotaIdName> getBoundQuotas() {
        return this.boundQuotas;
    }

    public Node setCPU(String CPU) {
        this.CPU = CPU;
        return this;
    }
    public String getCPU() {
        return this.CPU;
    }

    public Node setCreatorId(String creatorId) {
        this.creatorId = creatorId;
        return this;
    }
    public String getCreatorId() {
        return this.creatorId;
    }

    public Node setDescendantQuotaWorkloadNum(Long descendantQuotaWorkloadNum) {
        this.descendantQuotaWorkloadNum = descendantQuotaWorkloadNum;
        return this;
    }
    public Long getDescendantQuotaWorkloadNum() {
        return this.descendantQuotaWorkloadNum;
    }

    public Node setDiskCapacity(Long diskCapacity) {
        this.diskCapacity = diskCapacity;
        return this;
    }
    public Long getDiskCapacity() {
        return this.diskCapacity;
    }

    public Node setDiskPL(String diskPL) {
        this.diskPL = diskPL;
        return this;
    }
    public String getDiskPL() {
        return this.diskPL;
    }

    public Node setGPU(String GPU) {
        this.GPU = GPU;
        return this;
    }
    public String getGPU() {
        return this.GPU;
    }

    public Node setGPUMemory(String GPUMemory) {
        this.GPUMemory = GPUMemory;
        return this;
    }
    public String getGPUMemory() {
        return this.GPUMemory;
    }

    public Node setGPUType(String GPUType) {
        this.GPUType = GPUType;
        return this;
    }
    public String getGPUType() {
        return this.GPUType;
    }

    @Deprecated
    public Node setGmtCreateTime(String gmtCreateTime) {
        this.gmtCreateTime = gmtCreateTime;
        return this;
    }
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    public Node setGmtCreatedTime(String gmtCreatedTime) {
        this.gmtCreatedTime = gmtCreatedTime;
        return this;
    }
    public String getGmtCreatedTime() {
        return this.gmtCreatedTime;
    }

    public Node setGmtExpiredTime(String gmtExpiredTime) {
        this.gmtExpiredTime = gmtExpiredTime;
        return this;
    }
    public String getGmtExpiredTime() {
        return this.gmtExpiredTime;
    }

    public Node setGmtModifiedTime(String gmtModifiedTime) {
        this.gmtModifiedTime = gmtModifiedTime;
        return this;
    }
    public String getGmtModifiedTime() {
        return this.gmtModifiedTime;
    }

    public Node setHyperZone(String hyperZone) {
        this.hyperZone = hyperZone;
        return this;
    }
    public String getHyperZone() {
        return this.hyperZone;
    }

    public Node setIsBound(Boolean isBound) {
        this.isBound = isBound;
        return this;
    }
    public Boolean getIsBound() {
        return this.isBound;
    }

    public Node setLimitCPU(String limitCPU) {
        this.limitCPU = limitCPU;
        return this;
    }
    public String getLimitCPU() {
        return this.limitCPU;
    }

    public Node setLimitGPU(String limitGPU) {
        this.limitGPU = limitGPU;
        return this;
    }
    public String getLimitGPU() {
        return this.limitGPU;
    }

    public Node setLimitMemory(String limitMemory) {
        this.limitMemory = limitMemory;
        return this;
    }
    public String getLimitMemory() {
        return this.limitMemory;
    }

    public Node setMachineGroupId(String machineGroupId) {
        this.machineGroupId = machineGroupId;
        return this;
    }
    public String getMachineGroupId() {
        return this.machineGroupId;
    }

    public Node setMemory(String memory) {
        this.memory = memory;
        return this;
    }
    public String getMemory() {
        return this.memory;
    }

    public Node setNodeGPUMemory(String nodeGPUMemory) {
        this.nodeGPUMemory = nodeGPUMemory;
        return this;
    }
    public String getNodeGPUMemory() {
        return this.nodeGPUMemory;
    }

    public Node setNodeGPUMemoryBytes(Long nodeGPUMemoryBytes) {
        this.nodeGPUMemoryBytes = nodeGPUMemoryBytes;
        return this;
    }
    public Long getNodeGPUMemoryBytes() {
        return this.nodeGPUMemoryBytes;
    }

    public Node setNodeName(String nodeName) {
        this.nodeName = nodeName;
        return this;
    }
    public String getNodeName() {
        return this.nodeName;
    }

    public Node setNodeStatus(String nodeStatus) {
        this.nodeStatus = nodeStatus;
        return this;
    }
    public String getNodeStatus() {
        return this.nodeStatus;
    }

    public Node setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }
    public String getNodeType() {
        return this.nodeType;
    }

    public Node setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
        return this;
    }
    public String getOrderStatus() {
        return this.orderStatus;
    }

    public Node setPodNum(Long podNum) {
        this.podNum = podNum;
        return this;
    }
    public Long getPodNum() {
        return this.podNum;
    }

    public Node setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
        return this;
    }
    public String getReasonCode() {
        return this.reasonCode;
    }

    public Node setReasonMessage(String reasonMessage) {
        this.reasonMessage = reasonMessage;
        return this;
    }
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    public Node setRequestCPU(String requestCPU) {
        this.requestCPU = requestCPU;
        return this;
    }
    public String getRequestCPU() {
        return this.requestCPU;
    }

    public Node setRequestGPU(String requestGPU) {
        this.requestGPU = requestGPU;
        return this;
    }
    public String getRequestGPU() {
        return this.requestGPU;
    }

    public Node setRequestMemory(String requestMemory) {
        this.requestMemory = requestMemory;
        return this;
    }
    public String getRequestMemory() {
        return this.requestMemory;
    }

    public Node setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public Node setResourceGroupName(String resourceGroupName) {
        this.resourceGroupName = resourceGroupName;
        return this;
    }
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    public Node setSelfQuotaWorkloadNum(Long selfQuotaWorkloadNum) {
        this.selfQuotaWorkloadNum = selfQuotaWorkloadNum;
        return this;
    }
    public Long getSelfQuotaWorkloadNum() {
        return this.selfQuotaWorkloadNum;
    }

    public Node setSubNodes(java.util.List<String> subNodes) {
        this.subNodes = subNodes;
        return this;
    }
    public java.util.List<String> getSubNodes() {
        return this.subNodes;
    }

    public Node setSystemReservedCPU(String systemReservedCPU) {
        this.systemReservedCPU = systemReservedCPU;
        return this;
    }
    public String getSystemReservedCPU() {
        return this.systemReservedCPU;
    }

    public Node setSystemReservedMemory(String systemReservedMemory) {
        this.systemReservedMemory = systemReservedMemory;
        return this;
    }
    public String getSystemReservedMemory() {
        return this.systemReservedMemory;
    }

    public Node setUsers(java.util.List<UserInfo> users) {
        this.users = users;
        return this;
    }
    public java.util.List<UserInfo> getUsers() {
        return this.users;
    }

    public Node setWorkloadNum(Long workloadNum) {
        this.workloadNum = workloadNum;
        return this;
    }
    public Long getWorkloadNum() {
        return this.workloadNum;
    }

}
