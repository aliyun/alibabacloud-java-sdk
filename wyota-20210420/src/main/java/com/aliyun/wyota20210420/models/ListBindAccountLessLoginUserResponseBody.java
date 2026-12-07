// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListBindAccountLessLoginUserResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. You can use this code along with the error message for troubleshooting when a call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of users with password-free logon.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListBindAccountLessLoginUserResponseBodyData> data;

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
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. Valid values: true: Successful. false: Failed.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListBindAccountLessLoginUserResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListBindAccountLessLoginUserResponseBody self = new ListBindAccountLessLoginUserResponseBody();
        return TeaModel.build(map, self);
    }

    public ListBindAccountLessLoginUserResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListBindAccountLessLoginUserResponseBody setData(java.util.List<ListBindAccountLessLoginUserResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListBindAccountLessLoginUserResponseBodyData> getData() {
        return this.data;
    }

    public ListBindAccountLessLoginUserResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListBindAccountLessLoginUserResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListBindAccountLessLoginUserResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListBindAccountLessLoginUserResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListBindAccountLessLoginUserResponseBodyDataClients extends TeaModel {
        /**
         * <p>The terminal type. Valid values: 1: Zero client. 2: Soft client.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ClientType")
        public Integer clientType;

        /**
         * <p>The serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>ODN49YQCPQYC****</p>
         */
        @NameInMap("SerialNumber")
        public String serialNumber;

        /**
         * <p>uuid</p>
         * 
         * <strong>example:</strong>
         * <p>04873D3898B51A7DF2455C1E1DC9****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static ListBindAccountLessLoginUserResponseBodyDataClients build(java.util.Map<String, ?> map) throws Exception {
            ListBindAccountLessLoginUserResponseBodyDataClients self = new ListBindAccountLessLoginUserResponseBodyDataClients();
            return TeaModel.build(map, self);
        }

        public ListBindAccountLessLoginUserResponseBodyDataClients setClientType(Integer clientType) {
            this.clientType = clientType;
            return this;
        }
        public Integer getClientType() {
            return this.clientType;
        }

        public ListBindAccountLessLoginUserResponseBodyDataClients setSerialNumber(String serialNumber) {
            this.serialNumber = serialNumber;
            return this;
        }
        public String getSerialNumber() {
            return this.serialNumber;
        }

        public ListBindAccountLessLoginUserResponseBodyDataClients setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

    public static class ListBindAccountLessLoginUserResponseBodyData extends TeaModel {
        /**
         * <p>The number of terminals with password-free logon.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("BindCount")
        public Integer bindCount;

        /**
         * <p>The list of terminals restricted for logon.</p>
         */
        @NameInMap("Clients")
        public java.util.List<ListBindAccountLessLoginUserResponseBodyDataClients> clients;

        /**
         * <p>The convenience account.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>Indicates whether the terminal is bound for password-free logon.</p>
         */
        @NameInMap("IsBindDevice")
        public Boolean isBindDevice;

        /**
         * <p>The user type. Valid values: SIMPLE, AD.</p>
         * 
         * <strong>example:</strong>
         * <p>SIMPLE</p>
         */
        @NameInMap("UserType")
        public String userType;

        public static ListBindAccountLessLoginUserResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListBindAccountLessLoginUserResponseBodyData self = new ListBindAccountLessLoginUserResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListBindAccountLessLoginUserResponseBodyData setBindCount(Integer bindCount) {
            this.bindCount = bindCount;
            return this;
        }
        public Integer getBindCount() {
            return this.bindCount;
        }

        public ListBindAccountLessLoginUserResponseBodyData setClients(java.util.List<ListBindAccountLessLoginUserResponseBodyDataClients> clients) {
            this.clients = clients;
            return this;
        }
        public java.util.List<ListBindAccountLessLoginUserResponseBodyDataClients> getClients() {
            return this.clients;
        }

        public ListBindAccountLessLoginUserResponseBodyData setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public ListBindAccountLessLoginUserResponseBodyData setIsBindDevice(Boolean isBindDevice) {
            this.isBindDevice = isBindDevice;
            return this;
        }
        public Boolean getIsBindDevice() {
            return this.isBindDevice;
        }

        public ListBindAccountLessLoginUserResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
