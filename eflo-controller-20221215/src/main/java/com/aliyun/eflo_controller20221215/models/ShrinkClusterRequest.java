// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class ShrinkClusterRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i15dfa12e8f27c44f4a006c2c8bb</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>Specifies whether to skip failed nodes. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("IgnoreFailedNodeTasks")
    public Boolean ignoreFailedNodeTasks;

    /**
     * <p>The node group information. Note: This parameter is actually required. If it is not provided, the API returns a 400 InvalidParameter error (NodeGroups field required).</p>
     */
    @NameInMap("NodeGroups")
    public java.util.List<ShrinkClusterRequestNodeGroups> nodeGroups;

    public static ShrinkClusterRequest build(java.util.Map<String, ?> map) throws Exception {
        ShrinkClusterRequest self = new ShrinkClusterRequest();
        return TeaModel.build(map, self);
    }

    public ShrinkClusterRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ShrinkClusterRequest setIgnoreFailedNodeTasks(Boolean ignoreFailedNodeTasks) {
        this.ignoreFailedNodeTasks = ignoreFailedNodeTasks;
        return this;
    }
    public Boolean getIgnoreFailedNodeTasks() {
        return this.ignoreFailedNodeTasks;
    }

    public ShrinkClusterRequest setNodeGroups(java.util.List<ShrinkClusterRequestNodeGroups> nodeGroups) {
        this.nodeGroups = nodeGroups;
        return this;
    }
    public java.util.List<ShrinkClusterRequestNodeGroups> getNodeGroups() {
        return this.nodeGroups;
    }

    public static class ShrinkClusterRequestNodeGroupsHyperNodes extends TeaModel {
        /**
         * <p>The hypernode ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e01-cn-zvp2tgykr08</p>
         */
        @NameInMap("HyperNodeId")
        public String hyperNodeId;

        public static ShrinkClusterRequestNodeGroupsHyperNodes build(java.util.Map<String, ?> map) throws Exception {
            ShrinkClusterRequestNodeGroupsHyperNodes self = new ShrinkClusterRequestNodeGroupsHyperNodes();
            return TeaModel.build(map, self);
        }

        public ShrinkClusterRequestNodeGroupsHyperNodes setHyperNodeId(String hyperNodeId) {
            this.hyperNodeId = hyperNodeId;
            return this;
        }
        public String getHyperNodeId() {
            return this.hyperNodeId;
        }

    }

    public static class ShrinkClusterRequestNodeGroupsNodes extends TeaModel {
        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e01poc-cn-zmb2ypjdc01</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        public static ShrinkClusterRequestNodeGroupsNodes build(java.util.Map<String, ?> map) throws Exception {
            ShrinkClusterRequestNodeGroupsNodes self = new ShrinkClusterRequestNodeGroupsNodes();
            return TeaModel.build(map, self);
        }

        public ShrinkClusterRequestNodeGroupsNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

    }

    public static class ShrinkClusterRequestNodeGroups extends TeaModel {
        /**
         * <p>The hypernode list.</p>
         */
        @NameInMap("HyperNodes")
        public java.util.List<ShrinkClusterRequestNodeGroupsHyperNodes> hyperNodes;

        /**
         * <p>The node group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-3b6fbd24b1b845a0</p>
         */
        @NameInMap("NodeGroupId")
        public String nodeGroupId;

        /**
         * <p>The node list.</p>
         */
        @NameInMap("Nodes")
        public java.util.List<ShrinkClusterRequestNodeGroupsNodes> nodes;

        public static ShrinkClusterRequestNodeGroups build(java.util.Map<String, ?> map) throws Exception {
            ShrinkClusterRequestNodeGroups self = new ShrinkClusterRequestNodeGroups();
            return TeaModel.build(map, self);
        }

        public ShrinkClusterRequestNodeGroups setHyperNodes(java.util.List<ShrinkClusterRequestNodeGroupsHyperNodes> hyperNodes) {
            this.hyperNodes = hyperNodes;
            return this;
        }
        public java.util.List<ShrinkClusterRequestNodeGroupsHyperNodes> getHyperNodes() {
            return this.hyperNodes;
        }

        public ShrinkClusterRequestNodeGroups setNodeGroupId(String nodeGroupId) {
            this.nodeGroupId = nodeGroupId;
            return this;
        }
        public String getNodeGroupId() {
            return this.nodeGroupId;
        }

        public ShrinkClusterRequestNodeGroups setNodes(java.util.List<ShrinkClusterRequestNodeGroupsNodes> nodes) {
            this.nodes = nodes;
            return this;
        }
        public java.util.List<ShrinkClusterRequestNodeGroupsNodes> getNodes() {
            return this.nodes;
        }

    }

}
