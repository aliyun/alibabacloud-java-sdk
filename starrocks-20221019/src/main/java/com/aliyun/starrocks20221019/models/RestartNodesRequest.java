// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class RestartNodesRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b25e21e24388****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The compute group nodes to restart.</p>
     */
    @NameInMap("RestartNodeGroups")
    public java.util.List<RestartNodesRequestRestartNodeGroups> restartNodeGroups;

    public static RestartNodesRequest build(java.util.Map<String, ?> map) throws Exception {
        RestartNodesRequest self = new RestartNodesRequest();
        return TeaModel.build(map, self);
    }

    public RestartNodesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public RestartNodesRequest setRestartNodeGroups(java.util.List<RestartNodesRequestRestartNodeGroups> restartNodeGroups) {
        this.restartNodeGroups = restartNodeGroups;
        return this;
    }
    public java.util.List<RestartNodesRequestRestartNodeGroups> getRestartNodeGroups() {
        return this.restartNodeGroups;
    }

    public static class RestartNodesRequestRestartNodeGroups extends TeaModel {
        /**
         * <p>Specifies whether to restart the nodes in fast restart mode. Default value: false.</p>
         * <ul>
         * <li>true: Restarts compute nodes in fast restart mode. Compute nodes are restarted in multiple batches. Nodes within a batch are restarted in parallel, and batches execute sequentially.</li>
         * <li>false: Restarts compute nodes in rolling restart mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("FastMode")
        public Boolean fastMode;

        /**
         * <p>The compute group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-dcc7450e06a271b9</p>
         */
        @NameInMap("NodeGroupId")
        public String nodeGroupId;

        /**
         * <p>The list of node IDs.</p>
         */
        @NameInMap("NodeIds")
        public java.util.List<String> nodeIds;

        public static RestartNodesRequestRestartNodeGroups build(java.util.Map<String, ?> map) throws Exception {
            RestartNodesRequestRestartNodeGroups self = new RestartNodesRequestRestartNodeGroups();
            return TeaModel.build(map, self);
        }

        public RestartNodesRequestRestartNodeGroups setFastMode(Boolean fastMode) {
            this.fastMode = fastMode;
            return this;
        }
        public Boolean getFastMode() {
            return this.fastMode;
        }

        public RestartNodesRequestRestartNodeGroups setNodeGroupId(String nodeGroupId) {
            this.nodeGroupId = nodeGroupId;
            return this;
        }
        public String getNodeGroupId() {
            return this.nodeGroupId;
        }

        public RestartNodesRequestRestartNodeGroups setNodeIds(java.util.List<String> nodeIds) {
            this.nodeIds = nodeIds;
            return this;
        }
        public java.util.List<String> getNodeIds() {
            return this.nodeIds;
        }

    }

}
