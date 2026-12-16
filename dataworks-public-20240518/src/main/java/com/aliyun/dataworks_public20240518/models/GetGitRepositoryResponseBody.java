// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitRepositoryResponseBody extends TeaModel {
    /**
     * <p>The resource details.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("GitRepository")
    public GetGitRepositoryResponseBodyGitRepository gitRepository;

    /**
     * <p>The request identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetGitRepositoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGitRepositoryResponseBody self = new GetGitRepositoryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGitRepositoryResponseBody setGitRepository(GetGitRepositoryResponseBodyGitRepository gitRepository) {
        this.gitRepository = gitRepository;
        return this;
    }
    public GetGitRepositoryResponseBodyGitRepository getGitRepository() {
        return this.gitRepository;
    }

    public GetGitRepositoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetGitRepositoryResponseBodyGitRepositoryManagedBranches extends TeaModel {
        /**
         * <p>The name of the system branch.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The branch role. Only SystemSave is supported in this batch.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetGitRepositoryResponseBodyGitRepositoryManagedBranches build(java.util.Map<String, ?> map) throws Exception {
            GetGitRepositoryResponseBodyGitRepositoryManagedBranches self = new GetGitRepositoryResponseBodyGitRepositoryManagedBranches();
            return TeaModel.build(map, self);
        }

        public GetGitRepositoryResponseBodyGitRepositoryManagedBranches setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGitRepositoryResponseBodyGitRepositoryManagedBranches setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetGitRepositoryResponseBodyGitRepository extends TeaModel {
        /**
         * <p>The code synchronization status.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("CodeSyncStatus")
        public String codeSyncStatus;

        /**
         * <p>The connection configuration in JSON format. The private key is always masked as ******.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ConnectionProperties")
        public String connectionProperties;

        /**
         * <p>The connection and authentication mode.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ConnectionPropertiesMode")
        public String connectionPropertiesMode;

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
         * <p>The code repository configuration identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The branches managed by the system.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ManagedBranches")
        public java.util.List<GetGitRepositoryResponseBodyGitRepositoryManagedBranches> managedBranches;

        /**
         * <p>The reason why synchronization failed to start.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Modifier")
        public String modifier;

        /**
         * <p>The modification time in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The workspace identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static GetGitRepositoryResponseBodyGitRepository build(java.util.Map<String, ?> map) throws Exception {
            GetGitRepositoryResponseBodyGitRepository self = new GetGitRepositoryResponseBodyGitRepository();
            return TeaModel.build(map, self);
        }

        public GetGitRepositoryResponseBodyGitRepository setCodeSyncStatus(String codeSyncStatus) {
            this.codeSyncStatus = codeSyncStatus;
            return this;
        }
        public String getCodeSyncStatus() {
            return this.codeSyncStatus;
        }

        public GetGitRepositoryResponseBodyGitRepository setConnectionProperties(String connectionProperties) {
            this.connectionProperties = connectionProperties;
            return this;
        }
        public String getConnectionProperties() {
            return this.connectionProperties;
        }

        public GetGitRepositoryResponseBodyGitRepository setConnectionPropertiesMode(String connectionPropertiesMode) {
            this.connectionPropertiesMode = connectionPropertiesMode;
            return this;
        }
        public String getConnectionPropertiesMode() {
            return this.connectionPropertiesMode;
        }

        public GetGitRepositoryResponseBodyGitRepository setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetGitRepositoryResponseBodyGitRepository setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public GetGitRepositoryResponseBodyGitRepository setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetGitRepositoryResponseBodyGitRepository setManagedBranches(java.util.List<GetGitRepositoryResponseBodyGitRepositoryManagedBranches> managedBranches) {
            this.managedBranches = managedBranches;
            return this;
        }
        public java.util.List<GetGitRepositoryResponseBodyGitRepositoryManagedBranches> getManagedBranches() {
            return this.managedBranches;
        }

        public GetGitRepositoryResponseBodyGitRepository setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetGitRepositoryResponseBodyGitRepository setModifier(String modifier) {
            this.modifier = modifier;
            return this;
        }
        public String getModifier() {
            return this.modifier;
        }

        public GetGitRepositoryResponseBodyGitRepository setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public GetGitRepositoryResponseBodyGitRepository setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

}
