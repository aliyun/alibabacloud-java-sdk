// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitMergeRequestResponseBody extends TeaModel {
    /**
     * <p>The resource details.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("GitMergeRequest")
    public GetGitMergeRequestResponseBodyGitMergeRequest gitMergeRequest;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetGitMergeRequestResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGitMergeRequestResponseBody self = new GetGitMergeRequestResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGitMergeRequestResponseBody setGitMergeRequest(GetGitMergeRequestResponseBodyGitMergeRequest gitMergeRequest) {
        this.gitMergeRequest = gitMergeRequest;
        return this;
    }
    public GetGitMergeRequestResponseBodyGitMergeRequest getGitMergeRequest() {
        return this.gitMergeRequest;
    }

    public GetGitMergeRequestResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetGitMergeRequestResponseBodyGitMergeRequest extends TeaModel {
        /**
         * <p>The list of conflicting objects.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;daily_orders:a4df0dcc&quot;]</p>
         */
        @NameInMap("Conflicts")
        public java.util.List<String> conflicts;

        /**
         * <p>The creation time in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The creator.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Creator")
        public String creator;

        /**
         * <p>The time when the merge execution ends, represented as a UNIX timestamp in milliseconds. This field is empty if the end time has not been recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>1720000060000</p>
         */
        @NameInMap("FinishTime")
        public Long finishTime;

        /**
         * <p>The configuration ID of the associated Git repository.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("GitRepositoryId")
        public String gitRepositoryId;

        /**
         * <p>The merge request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The reason for the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The source commit ID used for preview anchoring.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("SourceBranchCommitId")
        public String sourceBranchCommitId;

        /**
         * <p>The name of the source branch.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("SourceBranchName")
        public String sourceBranchName;

        /**
         * <p>The status of the merge request.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The target commit ID used for preview anchoring.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TargetBranchCommitId")
        public String targetBranchCommitId;

        /**
         * <p>The target branch name saved by the system.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TargetBranchName")
        public String targetBranchName;

        public static GetGitMergeRequestResponseBodyGitMergeRequest build(java.util.Map<String, ?> map) throws Exception {
            GetGitMergeRequestResponseBodyGitMergeRequest self = new GetGitMergeRequestResponseBodyGitMergeRequest();
            return TeaModel.build(map, self);
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setConflicts(java.util.List<String> conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public java.util.List<String> getConflicts() {
            return this.conflicts;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setFinishTime(Long finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public Long getFinishTime() {
            return this.finishTime;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setGitRepositoryId(String gitRepositoryId) {
            this.gitRepositoryId = gitRepositoryId;
            return this;
        }
        public String getGitRepositoryId() {
            return this.gitRepositoryId;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setSourceBranchCommitId(String sourceBranchCommitId) {
            this.sourceBranchCommitId = sourceBranchCommitId;
            return this;
        }
        public String getSourceBranchCommitId() {
            return this.sourceBranchCommitId;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setSourceBranchName(String sourceBranchName) {
            this.sourceBranchName = sourceBranchName;
            return this;
        }
        public String getSourceBranchName() {
            return this.sourceBranchName;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setTargetBranchCommitId(String targetBranchCommitId) {
            this.targetBranchCommitId = targetBranchCommitId;
            return this;
        }
        public String getTargetBranchCommitId() {
            return this.targetBranchCommitId;
        }

        public GetGitMergeRequestResponseBodyGitMergeRequest setTargetBranchName(String targetBranchName) {
            this.targetBranchName = targetBranchName;
            return this;
        }
        public String getTargetBranchName() {
            return this.targetBranchName;
        }

    }

}
