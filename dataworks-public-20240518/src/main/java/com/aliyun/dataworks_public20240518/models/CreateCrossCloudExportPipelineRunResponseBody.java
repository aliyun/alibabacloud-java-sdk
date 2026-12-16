// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateCrossCloudExportPipelineRunResponseBody extends TeaModel {
    /**
     * <p>The business response.</p>
     */
    @NameInMap("Data")
    public CreateCrossCloudExportPipelineRunResponseBodyData data;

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

    public static CreateCrossCloudExportPipelineRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateCrossCloudExportPipelineRunResponseBody self = new CreateCrossCloudExportPipelineRunResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateCrossCloudExportPipelineRunResponseBody setData(CreateCrossCloudExportPipelineRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateCrossCloudExportPipelineRunResponseBodyData getData() {
        return this.data;
    }

    public CreateCrossCloudExportPipelineRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateCrossCloudExportPipelineRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateCrossCloudExportPipelineRunResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the export pipeline run in the source workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
         */
        @NameInMap("ExportPipelineRunId")
        public String exportPipelineRunId;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        public static CreateCrossCloudExportPipelineRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateCrossCloudExportPipelineRunResponseBodyData self = new CreateCrossCloudExportPipelineRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateCrossCloudExportPipelineRunResponseBodyData setExportPipelineRunId(String exportPipelineRunId) {
            this.exportPipelineRunId = exportPipelineRunId;
            return this;
        }
        public String getExportPipelineRunId() {
            return this.exportPipelineRunId;
        }

        public CreateCrossCloudExportPipelineRunResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

    }

}
