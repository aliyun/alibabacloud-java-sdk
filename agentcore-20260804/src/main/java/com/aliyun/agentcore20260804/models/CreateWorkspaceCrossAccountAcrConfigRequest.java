// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateWorkspaceCrossAccountAcrConfigRequest extends TeaModel {
    /**
     * <p>Specifies the ACR Enterprise instance ID and RAM pull role ARN of the account that owns the image for shared use in the current workspace.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateWorkspaceCrossAccountAcrConfigRequestBody body;

    public static CreateWorkspaceCrossAccountAcrConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceCrossAccountAcrConfigRequest self = new CreateWorkspaceCrossAccountAcrConfigRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceCrossAccountAcrConfigRequest setBody(CreateWorkspaceCrossAccountAcrConfigRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateWorkspaceCrossAccountAcrConfigRequestBody getBody() {
        return this.body;
    }

    public static class CreateWorkspaceCrossAccountAcrConfigRequestBody extends TeaModel {
        /**
         * <p>The ACR Enterprise instance ID of the account that owns the image. The instance must be in the same region as the current workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-example</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The RAM pull role ARN of the account that owns the image. The role must trust agentcore.aliyuncs.com and have permissions to query the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/acr-pull</p>
         */
        @NameInMap("pullRoleArn")
        public String pullRoleArn;

        public static CreateWorkspaceCrossAccountAcrConfigRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceCrossAccountAcrConfigRequestBody self = new CreateWorkspaceCrossAccountAcrConfigRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceCrossAccountAcrConfigRequestBody setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateWorkspaceCrossAccountAcrConfigRequestBody setPullRoleArn(String pullRoleArn) {
            this.pullRoleArn = pullRoleArn;
            return this;
        }
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

    }

}
