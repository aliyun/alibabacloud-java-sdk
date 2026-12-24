// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CreateUserInvitationCodeResponseBody extends TeaModel {
    /**
     * <p>The business error code. This field may be empty upon success. Upon failure, a value such as PARAM_ERROR indicates that the parameter value is invalid.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The array of created management invitation code records. Each user corresponds to one record. An array is returned even for single-user creation.</p>
     */
    @NameInMap("Data")
    public java.util.List<CreateUserInvitationCodeResponseBodyData> data;

    /**
     * <p>The HTTP status code of the backend business response. A value of 200 indicates success. A value of 400 indicates parameter or business validation failure. A value of 500 indicates a system error.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The business error message. This field may be empty upon success. Upon failure, it describes the cause of the error.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID, used to locate call logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the business processing is successful. A value of true indicates success. A value of false indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateUserInvitationCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateUserInvitationCodeResponseBody self = new CreateUserInvitationCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateUserInvitationCodeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateUserInvitationCodeResponseBody setData(java.util.List<CreateUserInvitationCodeResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<CreateUserInvitationCodeResponseBodyData> getData() {
        return this.data;
    }

    public CreateUserInvitationCodeResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateUserInvitationCodeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateUserInvitationCodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateUserInvitationCodeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateUserInvitationCodeResponseBodyData extends TeaModel {
        /**
         * <p>The enterprise AD domain name. This field is empty for convenience accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>corp.example.com</p>
         */
        @NameInMap("AdDomain")
        public String adDomain;

        /**
         * <p>The binding time when the terminal uses the code to complete management, in ISO 8601 format, UTC time zone, accurate to milliseconds. This field is empty for newly created codes because no terminal is bound yet.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("BindTime")
        public String bindTime;

        /**
         * <p>The user logon identifier (EndUserId) corresponding to the management code.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The expiration time of the management code calculated by the server, in ISO 8601 format, UTC time zone, accurate to milliseconds. This field is empty when the code is permanently valid. To check whether the code has expired, use the Expired field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>Indicates whether the code has expired as calculated by the server. A value of true indicates that the validity period has expired. A value of false indicates that the code has not expired or is permanently valid. This field is independent of the usage status in the Status field.</p>
         */
        @NameInMap("Expired")
        public Boolean expired;

        /**
         * <p>The creation time of the management code, generated by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T08:00:00.000+00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The generated eight-digit terminal management invitation code. It is processed as a string and leading zeros are preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>01234567</p>
         */
        @NameInMap("InvitationCode")
        public String invitationCode;

        /**
         * <p>The client type of the bound terminal. This field is empty for newly created codes because no terminal is bound yet.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("Platform")
        public String platform;

        /**
         * <p>The usage status of the management code. Valid values: ACTIVE (unused) and USED (used). The creation response returns ACTIVE. Expiration does not change the usage status. Use the Expired field to check for expiration.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the terminal group specified by the management code.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-example</p>
         */
        @NameInMap("TerminalGroupId")
        public String terminalGroupId;

        /**
         * <p>The display name of the terminal group. This creation operation does not populate this display field, and it may be empty in the creation response.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("TerminalGroupName")
        public String terminalGroupName;

        /**
         * <p>The display name of the user. This creation operation does not populate this display field, and it may be empty in the creation response.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("UserName")
        public String userName;

        /**
         * <p>The account type. Valid values: SIMPLE (convenience account) and AD (enterprise AD domain account).</p>
         * 
         * <strong>example:</strong>
         * <p>AD</p>
         */
        @NameInMap("UserType")
        public String userType;

        /**
         * <p>The UUID of the terminal that uses the code to complete management. This field is empty for newly created codes because no terminal is bound yet.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The validity period of the management code, in minutes. The value is the same as the request value. A value of -1 indicates that the code is permanently valid.</p>
         * 
         * <strong>example:</strong>
         * <p>1440</p>
         */
        @NameInMap("ValidityMinutes")
        public Integer validityMinutes;

        public static CreateUserInvitationCodeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateUserInvitationCodeResponseBodyData self = new CreateUserInvitationCodeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateUserInvitationCodeResponseBodyData setAdDomain(String adDomain) {
            this.adDomain = adDomain;
            return this;
        }
        public String getAdDomain() {
            return this.adDomain;
        }

        public CreateUserInvitationCodeResponseBodyData setBindTime(String bindTime) {
            this.bindTime = bindTime;
            return this;
        }
        public String getBindTime() {
            return this.bindTime;
        }

        public CreateUserInvitationCodeResponseBodyData setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public CreateUserInvitationCodeResponseBodyData setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public CreateUserInvitationCodeResponseBodyData setExpired(Boolean expired) {
            this.expired = expired;
            return this;
        }
        public Boolean getExpired() {
            return this.expired;
        }

        public CreateUserInvitationCodeResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public CreateUserInvitationCodeResponseBodyData setInvitationCode(String invitationCode) {
            this.invitationCode = invitationCode;
            return this;
        }
        public String getInvitationCode() {
            return this.invitationCode;
        }

        public CreateUserInvitationCodeResponseBodyData setPlatform(String platform) {
            this.platform = platform;
            return this;
        }
        public String getPlatform() {
            return this.platform;
        }

        public CreateUserInvitationCodeResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateUserInvitationCodeResponseBodyData setTerminalGroupId(String terminalGroupId) {
            this.terminalGroupId = terminalGroupId;
            return this;
        }
        public String getTerminalGroupId() {
            return this.terminalGroupId;
        }

        public CreateUserInvitationCodeResponseBodyData setTerminalGroupName(String terminalGroupName) {
            this.terminalGroupName = terminalGroupName;
            return this;
        }
        public String getTerminalGroupName() {
            return this.terminalGroupName;
        }

        public CreateUserInvitationCodeResponseBodyData setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

        public CreateUserInvitationCodeResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

        public CreateUserInvitationCodeResponseBodyData setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public CreateUserInvitationCodeResponseBodyData setValidityMinutes(Integer validityMinutes) {
            this.validityMinutes = validityMinutes;
            return this;
        }
        public Integer getValidityMinutes() {
            return this.validityMinutes;
        }

    }

}
