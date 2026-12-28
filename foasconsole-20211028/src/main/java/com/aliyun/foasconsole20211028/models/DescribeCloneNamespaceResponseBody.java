// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class DescribeCloneNamespaceResponseBody extends TeaModel {
    /**
     * <p>The list of project namespace cloning records.</p>
     */
    @NameInMap("CloneNamespaces")
    public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespaces> cloneNamespaces;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageIndex")
    public Integer pageIndex;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-4718-9012-1234567890AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPage")
    public Integer totalPage;

    public static DescribeCloneNamespaceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCloneNamespaceResponseBody self = new DescribeCloneNamespaceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCloneNamespaceResponseBody setCloneNamespaces(java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespaces> cloneNamespaces) {
        this.cloneNamespaces = cloneNamespaces;
        return this;
    }
    public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespaces> getCloneNamespaces() {
        return this.cloneNamespaces;
    }

    public DescribeCloneNamespaceResponseBody setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
        return this;
    }
    public Integer getPageIndex() {
        return this.pageIndex;
    }

    public DescribeCloneNamespaceResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeCloneNamespaceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeCloneNamespaceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeCloneNamespaceResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public DescribeCloneNamespaceResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf extends TeaModel {
        /**
         * <p>Specifies whether to clone streaming jobs with state.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CloneDeploymentWithState")
        public Boolean cloneDeploymentWithState;

        /**
         * <p>The cloning type.</p>
         * 
         * <strong>example:</strong>
         * <p>PART</p>
         */
        @NameInMap("CloneType")
        public String cloneType;

        /**
         * <p>The version identifier in the cloning configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>V2</p>
         */
        @NameInMap("CloneVersion")
        public String cloneVersion;

        /**
         * <p>The error handling policy for cloning failures.</p>
         * 
         * <strong>example:</strong>
         * <p>SKIP</p>
         */
        @NameInMap("ErrorHandlingMode")
        public String errorHandlingMode;

        /**
         * <p>The list of selected resource types to clone.</p>
         */
        @NameInMap("SelectedCloneTypes")
        public java.util.List<String> selectedCloneTypes;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf setCloneDeploymentWithState(Boolean cloneDeploymentWithState) {
            this.cloneDeploymentWithState = cloneDeploymentWithState;
            return this;
        }
        public Boolean getCloneDeploymentWithState() {
            return this.cloneDeploymentWithState;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf setCloneType(String cloneType) {
            this.cloneType = cloneType;
            return this;
        }
        public String getCloneType() {
            return this.cloneType;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf setCloneVersion(String cloneVersion) {
            this.cloneVersion = cloneVersion;
            return this;
        }
        public String getCloneVersion() {
            return this.cloneVersion;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf setErrorHandlingMode(String errorHandlingMode) {
            this.errorHandlingMode = errorHandlingMode;
            return this;
        }
        public String getErrorHandlingMode() {
            return this.errorHandlingMode;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf setSelectedCloneTypes(java.util.List<String> selectedCloneTypes) {
            this.selectedCloneTypes = selectedCloneTypes;
            return this;
        }
        public java.util.List<String> getSelectedCloneTypes() {
            return this.selectedCloneTypes;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState extends TeaModel {
        /**
         * <p>The ID of the job in the target project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>58718c99-3b29-4c5e-93bb-c9fc4ec7****</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        /**
         * <p>The name of the job in the target project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>flink-stateful-job</p>
         */
        @NameInMap("TargetName")
        public String targetName;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState setTargetName(String targetName) {
            this.targetName = targetName;
            return this;
        }
        public String getTargetName() {
            return this.targetName;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState extends TeaModel {
        /**
         * <p>The ID of the job in the target project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>58718c99-3b29-4c5e-93bb-c9fc4ec6****</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        /**
         * <p>The name of the job in the target project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>flink-stateless-job</p>
         */
        @NameInMap("TargetName")
        public String targetName;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState setTargetName(String targetName) {
            this.targetName = targetName;
            return this;
        }
        public String getTargetName() {
            return this.targetName;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext extends TeaModel {
        /**
         * <p>The list of jobs cloned with state.</p>
         */
        @NameInMap("DeploymentsWithState")
        public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState> deploymentsWithState;

        /**
         * <p>The list of jobs cloned without state.</p>
         */
        @NameInMap("DeploymentsWithoutState")
        public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState> deploymentsWithoutState;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext setDeploymentsWithState(java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState> deploymentsWithState) {
            this.deploymentsWithState = deploymentsWithState;
            return this;
        }
        public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithState> getDeploymentsWithState() {
            return this.deploymentsWithState;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext setDeploymentsWithoutState(java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState> deploymentsWithoutState) {
            this.deploymentsWithoutState = deploymentsWithoutState;
            return this;
        }
        public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContextDeploymentsWithoutState> getDeploymentsWithoutState() {
            return this.deploymentsWithoutState;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext extends TeaModel {
        /**
         * <p>The metadata renaming records.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;CATALOG&quot;:[{&quot;OriginalName&quot;:&quot;example-catalog&quot;,&quot;NewName&quot;:&quot;example-catalog-copy&quot;}]}</p>
         */
        @NameInMap("RenamedMetaData")
        public java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> renamedMetaData;

        /**
         * <p>The job information for stateful and stateless cloning.</p>
         */
        @NameInMap("StateCloneContext")
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext stateCloneContext;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext setRenamedMetaData(java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> renamedMetaData) {
            this.renamedMetaData = renamedMetaData;
            return this;
        }
        public java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> getRenamedMetaData() {
            return this.renamedMetaData;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext setStateCloneContext(DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext stateCloneContext) {
            this.stateCloneContext = stateCloneContext;
            return this;
        }
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContextStateCloneContext getStateCloneContext() {
            return this.stateCloneContext;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress extends TeaModel {
        /**
         * <p>The resource count of resources that failed to clone.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Failed")
        public Integer failed;

        /**
         * <p>The details of cloning failures.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;catalog-1&quot;:&quot;Unexpected error&quot;}</p>
         */
        @NameInMap("Failures")
        public java.util.Map<String, String> failures;

        /**
         * <p>The resource count of successfully cloned resources.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Success")
        public Integer success;

        /**
         * <p>The total number of resources for the resource kind.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress setFailed(Integer failed) {
            this.failed = failed;
            return this;
        }
        public Integer getFailed() {
            return this.failed;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress setFailures(java.util.Map<String, String> failures) {
            this.failures = failures;
            return this;
        }
        public java.util.Map<String, String> getFailures() {
            return this.failures;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress setSuccess(Integer success) {
            this.success = success;
            return this;
        }
        public Integer getSuccess() {
            return this.success;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress extends TeaModel {
        /**
         * <p>The cloning statistics for the resource kind.</p>
         */
        @NameInMap("CloneProgress")
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress cloneProgress;

        /**
         * <p>The resource kind.</p>
         * 
         * <strong>example:</strong>
         * <p>CATALOG</p>
         */
        @NameInMap("ResourceKind")
        public String resourceKind;

        public static DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress self = new DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress setCloneProgress(DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress cloneProgress) {
            this.cloneProgress = cloneProgress;
            return this;
        }
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgressCloneProgress getCloneProgress() {
            return this.cloneProgress;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress setResourceKind(String resourceKind) {
            this.resourceKind = resourceKind;
            return this;
        }
        public String getResourceKind() {
            return this.resourceKind;
        }

    }

    public static class DescribeCloneNamespaceResponseBodyCloneNamespaces extends TeaModel {
        /**
         * <p>The reason for the cloning failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Unexpected error</p>
         */
        @NameInMap("Failure")
        public String failure;

        /**
         * <p>The project namespace cloning configuration.</p>
         */
        @NameInMap("NamespaceCloneConf")
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf namespaceCloneConf;

        /**
         * <p>The renaming and job status information during the cloning process.</p>
         */
        @NameInMap("NamespaceCloneContext")
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext namespaceCloneContext;

        /**
         * <p>The ID of the project namespace cloning record.</p>
         * 
         * <strong>example:</strong>
         * <p>5b95dc6a-4090-40c2-924f-32528197ec8b</p>
         */
        @NameInMap("NamespaceCloneId")
        public String namespaceCloneId;

        /**
         * <p>The cloning progress for each resource kind.</p>
         */
        @NameInMap("NamespaceCloneProgress")
        public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress> namespaceCloneProgress;

        /**
         * <p>The instance ID of the source workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>f-cn-wwo36qj****</p>
         */
        @NameInMap("SourceInstanceId")
        public String sourceInstanceId;

        /**
         * <p>The name of the source workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>flink-source</p>
         */
        @NameInMap("SourceInstanceName")
        public String sourceInstanceName;

        /**
         * <p>The name of the source project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>di-59084344584****</p>
         */
        @NameInMap("SourceNamespace")
        public String sourceNamespace;

        /**
         * <p>The ID of the source workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>edcef******b4f</p>
         */
        @NameInMap("SourceWorkspace")
        public String sourceWorkspace;

        /**
         * <p>The expected state.</p>
         * 
         * <strong>example:</strong>
         * <p>CLONED</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The current status.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The instance ID of the target workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>f-cn-wwo36qk****</p>
         */
        @NameInMap("TargetInstanceId")
        public String targetInstanceId;

        /**
         * <p>The name of the target workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>flink-target</p>
         */
        @NameInMap("TargetInstanceName")
        public String targetInstanceName;

        /**
         * <p>The name of the target project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>di-59084344585****</p>
         */
        @NameInMap("TargetNamespace")
        public String targetNamespace;

        /**
         * <p>The ID of the target workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>f5c23******a9e</p>
         */
        @NameInMap("TargetWorkspace")
        public String targetWorkspace;

        public static DescribeCloneNamespaceResponseBodyCloneNamespaces build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloneNamespaceResponseBodyCloneNamespaces self = new DescribeCloneNamespaceResponseBodyCloneNamespaces();
            return TeaModel.build(map, self);
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setFailure(String failure) {
            this.failure = failure;
            return this;
        }
        public String getFailure() {
            return this.failure;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setNamespaceCloneConf(DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf namespaceCloneConf) {
            this.namespaceCloneConf = namespaceCloneConf;
            return this;
        }
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneConf getNamespaceCloneConf() {
            return this.namespaceCloneConf;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setNamespaceCloneContext(DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext namespaceCloneContext) {
            this.namespaceCloneContext = namespaceCloneContext;
            return this;
        }
        public DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneContext getNamespaceCloneContext() {
            return this.namespaceCloneContext;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setNamespaceCloneId(String namespaceCloneId) {
            this.namespaceCloneId = namespaceCloneId;
            return this;
        }
        public String getNamespaceCloneId() {
            return this.namespaceCloneId;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setNamespaceCloneProgress(java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress> namespaceCloneProgress) {
            this.namespaceCloneProgress = namespaceCloneProgress;
            return this;
        }
        public java.util.List<DescribeCloneNamespaceResponseBodyCloneNamespacesNamespaceCloneProgress> getNamespaceCloneProgress() {
            return this.namespaceCloneProgress;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setSourceInstanceId(String sourceInstanceId) {
            this.sourceInstanceId = sourceInstanceId;
            return this;
        }
        public String getSourceInstanceId() {
            return this.sourceInstanceId;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setSourceInstanceName(String sourceInstanceName) {
            this.sourceInstanceName = sourceInstanceName;
            return this;
        }
        public String getSourceInstanceName() {
            return this.sourceInstanceName;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setSourceNamespace(String sourceNamespace) {
            this.sourceNamespace = sourceNamespace;
            return this;
        }
        public String getSourceNamespace() {
            return this.sourceNamespace;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setSourceWorkspace(String sourceWorkspace) {
            this.sourceWorkspace = sourceWorkspace;
            return this;
        }
        public String getSourceWorkspace() {
            return this.sourceWorkspace;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setTargetInstanceId(String targetInstanceId) {
            this.targetInstanceId = targetInstanceId;
            return this;
        }
        public String getTargetInstanceId() {
            return this.targetInstanceId;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setTargetInstanceName(String targetInstanceName) {
            this.targetInstanceName = targetInstanceName;
            return this;
        }
        public String getTargetInstanceName() {
            return this.targetInstanceName;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setTargetNamespace(String targetNamespace) {
            this.targetNamespace = targetNamespace;
            return this;
        }
        public String getTargetNamespace() {
            return this.targetNamespace;
        }

        public DescribeCloneNamespaceResponseBodyCloneNamespaces setTargetWorkspace(String targetWorkspace) {
            this.targetWorkspace = targetWorkspace;
            return this;
        }
        public String getTargetWorkspace() {
            return this.targetWorkspace;
        }

    }

}
