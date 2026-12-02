// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateWorkspaceCrossAccountAcrConfigRequest extends TeaModel {
    /**
     * <p>Specify the new RAM pull role ARN and pass the impactToken obtained when the user confirms the list of associated agents. This credential must be provided even if the list is empty.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateWorkspaceCrossAccountAcrConfigRequestBody body;

    public static UpdateWorkspaceCrossAccountAcrConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkspaceCrossAccountAcrConfigRequest self = new UpdateWorkspaceCrossAccountAcrConfigRequest();
        return TeaModel.build(map, self);
    }

    public UpdateWorkspaceCrossAccountAcrConfigRequest setBody(UpdateWorkspaceCrossAccountAcrConfigRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateWorkspaceCrossAccountAcrConfigRequestBody getBody() {
        return this.body;
    }

    public static class UpdateWorkspaceCrossAccountAcrConfigRequestBody extends TeaModel {
        /**
         * <p>The original credential obtained from the associated agent list during user confirmation. This parameter is required even if the number of associated agents is zero.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-confirmation</p>
         */
        @NameInMap("impactToken")
        public String impactToken;

        /**
         * <p>The RAM pull role ARN of the account that owns the image. The role must trust agentcore.aliyuncs.com and have permissions to query the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/acr-pull</p>
         */
        @NameInMap("pullRoleArn")
        public String pullRoleArn;

        public static UpdateWorkspaceCrossAccountAcrConfigRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateWorkspaceCrossAccountAcrConfigRequestBody self = new UpdateWorkspaceCrossAccountAcrConfigRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateWorkspaceCrossAccountAcrConfigRequestBody setImpactToken(String impactToken) {
            this.impactToken = impactToken;
            return this;
        }
        public String getImpactToken() {
            return this.impactToken;
        }

        public UpdateWorkspaceCrossAccountAcrConfigRequestBody setPullRoleArn(String pullRoleArn) {
            this.pullRoleArn = pullRoleArn;
            return this;
        }
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

    }

}
