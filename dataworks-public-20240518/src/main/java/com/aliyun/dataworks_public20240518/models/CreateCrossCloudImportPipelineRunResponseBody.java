// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateCrossCloudImportPipelineRunResponseBody extends TeaModel {
    /**
     * <p>The business response.</p>
     */
    @NameInMap("Data")
    public CreateCrossCloudImportPipelineRunResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>req-cross-cloud</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the API request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateCrossCloudImportPipelineRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateCrossCloudImportPipelineRunResponseBody self = new CreateCrossCloudImportPipelineRunResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateCrossCloudImportPipelineRunResponseBody setData(CreateCrossCloudImportPipelineRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateCrossCloudImportPipelineRunResponseBodyData getData() {
        return this.data;
    }

    public CreateCrossCloudImportPipelineRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateCrossCloudImportPipelineRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateCrossCloudImportPipelineRunResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the import pipeline run in the destination workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>d4ac6c7f-bd3a-42a9-8ed1-c17efa3ef656</p>
         */
        @NameInMap("ImportPipelineRunId")
        public String importPipelineRunId;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        public static CreateCrossCloudImportPipelineRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateCrossCloudImportPipelineRunResponseBodyData self = new CreateCrossCloudImportPipelineRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateCrossCloudImportPipelineRunResponseBodyData setImportPipelineRunId(String importPipelineRunId) {
            this.importPipelineRunId = importPipelineRunId;
            return this;
        }
        public String getImportPipelineRunId() {
            return this.importPipelineRunId;
        }

        public CreateCrossCloudImportPipelineRunResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

    }

}
