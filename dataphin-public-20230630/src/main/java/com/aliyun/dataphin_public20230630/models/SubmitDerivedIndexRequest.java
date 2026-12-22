// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitDerivedIndexRequest extends TeaModel {
    /**
     * <p>The request command.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public SubmitDerivedIndexRequestCommand command;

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
     * <p>The operating user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. All derived metrics must belong to this project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to pass Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static SubmitDerivedIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitDerivedIndexRequest self = new SubmitDerivedIndexRequest();
        return TeaModel.build(map, self);
    }

    public SubmitDerivedIndexRequest setCommand(SubmitDerivedIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public SubmitDerivedIndexRequestCommand getCommand() {
        return this.command;
    }

    public SubmitDerivedIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public SubmitDerivedIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public SubmitDerivedIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class SubmitDerivedIndexRequestCommand extends TeaModel {
        /**
         * <p>The list of derived metric IDs.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("DerivedIndexIdList")
        public java.util.List<Long> derivedIndexIdList;

        /**
         * <p>Optional. The submission reason or change description. Recommended maximum length: 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Submit derived metrics</p>
         */
        @NameInMap("SubmitComment")
        public String submitComment;

        public static SubmitDerivedIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            SubmitDerivedIndexRequestCommand self = new SubmitDerivedIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public SubmitDerivedIndexRequestCommand setDerivedIndexIdList(java.util.List<Long> derivedIndexIdList) {
            this.derivedIndexIdList = derivedIndexIdList;
            return this;
        }
        public java.util.List<Long> getDerivedIndexIdList() {
            return this.derivedIndexIdList;
        }

        public SubmitDerivedIndexRequestCommand setSubmitComment(String submitComment) {
            this.submitComment = submitComment;
            return this;
        }
        public String getSubmitComment() {
            return this.submitComment;
        }

    }

}
