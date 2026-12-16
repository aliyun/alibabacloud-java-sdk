// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecCrossCloudImportPipelineRunResponseBody extends TeaModel {
    /**
     * <p>The business response.</p>
     */
    @NameInMap("Data")
    public ExecCrossCloudImportPipelineRunResponseBodyData data;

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

    public static ExecCrossCloudImportPipelineRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExecCrossCloudImportPipelineRunResponseBody self = new ExecCrossCloudImportPipelineRunResponseBody();
        return TeaModel.build(map, self);
    }

    public ExecCrossCloudImportPipelineRunResponseBody setData(ExecCrossCloudImportPipelineRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ExecCrossCloudImportPipelineRunResponseBodyData getData() {
        return this.data;
    }

    public ExecCrossCloudImportPipelineRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExecCrossCloudImportPipelineRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ExecCrossCloudImportPipelineRunResponseBodyData extends TeaModel {
        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        public static ExecCrossCloudImportPipelineRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ExecCrossCloudImportPipelineRunResponseBodyData self = new ExecCrossCloudImportPipelineRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ExecCrossCloudImportPipelineRunResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

    }

}
