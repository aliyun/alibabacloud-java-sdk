// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateIdentityProviderSCIMRequest extends TeaModel {
    /**
     * <p>Submit business parameters as described in this operation. The body parameters of public APIs are mapped to backend wrappers by the gateway. Do not mix them with direct backend body wrappers.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateIdentityProviderSCIMRequestBody body;

    public static UpdateIdentityProviderSCIMRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateIdentityProviderSCIMRequest self = new UpdateIdentityProviderSCIMRequest();
        return TeaModel.build(map, self);
    }

    public UpdateIdentityProviderSCIMRequest setBody(UpdateIdentityProviderSCIMRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateIdentityProviderSCIMRequestBody getBody() {
        return this.body;
    }

    public static class UpdateIdentityProviderSCIMRequestBody extends TeaModel {
        /**
         * <p>When switching methods, set this parameter to JIT or SCIM based on the conflict prompt. You must also pass syncEnabled=false and confirmation. Omit this parameter for normal disabling to retain existing users.</p>
         * 
         * <strong>example:</strong>
         * <p>SCIM</p>
         */
        @NameInMap("clearSource")
        public String clearSource;

        /**
         * <p>Pass the summary from the conflict prompt only after confirming deletion. If the user set changes, you must confirm again. Submit the target configuration only after the cleanup task succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("confirmation")
        public String confirmation;

        /**
         * <p>Do not set this parameter to true during CustomSSO initialization. You can only update this parameter later by calling UpdateIdentityProviderSCIM. Determine the result based on operationStatus.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("syncEnabled")
        public Boolean syncEnabled;

        public static UpdateIdentityProviderSCIMRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateIdentityProviderSCIMRequestBody self = new UpdateIdentityProviderSCIMRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateIdentityProviderSCIMRequestBody setClearSource(String clearSource) {
            this.clearSource = clearSource;
            return this;
        }
        public String getClearSource() {
            return this.clearSource;
        }

        public UpdateIdentityProviderSCIMRequestBody setConfirmation(String confirmation) {
            this.confirmation = confirmation;
            return this;
        }
        public String getConfirmation() {
            return this.confirmation;
        }

        public UpdateIdentityProviderSCIMRequestBody setSyncEnabled(Boolean syncEnabled) {
            this.syncEnabled = syncEnabled;
            return this;
        }
        public Boolean getSyncEnabled() {
            return this.syncEnabled;
        }

    }

}
