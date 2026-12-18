// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class UpdateNodeAttributeRequest extends TeaModel {
    /**
     * <p>Specifies whether to ignore the nodes that fail to be modified. Valid values:</p>
     * <ul>
     * <li>true: ignores the failed nodes. The task is considered successful as long as at least one node is modified.</li>
     * <li>false: does not ignore the failed nodes. The task fails if any node fails to be modified.
     * Default value: false. Failed nodes remain in the operating state and require manual intervention.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IgnoreFailedNodeTasks")
    public Boolean ignoreFailedNodeTasks;

    /**
     * <p>The name of the key pair. A non-empty string replaces the key pair bound to the nodes. An empty string (&quot;&quot;) unbinds the key pair from the nodes. If you do not specify this parameter, the current key pair bound to the nodes is not modified.</p>
     * 
     * <strong>example:</strong>
     * <p>test-keypair</p>
     */
    @NameInMap("KeyPairName")
    public String keyPairName;

    /**
     * <p>The logon password of the nodes. A non-empty string specifies a new password for the nodes. An empty string (&quot;&quot;) clears the password of the nodes. If you do not specify this parameter, the current password of the nodes is not modified.</p>
     * 
     * <strong>example:</strong>
     * <p>Demo****123!</p>
     */
    @NameInMap("LoginPassword")
    public String loginPassword;

    /**
     * <p>The network configurations of the nodes. If you do not specify this parameter, the current network configurations of the nodes are not modified.</p>
     */
    @NameInMap("NetworkOptions")
    public UpdateNodeAttributeRequestNetworkOptions networkOptions;

    /**
     * <p>The list of node IDs. The nodes must be Lingjun nodes in the running state. You can call the ListClusterNodes operation to query the nodes. You can specify a maximum of 500 nodes at a time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;e01-cn-067da4ca9c2&quot;]</p>
     */
    @NameInMap("NodeIds")
    public java.util.List<String> nodeIds;

    public static UpdateNodeAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNodeAttributeRequest self = new UpdateNodeAttributeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNodeAttributeRequest setIgnoreFailedNodeTasks(Boolean ignoreFailedNodeTasks) {
        this.ignoreFailedNodeTasks = ignoreFailedNodeTasks;
        return this;
    }
    public Boolean getIgnoreFailedNodeTasks() {
        return this.ignoreFailedNodeTasks;
    }

    public UpdateNodeAttributeRequest setKeyPairName(String keyPairName) {
        this.keyPairName = keyPairName;
        return this;
    }
    public String getKeyPairName() {
        return this.keyPairName;
    }

    public UpdateNodeAttributeRequest setLoginPassword(String loginPassword) {
        this.loginPassword = loginPassword;
        return this;
    }
    public String getLoginPassword() {
        return this.loginPassword;
    }

    public UpdateNodeAttributeRequest setNetworkOptions(UpdateNodeAttributeRequestNetworkOptions networkOptions) {
        this.networkOptions = networkOptions;
        return this;
    }
    public UpdateNodeAttributeRequestNetworkOptions getNetworkOptions() {
        return this.networkOptions;
    }

    public UpdateNodeAttributeRequest setNodeIds(java.util.List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }
    public java.util.List<String> getNodeIds() {
        return this.nodeIds;
    }

    public static class UpdateNodeAttributeRequestNetworkOptions extends TeaModel {
        /**
         * <p>Specifies whether to enable jumbo frames for the nodes. Valid values:</p>
         * <ul>
         * <li>false: disables jumbo frames.</li>
         * <li>true: enables jumbo frames.
         * If the instance type supports jumbo frames, you can choose whether to enable them. If jumbo frames are enabled, the maximum transmission unit (MTU) of all elastic network interfaces (ENIs) on the node, including the primary ENI and secondary ENIs, is set to 8500. If jumbo frames are disabled, the MTU of all ENIs on the node is set to 1500.
         * If the instance type does not support jumbo frames, the request is rejected and a 400 InvalidParameter error is returned regardless of whether you set this parameter to true or false.
         * You can call the ListMachineNetworkInfo operation to check whether the instance type supports jumbo frames.</li>
         * </ul>
         * <p>Note: After you modify the jumbo frame configurations, the MTU of newly attached ENIs on the node takes effect based on the latest configurations. For nodes on which eRDMA is disabled, the modifications take effect immediately. For nodes on which eRDMA is enabled, you must run the following dhclient command to update the MTU of the primary ENI, or restart the system for the modifications to take effect:
         * sudo dhclient -r eth0 &amp;&amp; sudo dhclient eth0.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableJumboFrame")
        public Boolean enableJumboFrame;

        public static UpdateNodeAttributeRequestNetworkOptions build(java.util.Map<String, ?> map) throws Exception {
            UpdateNodeAttributeRequestNetworkOptions self = new UpdateNodeAttributeRequestNetworkOptions();
            return TeaModel.build(map, self);
        }

        public UpdateNodeAttributeRequestNetworkOptions setEnableJumboFrame(Boolean enableJumboFrame) {
            this.enableJumboFrame = enableJumboFrame;
            return this;
        }
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

    }

}
