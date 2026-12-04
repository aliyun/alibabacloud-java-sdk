// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMyFocusResourceResponseBody extends TeaModel {
    /**
     * <p>The list of resources that match the filter conditions. If no resources match the conditions, an empty list is returned.</p>
     */
    @NameInMap("data")
    public java.util.List<ListMyFocusResourceResponseBodyData> data;

    /**
     * <p>The error code returned when the call fails. The example indicates an internal server error.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERNAL_SERVER_ERROR</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails. The example indicates a database operation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>Database operation failed</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the error response. The example indicates that the server encountered an unexpected exception.</p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID of the current call, which can be used to query request logs and troubleshoot exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListMyFocusResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMyFocusResourceResponseBody self = new ListMyFocusResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMyFocusResourceResponseBody setData(java.util.List<ListMyFocusResourceResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListMyFocusResourceResponseBodyData> getData() {
        return this.data;
    }

    public ListMyFocusResourceResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListMyFocusResourceResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListMyFocusResourceResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListMyFocusResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListMyFocusResourceResponseBodyData extends TeaModel {
        /**
         * <p>The extended information saved in the watchlist entry. The console saves the region of the resource as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("resExt")
        public String resExt;

        /**
         * <p>The project name or quota name of the watchlist entry.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("resName")
        public String resName;

        /**
         * <p>The resource type of the watchlist entry. The value is PROJECT for projects.</p>
         * 
         * <strong>example:</strong>
         * <p>PROJECT</p>
         */
        @NameInMap("resType")
        public String resType;

        public static ListMyFocusResourceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListMyFocusResourceResponseBodyData self = new ListMyFocusResourceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListMyFocusResourceResponseBodyData setResExt(String resExt) {
            this.resExt = resExt;
            return this;
        }
        public String getResExt() {
            return this.resExt;
        }

        public ListMyFocusResourceResponseBodyData setResName(String resName) {
            this.resName = resName;
            return this;
        }
        public String getResName() {
            return this.resName;
        }

        public ListMyFocusResourceResponseBodyData setResType(String resType) {
            this.resType = resType;
            return this;
        }
        public String getResType() {
            return this.resType;
        }

    }

}
