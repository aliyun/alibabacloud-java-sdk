// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class PublishObjectListRequest extends TeaModel {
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

    /**
     * <p>The publish command.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PublishCommand")
    public PublishObjectListRequestPublishCommand publishCommand;

    public static PublishObjectListRequest build(java.util.Map<String, ?> map) throws Exception {
        PublishObjectListRequest self = new PublishObjectListRequest();
        return TeaModel.build(map, self);
    }

    public PublishObjectListRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public PublishObjectListRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public PublishObjectListRequest setPublishCommand(PublishObjectListRequestPublishCommand publishCommand) {
        this.publishCommand = publishCommand;
        return this;
    }
    public PublishObjectListRequestPublishCommand getPublishCommand() {
        return this.publishCommand;
    }

    public static class PublishObjectListRequestPublishCommand extends TeaModel {
        /**
         * <p>The publish information. The maximum length of the string is 1,024 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Publish</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>Specifies whether to enable publish approval. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("OpenPublishApprove")
        public Boolean openPublishApprove;

        /**
         * <p>The project ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The list of pending publish record IDs to be published. The maximum number of submit IDs is 50.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SubmitIdList")
        public java.util.List<Long> submitIdList;

        public static PublishObjectListRequestPublishCommand build(java.util.Map<String, ?> map) throws Exception {
            PublishObjectListRequestPublishCommand self = new PublishObjectListRequestPublishCommand();
            return TeaModel.build(map, self);
        }

        public PublishObjectListRequestPublishCommand setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public PublishObjectListRequestPublishCommand setOpenPublishApprove(Boolean openPublishApprove) {
            this.openPublishApprove = openPublishApprove;
            return this;
        }
        public Boolean getOpenPublishApprove() {
            return this.openPublishApprove;
        }

        public PublishObjectListRequestPublishCommand setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public PublishObjectListRequestPublishCommand setSubmitIdList(java.util.List<Long> submitIdList) {
            this.submitIdList = submitIdList;
            return this;
        }
        public java.util.List<Long> getSubmitIdList() {
            return this.submitIdList;
        }

    }

}
