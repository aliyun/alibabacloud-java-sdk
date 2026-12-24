// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListUserInvitationCodesResponseBody extends TeaModel {
    /**
     * <p>The business error code. This field can be empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The current page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The matched invitation code records on the current page, returned in descending order of record ID.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListUserInvitationCodesResponseBodyData> data;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>A reserved field in the paginated response. This value is not set in this operation. Use Status, Expired, and Uuid to determine the invitation code status.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("IsVip")
    public Integer isVip;

    /**
     * <p>The business error message. This field can be empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Parameter error</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to locate call logs.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the query is successful. true indicates success. false indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of records that meet the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListUserInvitationCodesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUserInvitationCodesResponseBody self = new ListUserInvitationCodesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUserInvitationCodesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListUserInvitationCodesResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListUserInvitationCodesResponseBody setData(java.util.List<ListUserInvitationCodesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListUserInvitationCodesResponseBodyData> getData() {
        return this.data;
    }

    public ListUserInvitationCodesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListUserInvitationCodesResponseBody setIsVip(Integer isVip) {
        this.isVip = isVip;
        return this;
    }
    public Integer getIsVip() {
        return this.isVip;
    }

    public ListUserInvitationCodesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListUserInvitationCodesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUserInvitationCodesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListUserInvitationCodesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListUserInvitationCodesResponseBodyData extends TeaModel {
        /**
         * <p>The enterprise AD domain name. This field is empty for convenience accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>corp.example.com</p>
         */
        @NameInMap("AdDomain")
        public String adDomain;

        /**
         * <p>The time when the binding of the code is completed, including the time zone offset. This field is empty if the binding is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T08:05:00.000+00:00</p>
         */
        @NameInMap("BindTime")
        public String bindTime;

        /**
         * <p>The user logon name corresponding to the code.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The expiration time of the invitation code, including the time zone offset. This field is empty if the code is permanently valid.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-16T08:00:00.000+00:00</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The expiration flag determined by the server. true indicates that the code has expired. false indicates that the code has not expired or is permanently valid. To determine the binding result, you must also read Status.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Expired")
        public Boolean expired;

        /**
         * <p>The creation time of the invitation code, including the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T08:00:00.000+00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The user-specific eight-digit management invitation code, which may contain leading zeros.</p>
         * 
         * <strong>example:</strong>
         * <p>01234567</p>
         */
        @NameInMap("InvitationCode")
        public String invitationCode;

        /**
         * <p>The client platform of the terminal. This field can be empty if platform information is not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>Windows</p>
         */
        @NameInMap("Platform")
        public String platform;

        /**
         * <p>The usage status of the invitation code. USED indicates that the binding is completed. ACTIVE indicates that the binding is not completed. If the status is ACTIVE and Uuid has a value, it indicates that the device has occupied the code.</p>
         * 
         * <strong>example:</strong>
         * <p>USED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the terminal group corresponding to the code.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-example</p>
         */
        @NameInMap("TerminalGroupId")
        public String terminalGroupId;

        /**
         * <p>The name of the terminal group. This field can be empty if group information is not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D terminal</p>
         */
        @NameInMap("TerminalGroupName")
        public String terminalGroupName;

        /**
         * <p>The display name of the user. If the user has a different nickname, both the logon name and the nickname are returned. This field can be empty if user details are not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001 (Xiaoyun)</p>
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
         * <p>The UUID of the terminal that occupies or has redeemed the code. An empty value indicates that no device currently occupies the code. If a value is present, check Status to determine whether the binding is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000002</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The validity period of the invitation code, in minutes. A value of -1 indicates that the code is permanently valid.</p>
         * 
         * <strong>example:</strong>
         * <p>1440</p>
         */
        @NameInMap("ValidityMinutes")
        public Integer validityMinutes;

        public static ListUserInvitationCodesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListUserInvitationCodesResponseBodyData self = new ListUserInvitationCodesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListUserInvitationCodesResponseBodyData setAdDomain(String adDomain) {
            this.adDomain = adDomain;
            return this;
        }
        public String getAdDomain() {
            return this.adDomain;
        }

        public ListUserInvitationCodesResponseBodyData setBindTime(String bindTime) {
            this.bindTime = bindTime;
            return this;
        }
        public String getBindTime() {
            return this.bindTime;
        }

        public ListUserInvitationCodesResponseBodyData setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public ListUserInvitationCodesResponseBodyData setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public ListUserInvitationCodesResponseBodyData setExpired(Boolean expired) {
            this.expired = expired;
            return this;
        }
        public Boolean getExpired() {
            return this.expired;
        }

        public ListUserInvitationCodesResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListUserInvitationCodesResponseBodyData setInvitationCode(String invitationCode) {
            this.invitationCode = invitationCode;
            return this;
        }
        public String getInvitationCode() {
            return this.invitationCode;
        }

        public ListUserInvitationCodesResponseBodyData setPlatform(String platform) {
            this.platform = platform;
            return this;
        }
        public String getPlatform() {
            return this.platform;
        }

        public ListUserInvitationCodesResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListUserInvitationCodesResponseBodyData setTerminalGroupId(String terminalGroupId) {
            this.terminalGroupId = terminalGroupId;
            return this;
        }
        public String getTerminalGroupId() {
            return this.terminalGroupId;
        }

        public ListUserInvitationCodesResponseBodyData setTerminalGroupName(String terminalGroupName) {
            this.terminalGroupName = terminalGroupName;
            return this;
        }
        public String getTerminalGroupName() {
            return this.terminalGroupName;
        }

        public ListUserInvitationCodesResponseBodyData setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

        public ListUserInvitationCodesResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

        public ListUserInvitationCodesResponseBodyData setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public ListUserInvitationCodesResponseBodyData setValidityMinutes(Integer validityMinutes) {
            this.validityMinutes = validityMinutes;
            return this;
        }
        public Integer getValidityMinutes() {
            return this.validityMinutes;
        }

    }

}
