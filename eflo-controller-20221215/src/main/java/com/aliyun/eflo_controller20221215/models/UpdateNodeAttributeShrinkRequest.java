// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class UpdateNodeAttributeShrinkRequest extends TeaModel {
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
    public String networkOptionsShrink;

    /**
     * <p>The list of node IDs. The nodes must be Lingjun nodes in the running state. You can call the ListClusterNodes operation to query the nodes. You can specify a maximum of 500 nodes at a time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;e01-cn-067da4ca9c2&quot;]</p>
     */
    @NameInMap("NodeIds")
    public String nodeIdsShrink;

    public static UpdateNodeAttributeShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNodeAttributeShrinkRequest self = new UpdateNodeAttributeShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNodeAttributeShrinkRequest setIgnoreFailedNodeTasks(Boolean ignoreFailedNodeTasks) {
        this.ignoreFailedNodeTasks = ignoreFailedNodeTasks;
        return this;
    }
    public Boolean getIgnoreFailedNodeTasks() {
        return this.ignoreFailedNodeTasks;
    }

    public UpdateNodeAttributeShrinkRequest setKeyPairName(String keyPairName) {
        this.keyPairName = keyPairName;
        return this;
    }
    public String getKeyPairName() {
        return this.keyPairName;
    }

    public UpdateNodeAttributeShrinkRequest setLoginPassword(String loginPassword) {
        this.loginPassword = loginPassword;
        return this;
    }
    public String getLoginPassword() {
        return this.loginPassword;
    }

    public UpdateNodeAttributeShrinkRequest setNetworkOptionsShrink(String networkOptionsShrink) {
        this.networkOptionsShrink = networkOptionsShrink;
        return this;
    }
    public String getNetworkOptionsShrink() {
        return this.networkOptionsShrink;
    }

    public UpdateNodeAttributeShrinkRequest setNodeIdsShrink(String nodeIdsShrink) {
        this.nodeIdsShrink = nodeIdsShrink;
        return this;
    }
    public String getNodeIdsShrink() {
        return this.nodeIdsShrink;
    }

}
