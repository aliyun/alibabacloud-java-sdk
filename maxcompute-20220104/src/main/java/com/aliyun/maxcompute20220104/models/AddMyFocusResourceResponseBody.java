// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class AddMyFocusResourceResponseBody extends TeaModel {
    /**
     * <p>The focused resource that is successfully added. The response returns the resource type, name, and extended information from the request.</p>
     */
    @NameInMap("data")
    public AddMyFocusResourceResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>resType cannot be empty</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code corresponding to the error response. The example shows the status code for a request parameter validation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID of the current call. You can use this ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static AddMyFocusResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddMyFocusResourceResponseBody self = new AddMyFocusResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public AddMyFocusResourceResponseBody setData(AddMyFocusResourceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public AddMyFocusResourceResponseBodyData getData() {
        return this.data;
    }

    public AddMyFocusResourceResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public AddMyFocusResourceResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public AddMyFocusResourceResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public AddMyFocusResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class AddMyFocusResourceResponseBodyData extends TeaModel {
        /**
         * <p>The optional extended information saved with the focus entry. The console saves the region where the resource is located as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("resExt")
        public String resExt;

        /**
         * <p>The name of the resource to focus on. Use the project name for projects and the quota name for quotas.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("resName")
        public String resName;

        /**
         * <p>The type of the resource to focus on. Use PROJECT for projects.</p>
         * 
         * <strong>example:</strong>
         * <p>PROJECT</p>
         */
        @NameInMap("resType")
        public String resType;

        public static AddMyFocusResourceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            AddMyFocusResourceResponseBodyData self = new AddMyFocusResourceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public AddMyFocusResourceResponseBodyData setResExt(String resExt) {
            this.resExt = resExt;
            return this;
        }
        public String getResExt() {
            return this.resExt;
        }

        public AddMyFocusResourceResponseBodyData setResName(String resName) {
            this.resName = resName;
            return this;
        }
        public String getResName() {
            return this.resName;
        }

        public AddMyFocusResourceResponseBodyData setResType(String resType) {
            this.resType = resType;
            return this;
        }
        public String getResType() {
            return this.resType;
        }

    }

}
