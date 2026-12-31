// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListPipelineVersionsRequest extends TeaModel {
    /**
     * <p>The request context information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Context")
    public ListPipelineVersionsRequestContext context;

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
     * <p>The ID of the operating user.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>The task identifier used to query submit records. You must specify one and only one of PipelineId, FileId, or NodeId.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("QueryId")
    public ListPipelineVersionsRequestQueryId queryId;

    public static ListPipelineVersionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineVersionsRequest self = new ListPipelineVersionsRequest();
        return TeaModel.build(map, self);
    }

    public ListPipelineVersionsRequest setContext(ListPipelineVersionsRequestContext context) {
        this.context = context;
        return this;
    }
    public ListPipelineVersionsRequestContext getContext() {
        return this.context;
    }

    public ListPipelineVersionsRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListPipelineVersionsRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListPipelineVersionsRequest setQueryId(ListPipelineVersionsRequestQueryId queryId) {
        this.queryId = queryId;
        return this;
    }
    public ListPipelineVersionsRequestQueryId getQueryId() {
        return this.queryId;
    }

    public static class ListPipelineVersionsRequestContext extends TeaModel {
        /**
         * <p>The current operating environment. Valid values: DEV: the development environment. PROD: the production environment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("Env")
        public String env;

        /**
         * <p>The ID of the project to which the task to be operated belongs. Workflows only support BASIC projects.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static ListPipelineVersionsRequestContext build(java.util.Map<String, ?> map) throws Exception {
            ListPipelineVersionsRequestContext self = new ListPipelineVersionsRequestContext();
            return TeaModel.build(map, self);
        }

        public ListPipelineVersionsRequestContext setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public ListPipelineVersionsRequestContext setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

    public static class ListPipelineVersionsRequestQueryId extends TeaModel {
        /**
         * <p>The file ID corresponding to the task. This parameter is mutually exclusive with the other two task identifiers. Specify only one of the three.</p>
         * 
         * <strong>example:</strong>
         * <p>23456</p>
         */
        @NameInMap("FileId")
        public Long fileId;

        /**
         * <p>The scheduling node ID corresponding to the task. This parameter is mutually exclusive with the other two task identifiers. Specify only one of the three.</p>
         * 
         * <strong>example:</strong>
         * <p>n_12345</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The pipeline ID of the task. This parameter is mutually exclusive with the other two task identifiers. Specify only one of the three.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("PipelineId")
        public Long pipelineId;

        public static ListPipelineVersionsRequestQueryId build(java.util.Map<String, ?> map) throws Exception {
            ListPipelineVersionsRequestQueryId self = new ListPipelineVersionsRequestQueryId();
            return TeaModel.build(map, self);
        }

        public ListPipelineVersionsRequestQueryId setFileId(Long fileId) {
            this.fileId = fileId;
            return this;
        }
        public Long getFileId() {
            return this.fileId;
        }

        public ListPipelineVersionsRequestQueryId setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public ListPipelineVersionsRequestQueryId setPipelineId(Long pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }
        public Long getPipelineId() {
            return this.pipelineId;
        }

    }

}
