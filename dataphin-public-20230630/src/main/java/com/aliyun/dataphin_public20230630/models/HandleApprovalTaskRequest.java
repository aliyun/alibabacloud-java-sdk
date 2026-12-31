// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class HandleApprovalTaskRequest extends TeaModel {
    /**
     * <p>The approval task processing request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("HandleCommand")
    public HandleApprovalTaskRequestHandleCommand handleCommand;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    public static HandleApprovalTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        HandleApprovalTaskRequest self = new HandleApprovalTaskRequest();
        return TeaModel.build(map, self);
    }

    public HandleApprovalTaskRequest setHandleCommand(HandleApprovalTaskRequestHandleCommand handleCommand) {
        this.handleCommand = handleCommand;
        return this;
    }
    public HandleApprovalTaskRequestHandleCommand getHandleCommand() {
        return this.handleCommand;
    }

    public HandleApprovalTaskRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public HandleApprovalTaskRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public static class HandleApprovalTaskRequestHandleCommand extends TeaModel {
        /**
         * <p>The approval comment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Approved</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>The ID of the approval flow. This value must be the same as the FlowId returned by GetApprovalTaskDetail.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FlowId")
        public Long flowId;

        /**
         * <p>The processing operation. Valid values: APPROVE and REJECT.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>APPROVE</p>
         */
        @NameInMap("Operation")
        public String operation;

        public static HandleApprovalTaskRequestHandleCommand build(java.util.Map<String, ?> map) throws Exception {
            HandleApprovalTaskRequestHandleCommand self = new HandleApprovalTaskRequestHandleCommand();
            return TeaModel.build(map, self);
        }

        public HandleApprovalTaskRequestHandleCommand setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public HandleApprovalTaskRequestHandleCommand setFlowId(Long flowId) {
            this.flowId = flowId;
            return this;
        }
        public Long getFlowId() {
            return this.flowId;
        }

        public HandleApprovalTaskRequestHandleCommand setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

    }

}
