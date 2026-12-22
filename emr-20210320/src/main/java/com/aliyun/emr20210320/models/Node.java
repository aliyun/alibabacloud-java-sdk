// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class Node extends TeaModel {
    /**
     * <p>Specifies whether auto-renewal is enabled for the node. Valid values:</p>
     * <ul>
     * <li>true: Auto-renewal is enabled.</li>
     * <li>false: Auto-renewal is disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>The auto-renewal duration for the node.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoRenewDuration")
    public Integer autoRenewDuration;

    /**
     * <p>The unit of the auto-renewal duration for the node.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("AutoRenewDurationUnit")
    public String autoRenewDurationUnit;

    /**
     * <p>The time when the node was created.</p>
     * 
     * <strong>example:</strong>
     * <p>1603728394857</p>
     */
    @NameInMap("CreateTime")
    public Long createTime;

    /**
     * <p>The time when the node expires.</p>
     * 
     * <strong>example:</strong>
     * <p>1603728394857</p>
     */
    @NameInMap("ExpireTime")
    public Long expireTime;

    /**
     * <p>The instance type, which corresponds to the ECS instance type. You can call the <a href="https://help.aliyun.com/document_detail/25620.html">DescribeInstanceTypes</a> operation of ECS to retrieve available instance types.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.g7.xlarge</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The O&amp;M mode status. Valid values:</p>
     * <ul>
     * <li>ON: The node is in O&amp;M mode.</li>
     * <li>OFF: The node is not in O&amp;M mode.</li>
     * </ul>
     * <p>An empty value indicates that the node is not in O&amp;M mode.</p>
     * 
     * <strong>example:</strong>
     * <p>ON</p>
     */
    @NameInMap("MaintenanceStatus")
    public String maintenanceStatus;

    /**
     * <p>The ID of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-869471354ecd****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The type of the node group. Valid values:</p>
     * <ul>
     * <li>MASTER: master node group</li>
     * <li>CORE: core node group</li>
     * <li>TASK: task node group</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CORE</p>
     */
    @NameInMap("NodeGroupType")
    public String nodeGroupType;

    /**
     * <p>The ID of the node.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1cudc25w2bfwl5****</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The name of the node.</p>
     * 
     * <strong>example:</strong>
     * <p>core1-1</p>
     */
    @NameInMap("NodeName")
    public String nodeName;

    /**
     * <p>The status of the node. Valid values:</p>
     * <ul>
     * <li>Pending: The node is being created.</li>
     * <li>Starting: The node is starting.</li>
     * <li>Running: The node is running.</li>
     * <li>Stopping: The node is stopping.</li>
     * <li>Stopped: The node is stopped.</li>
     * <li>Terminated: The node is terminated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("NodeState")
    public String nodeState;

    /**
     * <p>The private IP address.</p>
     * 
     * <strong>example:</strong>
     * <p><code>10.10.**.**</code></p>
     */
    @NameInMap("PrivateIp")
    public String privateIp;

    /**
     * <p>The public IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>42.1.1.**</p>
     */
    @NameInMap("PublicIp")
    public String publicIp;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing-h</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static Node build(java.util.Map<String, ?> map) throws Exception {
        Node self = new Node();
        return TeaModel.build(map, self);
    }

    public Node setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public Node setAutoRenewDuration(Integer autoRenewDuration) {
        this.autoRenewDuration = autoRenewDuration;
        return this;
    }
    public Integer getAutoRenewDuration() {
        return this.autoRenewDuration;
    }

    public Node setAutoRenewDurationUnit(String autoRenewDurationUnit) {
        this.autoRenewDurationUnit = autoRenewDurationUnit;
        return this;
    }
    public String getAutoRenewDurationUnit() {
        return this.autoRenewDurationUnit;
    }

    public Node setCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }
    public Long getCreateTime() {
        return this.createTime;
    }

    public Node setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Long getExpireTime() {
        return this.expireTime;
    }

    public Node setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public Node setMaintenanceStatus(String maintenanceStatus) {
        this.maintenanceStatus = maintenanceStatus;
        return this;
    }
    public String getMaintenanceStatus() {
        return this.maintenanceStatus;
    }

    public Node setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public Node setNodeGroupType(String nodeGroupType) {
        this.nodeGroupType = nodeGroupType;
        return this;
    }
    public String getNodeGroupType() {
        return this.nodeGroupType;
    }

    public Node setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public Node setNodeName(String nodeName) {
        this.nodeName = nodeName;
        return this;
    }
    public String getNodeName() {
        return this.nodeName;
    }

    public Node setNodeState(String nodeState) {
        this.nodeState = nodeState;
        return this;
    }
    public String getNodeState() {
        return this.nodeState;
    }

    public Node setPrivateIp(String privateIp) {
        this.privateIp = privateIp;
        return this;
    }
    public String getPrivateIp() {
        return this.privateIp;
    }

    public Node setPublicIp(String publicIp) {
        this.publicIp = publicIp;
        return this;
    }
    public String getPublicIp() {
        return this.publicIp;
    }

    public Node setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
