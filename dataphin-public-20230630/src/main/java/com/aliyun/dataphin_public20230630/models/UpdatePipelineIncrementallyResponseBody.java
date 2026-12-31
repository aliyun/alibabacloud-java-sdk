// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdatePipelineIncrementallyResponseBody extends TeaModel {
    /**
     * <p>The backend response code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The pipeline update result.</p>
     */
    @NameInMap("Data")
    public UpdatePipelineIncrementallyResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid parameter</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>82E78D6B-AA8F-1FEF-8AA3-5C9DA2A79140</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdatePipelineIncrementallyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdatePipelineIncrementallyResponseBody self = new UpdatePipelineIncrementallyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdatePipelineIncrementallyResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdatePipelineIncrementallyResponseBody setData(UpdatePipelineIncrementallyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdatePipelineIncrementallyResponseBodyData getData() {
        return this.data;
    }

    public UpdatePipelineIncrementallyResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdatePipelineIncrementallyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdatePipelineIncrementallyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdatePipelineIncrementallyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdatePipelineIncrementallyResponseBodyData extends TeaModel {
        /**
         * <p>The server host information that processes the current request. This parameter may not be returned when you only move the directory.</p>
         * 
         * <strong>example:</strong>
         * <p>worker-01 (192.0.2.10)</p>
         */
        @NameInMap("HostMachine")
        public String hostMachine;

        /**
         * <p>The scheduling node ID corresponding to the task.</p>
         * 
         * <strong>example:</strong>
         * <p>n_12345</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The pipeline ID of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("PipelineId")
        public Long pipelineId;

        /**
         * <p>The ID of the submission record to be published. This parameter is returned when a dual-environment project is successfully submitted and the submission details are obtained. This parameter is not returned when you only save the draft, only move the directory, or submit a BASIC project.</p>
         * 
         * <strong>example:</strong>
         * <p>34567</p>
         */
        @NameInMap("SubmitId")
        public Long submitId;

        /**
         * <p>The version number in the submission details, which is of the string type. This parameter is not returned when you only save the draft, only move the directory, or submit a BASIC project. If you need an integer version number for comparison, you can call ListPipelineVersions to obtain it.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Version")
        public String version;

        public static UpdatePipelineIncrementallyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyResponseBodyData self = new UpdatePipelineIncrementallyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyResponseBodyData setHostMachine(String hostMachine) {
            this.hostMachine = hostMachine;
            return this;
        }
        public String getHostMachine() {
            return this.hostMachine;
        }

        public UpdatePipelineIncrementallyResponseBodyData setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public UpdatePipelineIncrementallyResponseBodyData setPipelineId(Long pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }
        public Long getPipelineId() {
            return this.pipelineId;
        }

        public UpdatePipelineIncrementallyResponseBodyData setSubmitId(Long submitId) {
            this.submitId = submitId;
            return this;
        }
        public Long getSubmitId() {
            return this.submitId;
        }

        public UpdatePipelineIncrementallyResponseBodyData setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
