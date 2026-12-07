// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CommitAgentFileUploadRequest extends TeaModel {
    /**
     * <p>The request parameters for submitting an agent file upload.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CommitAgentFileUploadRequestBody body;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected. The space used during submission is the same as the one used when the upload session was created.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static CommitAgentFileUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CommitAgentFileUploadRequest self = new CommitAgentFileUploadRequest();
        return TeaModel.build(map, self);
    }

    public CommitAgentFileUploadRequest setBody(CommitAgentFileUploadRequestBody body) {
        this.body = body;
        return this;
    }
    public CommitAgentFileUploadRequestBody getBody() {
        return this.body;
    }

    public CommitAgentFileUploadRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static class CommitAgentFileUploadRequestBody extends TeaModel {
        /**
         * <p>The staging credential of the current upload session. Pass it back as is when submitting the publish request after a direct file upload.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ref-u1</p>
         */
        @NameInMap("receipt")
        public String receipt;

        public static CommitAgentFileUploadRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CommitAgentFileUploadRequestBody self = new CommitAgentFileUploadRequestBody();
            return TeaModel.build(map, self);
        }

        public CommitAgentFileUploadRequestBody setReceipt(String receipt) {
            this.receipt = receipt;
            return this;
        }
        public String getReceipt() {
            return this.receipt;
        }

    }

}
