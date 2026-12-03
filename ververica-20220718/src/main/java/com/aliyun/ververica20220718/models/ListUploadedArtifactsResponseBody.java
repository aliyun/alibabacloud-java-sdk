// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ListUploadedArtifactsResponseBody extends TeaModel {
    /**
     * <p>The list of uploaded artifacts.</p>
     */
    @NameInMap("data")
    public java.util.List<ListUploadedArtifactsResponseBodyData> data;

    /**
     * <p>The error code. This parameter is not empty when the success parameter is false, and is empty when the success parameter is true.</p>
     * 
     * <strong>example:</strong>
     * <p>990301</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is not empty when the success parameter is false, and is empty when the success parameter is true.</p>
     * 
     * <strong>example:</strong>
     * <p>The file does not exist</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The business status code, which is always 200. The success parameter indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListUploadedArtifactsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUploadedArtifactsResponseBody self = new ListUploadedArtifactsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUploadedArtifactsResponseBody setData(java.util.List<ListUploadedArtifactsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListUploadedArtifactsResponseBodyData> getData() {
        return this.data;
    }

    public ListUploadedArtifactsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListUploadedArtifactsResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListUploadedArtifactsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListUploadedArtifactsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUploadedArtifactsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListUploadedArtifactsResponseBodyData extends TeaModel {
        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1631608800000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The file name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-artifact.jar</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The remark.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom JAR package for real-time statistics jobs</p>
         */
        @NameInMap("remark")
        public String remark;

        /**
         * <p>The URI of the artifact in the storage system.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://flink-fullymanaged-ws-123/artifacts/namespaces/test-default/2026-11-30T02-00-00Z/my-artifact.jar</p>
         */
        @NameInMap("uri")
        public String uri;

        public static ListUploadedArtifactsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListUploadedArtifactsResponseBodyData self = new ListUploadedArtifactsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListUploadedArtifactsResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListUploadedArtifactsResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListUploadedArtifactsResponseBodyData setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public ListUploadedArtifactsResponseBodyData setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
        }

    }

}
