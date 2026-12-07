// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetLogviewTableDownloadUrlResponseBody extends TeaModel {
    /**
     * <p>The temporary signed URL used to download the LogView table data of the job instance.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://download.example.com/logview/table.csv">https://download.example.com/logview/table.csv</a></p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The error code. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can use this ID for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetLogviewTableDownloadUrlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLogviewTableDownloadUrlResponseBody self = new GetLogviewTableDownloadUrlResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLogviewTableDownloadUrlResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public GetLogviewTableDownloadUrlResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetLogviewTableDownloadUrlResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetLogviewTableDownloadUrlResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetLogviewTableDownloadUrlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
