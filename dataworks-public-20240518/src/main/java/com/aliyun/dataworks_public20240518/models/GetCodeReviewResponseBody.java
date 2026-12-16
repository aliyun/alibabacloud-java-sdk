// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCodeReviewResponseBody extends TeaModel {
    /**
     * <p>The code review metadata.</p>
     */
    @NameInMap("CodeReview")
    public GetCodeReviewResponseBodyCodeReview codeReview;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetCodeReviewResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCodeReviewResponseBody self = new GetCodeReviewResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCodeReviewResponseBody setCodeReview(GetCodeReviewResponseBodyCodeReview codeReview) {
        this.codeReview = codeReview;
        return this;
    }
    public GetCodeReviewResponseBodyCodeReview getCodeReview() {
        return this.codeReview;
    }

    public GetCodeReviewResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetCodeReviewResponseBodyCodeReview extends TeaModel {
        /**
         * <p>The node command of the root object.</p>
         * 
         * <strong>example:</strong>
         * <p>WORKFLOW</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The creation time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1793145600000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The account ID of the actual submitter.</p>
         * 
         * <strong>example:</strong>
         * <p>209000000000000002</p>
         */
        @NameInMap("Creator")
        public String creator;

        /**
         * <p>The review description provided at creation.</p>
         * 
         * <strong>example:</strong>
         * <p>Code review</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The account ID of the final reviewer. This field is empty if the review has not been approved.</p>
         * 
         * <strong>example:</strong>
         * <p>209000000000000001</p>
         */
        @NameInMap("FinalReviewer")
        public String finalReviewer;

        /**
         * <p>The unique identifier of the review.</p>
         * 
         * <strong>example:</strong>
         * <p>review-id</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The modification time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1793145600000</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The ID of the root review object.</p>
         * 
         * <strong>example:</strong>
         * <p>8600000000000000001</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The name of the root review object.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_workflow</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        /**
         * <p>The root object type.</p>
         * 
         * <strong>example:</strong>
         * <p>WorkflowDefinition</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>23620</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The review time. This field is empty if the review has not been approved. The value is a 13-digit UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793145660000</p>
         */
        @NameInMap("ReviewTime")
        public Long reviewTime;

        /**
         * <p>The list of account IDs of the specified reviewers.</p>
         */
        @NameInMap("Reviewers")
        public java.util.List<String> reviewers;

        /**
         * <p>The review status.</p>
         * 
         * <strong>example:</strong>
         * <p>Reviewing</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetCodeReviewResponseBodyCodeReview build(java.util.Map<String, ?> map) throws Exception {
            GetCodeReviewResponseBodyCodeReview self = new GetCodeReviewResponseBodyCodeReview();
            return TeaModel.build(map, self);
        }

        public GetCodeReviewResponseBodyCodeReview setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public GetCodeReviewResponseBodyCodeReview setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetCodeReviewResponseBodyCodeReview setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public GetCodeReviewResponseBodyCodeReview setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetCodeReviewResponseBodyCodeReview setFinalReviewer(String finalReviewer) {
            this.finalReviewer = finalReviewer;
            return this;
        }
        public String getFinalReviewer() {
            return this.finalReviewer;
        }

        public GetCodeReviewResponseBodyCodeReview setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetCodeReviewResponseBodyCodeReview setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public GetCodeReviewResponseBodyCodeReview setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public GetCodeReviewResponseBodyCodeReview setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public GetCodeReviewResponseBodyCodeReview setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetCodeReviewResponseBodyCodeReview setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetCodeReviewResponseBodyCodeReview setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetCodeReviewResponseBodyCodeReview setReviewTime(Long reviewTime) {
            this.reviewTime = reviewTime;
            return this;
        }
        public Long getReviewTime() {
            return this.reviewTime;
        }

        public GetCodeReviewResponseBodyCodeReview setReviewers(java.util.List<String> reviewers) {
            this.reviewers = reviewers;
            return this;
        }
        public java.util.List<String> getReviewers() {
            return this.reviewers;
        }

        public GetCodeReviewResponseBodyCodeReview setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
