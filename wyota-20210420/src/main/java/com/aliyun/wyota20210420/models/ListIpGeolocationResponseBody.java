// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListIpGeolocationResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. You can use this code along with the error message for troubleshooting when a call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The query result for the location of the public IP address of the terminal.</p>
     */
    @NameInMap("Data")
    public ListIpGeolocationResponseBodyData data;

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
     * <p>The request ID used to locate the call.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. Valid values: true: The call is successful. false: The call failed.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListIpGeolocationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIpGeolocationResponseBody self = new ListIpGeolocationResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIpGeolocationResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListIpGeolocationResponseBody setData(ListIpGeolocationResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListIpGeolocationResponseBodyData getData() {
        return this.data;
    }

    public ListIpGeolocationResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListIpGeolocationResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListIpGeolocationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIpGeolocationResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListIpGeolocationResponseBodyData extends TeaModel {
        /**
         * <p>The list of locations for the public IP addresses of terminals.</p>
         */
        @NameInMap("LocationLists")
        public java.util.List<String> locationLists;

        public static ListIpGeolocationResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListIpGeolocationResponseBodyData self = new ListIpGeolocationResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListIpGeolocationResponseBodyData setLocationLists(java.util.List<String> locationLists) {
            this.locationLists = locationLists;
            return this;
        }
        public java.util.List<String> getLocationLists() {
            return this.locationLists;
        }

    }

}
