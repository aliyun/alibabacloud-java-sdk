// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DownloadBindDevicesTemplateResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. If the call fails, you can use this code along with the error message for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The template download result.</p>
     */
    @NameInMap("Data")
    public DownloadBindDevicesTemplateResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>parameter error</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID, which is used to trace the call.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. true indicates success, and false indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DownloadBindDevicesTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DownloadBindDevicesTemplateResponseBody self = new DownloadBindDevicesTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public DownloadBindDevicesTemplateResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DownloadBindDevicesTemplateResponseBody setData(DownloadBindDevicesTemplateResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DownloadBindDevicesTemplateResponseBodyData getData() {
        return this.data;
    }

    public DownloadBindDevicesTemplateResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DownloadBindDevicesTemplateResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DownloadBindDevicesTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DownloadBindDevicesTemplateResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DownloadBindDevicesTemplateResponseBodyData extends TeaModel {
        /**
         * <p>The download URL of the template for batch importing restricted logon devices.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://download.example.com/device-import-template.xlsx">https://download.example.com/device-import-template.xlsx</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        public static DownloadBindDevicesTemplateResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DownloadBindDevicesTemplateResponseBodyData self = new DownloadBindDevicesTemplateResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DownloadBindDevicesTemplateResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

    }

}
