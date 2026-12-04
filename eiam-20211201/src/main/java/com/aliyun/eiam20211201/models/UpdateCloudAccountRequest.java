// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam20211201.models;

import com.aliyun.tea.*;

public class UpdateCloudAccountRequest extends TeaModel {
    /**
     * <p>Ensures the idempotence of the request. You can generate a parameter value from your client to ensure that the parameter value is unique among different requests. The ClientToken can contain only ASCII characters and cannot exceed 64 characters in length. For more information, see References: <a href="https://www.alibabacloud.com/help/zh/ecs/developer-reference/how-to-ensure-idempotence">How to ensure idempotence</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-example</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The cloud account ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ca_01kmegjc11qa1txxxxx</p>
     */
    @NameInMap("CloudAccountId")
    public String cloudAccountId;

    /**
     * <p>The cloud account name.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_account_xxx</p>
     */
    @NameInMap("CloudAccountName")
    public String cloudAccountName;

    /**
     * <p>The cloud account approval owner.</p>
     */
    @NameInMap("CloudAccountOwner")
    public UpdateCloudAccountRequestCloudAccountOwner cloudAccountOwner;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static UpdateCloudAccountRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCloudAccountRequest self = new UpdateCloudAccountRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCloudAccountRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateCloudAccountRequest setCloudAccountId(String cloudAccountId) {
        this.cloudAccountId = cloudAccountId;
        return this;
    }
    public String getCloudAccountId() {
        return this.cloudAccountId;
    }

    public UpdateCloudAccountRequest setCloudAccountName(String cloudAccountName) {
        this.cloudAccountName = cloudAccountName;
        return this;
    }
    public String getCloudAccountName() {
        return this.cloudAccountName;
    }

    public UpdateCloudAccountRequest setCloudAccountOwner(UpdateCloudAccountRequestCloudAccountOwner cloudAccountOwner) {
        this.cloudAccountOwner = cloudAccountOwner;
        return this;
    }
    public UpdateCloudAccountRequestCloudAccountOwner getCloudAccountOwner() {
        return this.cloudAccountOwner;
    }

    public UpdateCloudAccountRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public static class UpdateCloudAccountRequestCloudAccountOwner extends TeaModel {
        /**
         * <p>The list of owner user IDs.</p>
         */
        @NameInMap("UserIds")
        public java.util.List<String> userIds;

        public static UpdateCloudAccountRequestCloudAccountOwner build(java.util.Map<String, ?> map) throws Exception {
            UpdateCloudAccountRequestCloudAccountOwner self = new UpdateCloudAccountRequestCloudAccountOwner();
            return TeaModel.build(map, self);
        }

        public UpdateCloudAccountRequestCloudAccountOwner setUserIds(java.util.List<String> userIds) {
            this.userIds = userIds;
            return this;
        }
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

    }

}
