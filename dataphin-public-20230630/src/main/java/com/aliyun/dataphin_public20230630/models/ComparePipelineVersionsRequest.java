// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ComparePipelineVersionsRequest extends TeaModel {
    /**
     * <p>Specifies the pipeline and version numbers to be compared. If only PipelineId is provided, the current draft and the online version are compared.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("CompareCommand")
    public ComparePipelineVersionsRequestCompareCommand compareCommand;

    /**
     * <p>The request context information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Context")
    public ComparePipelineVersionsRequestContext context;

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
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    public static ComparePipelineVersionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ComparePipelineVersionsRequest self = new ComparePipelineVersionsRequest();
        return TeaModel.build(map, self);
    }

    public ComparePipelineVersionsRequest setCompareCommand(ComparePipelineVersionsRequestCompareCommand compareCommand) {
        this.compareCommand = compareCommand;
        return this;
    }
    public ComparePipelineVersionsRequestCompareCommand getCompareCommand() {
        return this.compareCommand;
    }

    public ComparePipelineVersionsRequest setContext(ComparePipelineVersionsRequestContext context) {
        this.context = context;
        return this;
    }
    public ComparePipelineVersionsRequestContext getContext() {
        return this.context;
    }

    public ComparePipelineVersionsRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ComparePipelineVersionsRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public static class ComparePipelineVersionsRequestCompareCommand extends TeaModel {
        /**
         * <p>The left commit version number, which is obtained from the Version parameter of ListPipelineVersions. If this parameter is omitted, the current draft is used.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("LeftVersion")
        public Integer leftVersion;

        /**
         * <p>The pipeline ID of the task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("PipelineId")
        public Long pipelineId;

        /**
         * <p>The right commit version number. If this parameter is omitted, the latest submitted version is used for BASIC projects, and the latest published version is used for dual-environment projects. Specify this parameter when no online version is available.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("RightVersion")
        public Integer rightVersion;

        public static ComparePipelineVersionsRequestCompareCommand build(java.util.Map<String, ?> map) throws Exception {
            ComparePipelineVersionsRequestCompareCommand self = new ComparePipelineVersionsRequestCompareCommand();
            return TeaModel.build(map, self);
        }

        public ComparePipelineVersionsRequestCompareCommand setLeftVersion(Integer leftVersion) {
            this.leftVersion = leftVersion;
            return this;
        }
        public Integer getLeftVersion() {
            return this.leftVersion;
        }

        public ComparePipelineVersionsRequestCompareCommand setPipelineId(Long pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }
        public Long getPipelineId() {
            return this.pipelineId;
        }

        public ComparePipelineVersionsRequestCompareCommand setRightVersion(Integer rightVersion) {
            this.rightVersion = rightVersion;
            return this;
        }
        public Integer getRightVersion() {
            return this.rightVersion;
        }

    }

    public static class ComparePipelineVersionsRequestContext extends TeaModel {
        /**
         * <p>The current operation environment. DEV indicates the development environment, and PROD indicates the production environment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("Env")
        public String env;

        /**
         * <p>The ID of the project to which the task to be operated belongs. Workflows support only BASIC projects.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static ComparePipelineVersionsRequestContext build(java.util.Map<String, ?> map) throws Exception {
            ComparePipelineVersionsRequestContext self = new ComparePipelineVersionsRequestContext();
            return TeaModel.build(map, self);
        }

        public ComparePipelineVersionsRequestContext setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public ComparePipelineVersionsRequestContext setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

}
