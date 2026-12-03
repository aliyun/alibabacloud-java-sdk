// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryDataAnalysisGraphResponseBody extends TeaModel {
    /**
     * <p>The payload of the graph query result. A full graph query returns an object that contains the ok and data fields. The data field contains the nodes (node list) and edges (edge list) fields. An incremental operation returns the result of the corresponding operation. For example, the datasources operation returns a pagination structure that includes the records, total, size, and page fields, and the domains operation returns a domains list.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ok&quot;:true,&quot;data&quot;:{&quot;nodes&quot;:[],&quot;edges&quot;:[]}}</p>
     */
    @NameInMap("data")
    public Object data;

    /**
     * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is not returned if the call is successful. If the call fails, a readable error description is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>Indicates whether the call is successful. A value of true indicates success, and a value of false indicates failure. If the call fails, use the errorCode and errorMsg fields to identify the cause.</p>
     */
    @NameInMap("isSuccess")
    public Boolean isSuccess;

    /**
     * <p>Indicates whether the graph query is successful. A value of true indicates that the upstream graph service returned a successful result.</p>
     */
    @NameInMap("ok")
    public Boolean ok;

    /**
     * <p>The request ID. This ID uniquely identifies the request and can be used for troubleshooting and log association.</p>
     * 
     * <strong>example:</strong>
     * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static QueryDataAnalysisGraphResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryDataAnalysisGraphResponseBody self = new QueryDataAnalysisGraphResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryDataAnalysisGraphResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public QueryDataAnalysisGraphResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public QueryDataAnalysisGraphResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public QueryDataAnalysisGraphResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public QueryDataAnalysisGraphResponseBody setIsSuccess(Boolean isSuccess) {
        this.isSuccess = isSuccess;
        return this;
    }
    public Boolean getIsSuccess() {
        return this.isSuccess;
    }

    public QueryDataAnalysisGraphResponseBody setOk(Boolean ok) {
        this.ok = ok;
        return this;
    }
    public Boolean getOk() {
        return this.ok;
    }

    public QueryDataAnalysisGraphResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
