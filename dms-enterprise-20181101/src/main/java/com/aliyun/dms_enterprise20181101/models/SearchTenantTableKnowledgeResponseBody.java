// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SearchTenantTableKnowledgeResponseBody extends TeaModel {
    /**
     * <p>The list of table knowledge.</p>
     */
    @NameInMap("Data")
    public java.util.List<TableKnowledgeVO> data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SearchTenantTableKnowledgeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SearchTenantTableKnowledgeResponseBody self = new SearchTenantTableKnowledgeResponseBody();
        return TeaModel.build(map, self);
    }

    public SearchTenantTableKnowledgeResponseBody setData(java.util.List<TableKnowledgeVO> data) {
        this.data = data;
        return this;
    }
    public java.util.List<TableKnowledgeVO> getData() {
        return this.data;
    }

    public SearchTenantTableKnowledgeResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public SearchTenantTableKnowledgeResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public SearchTenantTableKnowledgeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SearchTenantTableKnowledgeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
