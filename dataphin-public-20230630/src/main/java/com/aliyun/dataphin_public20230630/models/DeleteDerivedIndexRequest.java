// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteDerivedIndexRequest extends TeaModel {
    /**
     * <p>The request command.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public DeleteDerivedIndexRequestCommand command;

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
     * <p>Required. The positive integer ID of the target project. All derived metrics must belong to this project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static DeleteDerivedIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDerivedIndexRequest self = new DeleteDerivedIndexRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDerivedIndexRequest setCommand(DeleteDerivedIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public DeleteDerivedIndexRequestCommand getCommand() {
        return this.command;
    }

    public DeleteDerivedIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public DeleteDerivedIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public DeleteDerivedIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class DeleteDerivedIndexRequestCommand extends TeaModel {
        /**
         * <p>Optional. The reason for deletion or change description. Maximum of 128 characters. An empty string is used if omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>Delete derived metric</p>
         */
        @NameInMap("DeleteComment")
        public String deleteComment;

        /**
         * <p>The list of derived metric IDs.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("DerivedIndexIdList")
        public java.util.List<Long> derivedIndexIdList;

        public static DeleteDerivedIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            DeleteDerivedIndexRequestCommand self = new DeleteDerivedIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public DeleteDerivedIndexRequestCommand setDeleteComment(String deleteComment) {
            this.deleteComment = deleteComment;
            return this;
        }
        public String getDeleteComment() {
            return this.deleteComment;
        }

        public DeleteDerivedIndexRequestCommand setDerivedIndexIdList(java.util.List<Long> derivedIndexIdList) {
            this.derivedIndexIdList = derivedIndexIdList;
            return this;
        }
        public java.util.List<Long> getDerivedIndexIdList() {
            return this.derivedIndexIdList;
        }

    }

}
