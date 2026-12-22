// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class NodeSelector extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and replaced by the NodeGroupIds parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-869471354ecd****</p>
     */
    @NameInMap("NodeGroupId")
    @Deprecated
    public String nodeGroupId;

    /**
     * <p>The array of node group IDs.</p>
     */
    @NameInMap("NodeGroupIds")
    public java.util.List<String> nodeGroupIds;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and replaced by NodeGroupNames.</p>
     * 
     * <strong>example:</strong>
     * <p>master-1</p>
     */
    @NameInMap("NodeGroupName")
    @Deprecated
    public String nodeGroupName;

    /**
     * <p>The array of node group names.</p>
     */
    @NameInMap("NodeGroupNames")
    public java.util.List<String> nodeGroupNames;

    /**
     * <p>The node group types. This parameter takes effect when NodeSelectType is set to NODE_GROUP and the NodeGroupId parameter is empty. Valid values of N: 0 to 10.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;CORE&quot;,&quot;TASK&quot;]</p>
     */
    @NameInMap("NodeGroupTypes")
    public java.util.List<String> nodeGroupTypes;

    /**
     * <p>The list of node names. This parameter takes effect when NodeSelectType is set to NODE.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;core1-1&quot;]</p>
     */
    @NameInMap("NodeNames")
    public java.util.List<String> nodeNames;

    /**
     * <p>The node selection type. Valid values:</p>
     * <ul>
     * <li>CLUSTER: cluster</li>
     * <li>NODE_GROUP: node group</li>
     * <li>NODE: node</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CLUSTER</p>
     */
    @NameInMap("NodeSelectType")
    public String nodeSelectType;

    public static NodeSelector build(java.util.Map<String, ?> map) throws Exception {
        NodeSelector self = new NodeSelector();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public NodeSelector setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public NodeSelector setNodeGroupIds(java.util.List<String> nodeGroupIds) {
        this.nodeGroupIds = nodeGroupIds;
        return this;
    }
    public java.util.List<String> getNodeGroupIds() {
        return this.nodeGroupIds;
    }

    @Deprecated
    public NodeSelector setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    public NodeSelector setNodeGroupNames(java.util.List<String> nodeGroupNames) {
        this.nodeGroupNames = nodeGroupNames;
        return this;
    }
    public java.util.List<String> getNodeGroupNames() {
        return this.nodeGroupNames;
    }

    public NodeSelector setNodeGroupTypes(java.util.List<String> nodeGroupTypes) {
        this.nodeGroupTypes = nodeGroupTypes;
        return this;
    }
    public java.util.List<String> getNodeGroupTypes() {
        return this.nodeGroupTypes;
    }

    public NodeSelector setNodeNames(java.util.List<String> nodeNames) {
        this.nodeNames = nodeNames;
        return this;
    }
    public java.util.List<String> getNodeNames() {
        return this.nodeNames;
    }

    public NodeSelector setNodeSelectType(String nodeSelectType) {
        this.nodeSelectType = nodeSelectType;
        return this;
    }
    public String getNodeSelectType() {
        return this.nodeSelectType;
    }

}
