// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestFileDetailsResponseBody extends TeaModel {
    /**
     * <p>The details of the source and target files. The order is the same as that of the input parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("FileDetails")
    public java.util.List<ListGitMergeRequestFileDetailsResponseBodyFileDetails> fileDetails;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListGitMergeRequestFileDetailsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestFileDetailsResponseBody self = new ListGitMergeRequestFileDetailsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestFileDetailsResponseBody setFileDetails(java.util.List<ListGitMergeRequestFileDetailsResponseBodyFileDetails> fileDetails) {
        this.fileDetails = fileDetails;
        return this;
    }
    public java.util.List<ListGitMergeRequestFileDetailsResponseBodyFileDetails> getFileDetails() {
        return this.fileDetails;
    }

    public ListGitMergeRequestFileDetailsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile extends TeaModel {
        /**
         * <p>The email address of the author.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("AuthorEmail")
        public String authorEmail;

        /**
         * <p>The name of the author.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("AuthorName")
        public String authorName;

        /**
         * <p>The ID of the last commit that modified the file.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("CommitId")
        public String commitId;

        /**
         * <p>The commit message.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("CommitMessage")
        public String commitMessage;

        /**
         * <p>The commit time in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CommittedTime")
        public Long committedTime;

        /**
         * <p>The script content. This value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Content")
        public String content;

        /**
         * <p>The path of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The FlowSpec JSON text.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Spec")
        public String spec;

        public static ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile self = new ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setAuthorEmail(String authorEmail) {
            this.authorEmail = authorEmail;
            return this;
        }
        public String getAuthorEmail() {
            return this.authorEmail;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setAuthorName(String authorName) {
            this.authorName = authorName;
            return this;
        }
        public String getAuthorName() {
            return this.authorName;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setCommitId(String commitId) {
            this.commitId = commitId;
            return this;
        }
        public String getCommitId() {
            return this.commitId;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setCommitMessage(String commitMessage) {
            this.commitMessage = commitMessage;
            return this;
        }
        public String getCommitMessage() {
            return this.commitMessage;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setCommittedTime(Long committedTime) {
            this.committedTime = committedTime;
            return this;
        }
        public Long getCommittedTime() {
            return this.committedTime;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

    }

    public static class ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile extends TeaModel {
        /**
         * <p>The email address of the author.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("AuthorEmail")
        public String authorEmail;

        /**
         * <p>The name of the author.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("AuthorName")
        public String authorName;

        /**
         * <p>The ID of the last commit that modified the file.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("CommitId")
        public String commitId;

        /**
         * <p>The commit message.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("CommitMessage")
        public String commitMessage;

        /**
         * <p>The commit time in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CommittedTime")
        public Long committedTime;

        /**
         * <p>The script content. This value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Content")
        public String content;

        /**
         * <p>The path of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The FlowSpec JSON text.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Spec")
        public String spec;

        public static ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile self = new ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setAuthorEmail(String authorEmail) {
            this.authorEmail = authorEmail;
            return this;
        }
        public String getAuthorEmail() {
            return this.authorEmail;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setAuthorName(String authorName) {
            this.authorName = authorName;
            return this;
        }
        public String getAuthorName() {
            return this.authorName;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setCommitId(String commitId) {
            this.commitId = commitId;
            return this;
        }
        public String getCommitId() {
            return this.commitId;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setCommitMessage(String commitMessage) {
            this.commitMessage = commitMessage;
            return this;
        }
        public String getCommitMessage() {
            return this.commitMessage;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setCommittedTime(Long committedTime) {
            this.committedTime = committedTime;
            return this;
        }
        public Long getCommittedTime() {
            return this.committedTime;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

    }

    public static class ListGitMergeRequestFileDetailsResponseBodyFileDetails extends TeaModel {
        /**
         * <p>The logical identifier of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("LogicalName")
        public String logicalName;

        /**
         * <p>The UUID of the object. This value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The source file. This value is empty when the file is deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("SourceFile")
        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile sourceFile;

        /**
         * <p>The target file. This value is empty when the file is newly added.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TargetFile")
        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile targetFile;

        public static ListGitMergeRequestFileDetailsResponseBodyFileDetails build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestFileDetailsResponseBodyFileDetails self = new ListGitMergeRequestFileDetailsResponseBodyFileDetails();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetails setLogicalName(String logicalName) {
            this.logicalName = logicalName;
            return this;
        }
        public String getLogicalName() {
            return this.logicalName;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetails setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetails setSourceFile(ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile sourceFile) {
            this.sourceFile = sourceFile;
            return this;
        }
        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsSourceFile getSourceFile() {
            return this.sourceFile;
        }

        public ListGitMergeRequestFileDetailsResponseBodyFileDetails setTargetFile(ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile targetFile) {
            this.targetFile = targetFile;
            return this;
        }
        public ListGitMergeRequestFileDetailsResponseBodyFileDetailsTargetFile getTargetFile() {
            return this.targetFile;
        }

    }

}
