// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ListEngineVersionMetadataResponseBody extends TeaModel {
    /**
     * <ul>
     * <li>If success is true, the overall information about the DPI engine versions supported by the system is returned.</li>
     * <li>If success is false, a null value is returned.</li>
     * </ul>
     */
    @NameInMap("data")
    public EngineVersionMetadataIndex data;

    /**
     * <p>The business error code. If success is false, the business error code is returned. If success is true, a null value is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The business error message. If success is false, the business error message is returned. If success is true, a null value is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The fixed value 200.</p>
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
     * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the business request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListEngineVersionMetadataResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEngineVersionMetadataResponseBody self = new ListEngineVersionMetadataResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEngineVersionMetadataResponseBody setData(EngineVersionMetadataIndex data) {
        this.data = data;
        return this;
    }
    public EngineVersionMetadataIndex getData() {
        return this.data;
    }

    public ListEngineVersionMetadataResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListEngineVersionMetadataResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListEngineVersionMetadataResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListEngineVersionMetadataResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEngineVersionMetadataResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
