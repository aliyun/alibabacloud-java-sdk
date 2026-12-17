// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerInvitationListResponseBody extends TeaModel {
    /**
     * <p>The details of the RAM permission denial.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The result code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of invitation records.</p>
     */
    @NameInMap("Data")
    public java.util.List<GetCustomerInvitationListResponseBodyData> data;

    /**
     * <p>The HTTP status code. This parameter is returned when permission verification fails.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>2103a30617045934095083027d88c5</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetCustomerInvitationListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerInvitationListResponseBody self = new GetCustomerInvitationListResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCustomerInvitationListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetCustomerInvitationListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCustomerInvitationListResponseBody setData(java.util.List<GetCustomerInvitationListResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetCustomerInvitationListResponseBodyData> getData() {
        return this.data;
    }

    public GetCustomerInvitationListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetCustomerInvitationListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCustomerInvitationListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCustomerInvitationListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCustomerInvitationListResponseBodyData extends TeaModel {
        /**
         * <p>The time when the invitation was canceled. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        @NameInMap("CancellationTime")
        public Long cancellationTime;

        /**
         * <p>The user who canceled the invitation. The value can be the logon name of the Alibaba Cloud account or the name of a RAM user.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("CancelledBy")
        public String cancelledBy;

        /**
         * <p>The transaction mode. Valid values:</p>
         * <ul>
         * <li>1: Domestic agency.</li>
         * <li>2: Domestic payment on behalf.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CustomerRebateType")
        public Integer customerRebateType;

        /**
         * <p>The invitation email address.</p>
         * 
         * <strong>example:</strong>
         * <p>test****@example.com</p>
         */
        @NameInMap("InvitationEmail")
        public String invitationEmail;

        /**
         * <p>The ID of the invitation record.</p>
         * 
         * <strong>example:</strong>
         * <p>20001</p>
         */
        @NameInMap("InvitationId")
        public Long invitationId;

        /**
         * <p>The invitation status. Valid values:</p>
         * <ul>
         * <li>0: Pending registration.</li>
         * <li>2: Registered.</li>
         * <li>5: Canceled.</li>
         * <li>9: Associated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        @NameInMap("InvitationStatus")
        public Integer invitationStatus;

        /**
         * <p>The nickname.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("Nickname")
        public String nickname;

        /**
         * <p>The ID of the registration record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("RecordId")
        public Long recordId;

        public static GetCustomerInvitationListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCustomerInvitationListResponseBodyData self = new GetCustomerInvitationListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCustomerInvitationListResponseBodyData setCancellationTime(Long cancellationTime) {
            this.cancellationTime = cancellationTime;
            return this;
        }
        public Long getCancellationTime() {
            return this.cancellationTime;
        }

        public GetCustomerInvitationListResponseBodyData setCancelledBy(String cancelledBy) {
            this.cancelledBy = cancelledBy;
            return this;
        }
        public String getCancelledBy() {
            return this.cancelledBy;
        }

        public GetCustomerInvitationListResponseBodyData setCustomerRebateType(Integer customerRebateType) {
            this.customerRebateType = customerRebateType;
            return this;
        }
        public Integer getCustomerRebateType() {
            return this.customerRebateType;
        }

        public GetCustomerInvitationListResponseBodyData setInvitationEmail(String invitationEmail) {
            this.invitationEmail = invitationEmail;
            return this;
        }
        public String getInvitationEmail() {
            return this.invitationEmail;
        }

        public GetCustomerInvitationListResponseBodyData setInvitationId(Long invitationId) {
            this.invitationId = invitationId;
            return this;
        }
        public Long getInvitationId() {
            return this.invitationId;
        }

        public GetCustomerInvitationListResponseBodyData setInvitationStatus(Integer invitationStatus) {
            this.invitationStatus = invitationStatus;
            return this;
        }
        public Integer getInvitationStatus() {
            return this.invitationStatus;
        }

        public GetCustomerInvitationListResponseBodyData setNickname(String nickname) {
            this.nickname = nickname;
            return this;
        }
        public String getNickname() {
            return this.nickname;
        }

        public GetCustomerInvitationListResponseBodyData setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

    }

}
