// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListUserBindInfosResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. If the call fails, you can use this code along with the error message for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of restricted logon client information for users.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListUserBindInfosResponseBodyData> data;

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
     * <p>Indicates whether the call was successful. Valid values:</p>
     * <ul>
     * <li>true: The call was successful.</li>
     * <li>false: The call failed.</li>
     * </ul>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListUserBindInfosResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUserBindInfosResponseBody self = new ListUserBindInfosResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUserBindInfosResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListUserBindInfosResponseBody setData(java.util.List<ListUserBindInfosResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListUserBindInfosResponseBodyData> getData() {
        return this.data;
    }

    public ListUserBindInfosResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListUserBindInfosResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListUserBindInfosResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUserBindInfosResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListUserBindInfosResponseBodyDataClients extends TeaModel {
        /**
         * <p>The client type. Valid values:</p>
         * <ul>
         * <li>1: Zero client.</li>
         * <li>2: Software client.</li>
         * </ul>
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

        public static ListUserBindInfosResponseBodyDataClients build(java.util.Map<String, ?> map) throws Exception {
            ListUserBindInfosResponseBodyDataClients self = new ListUserBindInfosResponseBodyDataClients();
            return TeaModel.build(map, self);
        }

        public ListUserBindInfosResponseBodyDataClients setClientType(Integer clientType) {
            this.clientType = clientType;
            return this;
        }
        public Integer getClientType() {
            return this.clientType;
        }

        public ListUserBindInfosResponseBodyDataClients setSerialNumber(String serialNumber) {
            this.serialNumber = serialNumber;
            return this;
        }
        public String getSerialNumber() {
            return this.serialNumber;
        }

        public ListUserBindInfosResponseBodyDataClients setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

    public static class ListUserBindInfosResponseBodyData extends TeaModel {
        /**
         * <p>The Active Directory (AD) domain.</p>
         * 
         * <strong>example:</strong>
         * <p>ad.example.com</p>
         */
        @NameInMap("AdDomain")
        public String adDomain;

        /**
         * <p>The number of restricted logon clients.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("BindCount")
        public Integer bindCount;

        /**
         * <p>The list of restricted logon clients.</p>
         */
        @NameInMap("Clients")
        public java.util.List<ListUserBindInfosResponseBodyDataClients> clients;

        /**
         * <p>directoryId</p>
         * 
         * <strong>example:</strong>
         * <p>d-83k2example</p>
         */
        @NameInMap("DirectoryId")
        public String directoryId;

        /**
         * <p>The convenience account.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The user type. Valid values: SIMPLE and AD.</p>
         * 
         * <strong>example:</strong>
         * <p>SIMPLE</p>
         */
        @NameInMap("UserType")
        public String userType;

        public static ListUserBindInfosResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListUserBindInfosResponseBodyData self = new ListUserBindInfosResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListUserBindInfosResponseBodyData setAdDomain(String adDomain) {
            this.adDomain = adDomain;
            return this;
        }
        public String getAdDomain() {
            return this.adDomain;
        }

        public ListUserBindInfosResponseBodyData setBindCount(Integer bindCount) {
            this.bindCount = bindCount;
            return this;
        }
        public Integer getBindCount() {
            return this.bindCount;
        }

        public ListUserBindInfosResponseBodyData setClients(java.util.List<ListUserBindInfosResponseBodyDataClients> clients) {
            this.clients = clients;
            return this;
        }
        public java.util.List<ListUserBindInfosResponseBodyDataClients> getClients() {
            return this.clients;
        }

        public ListUserBindInfosResponseBodyData setDirectoryId(String directoryId) {
            this.directoryId = directoryId;
            return this;
        }
        public String getDirectoryId() {
            return this.directoryId;
        }

        public ListUserBindInfosResponseBodyData setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public ListUserBindInfosResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
