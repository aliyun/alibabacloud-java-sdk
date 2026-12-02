// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class GetCardSmsDetailsResponseBody extends TeaModel {
    /**
     * <p>The details about the access denial. This field is returned only when a RAM permission verification fails.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The card SMS sending result.</p>
     */
    @NameInMap("CardSendDetailDTO")
    public GetCardSmsDetailsResponseBodyCardSendDetailDTO cardSendDetailDTO;

    /**
     * <p>The request status code.</p>
     * <ul>
     * <li>OK indicates that the request was successful.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">API error codes</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Indicates whether the call was successful. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The call was successful.</p>
     * </li>
     * <li><p><strong>false</strong>: The call failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetCardSmsDetailsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCardSmsDetailsResponseBody self = new GetCardSmsDetailsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCardSmsDetailsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetCardSmsDetailsResponseBody setCardSendDetailDTO(GetCardSmsDetailsResponseBodyCardSendDetailDTO cardSendDetailDTO) {
        this.cardSendDetailDTO = cardSendDetailDTO;
        return this;
    }
    public GetCardSmsDetailsResponseBodyCardSendDetailDTO getCardSendDetailDTO() {
        return this.cardSendDetailDTO;
    }

    public GetCardSmsDetailsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCardSmsDetailsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCardSmsDetailsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCardSmsDetailsResponseBodyCardSendDetailDTORecords extends TeaModel {
        /**
         * <p>The sending error code.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("ErrCode")
        public String errCode;

        /**
         * <p>The outId passed by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        @NameInMap("OutId")
        public String outId;

        /**
         * <p>The phone number that received the SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>156****9080</p>
         */
        @NameInMap("PhoneNumber")
        public String phoneNumber;

        /**
         * <p>The time when the message was received. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-09-27 11:26:35</p>
         */
        @NameInMap("ReceiveDate")
        public String receiveDate;

        /**
         * <p>The type of the received SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS</p>
         */
        @NameInMap("ReceiveType")
        public String receiveType;

        /**
         * <p>The rendering time. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-09-27 12:13:39</p>
         */
        @NameInMap("RenderDate")
        public String renderDate;

        /**
         * <p>The rendering status. Valid values:</p>
         * <ul>
         * <li>0: not rendered.</li>
         * <li>1: rendered.</li>
         * <li>3: not rendered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RenderStatus")
        public Long renderStatus;

        /**
         * <p>The time when the SMS message was sent. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-09-27 11:26:32</p>
         */
        @NameInMap("SendDate")
        public String sendDate;

        /**
         * <p>The sending status. Valid values:</p>
         * <ul>
         * <li>1: Sending.</li>
         * <li>2: Failed.</li>
         * <li>3: Sent.</li>
         * <li>4: Addressing failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("SendStatus")
        public Long sendStatus;

        /**
         * <p>The SMS content. This field has a value only for text SMS messages.</p>
         * 
         * <strong>example:</strong>
         * <p>You have received an SMS message</p>
         */
        @NameInMap("SmsContent")
        public String smsContent;

        /**
         * <p>The template code.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS_6***</p>
         */
        @NameInMap("TemplateCode")
        public String templateCode;

        public static GetCardSmsDetailsResponseBodyCardSendDetailDTORecords build(java.util.Map<String, ?> map) throws Exception {
            GetCardSmsDetailsResponseBodyCardSendDetailDTORecords self = new GetCardSmsDetailsResponseBodyCardSendDetailDTORecords();
            return TeaModel.build(map, self);
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setErrCode(String errCode) {
            this.errCode = errCode;
            return this;
        }
        public String getErrCode() {
            return this.errCode;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setOutId(String outId) {
            this.outId = outId;
            return this;
        }
        public String getOutId() {
            return this.outId;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setReceiveDate(String receiveDate) {
            this.receiveDate = receiveDate;
            return this;
        }
        public String getReceiveDate() {
            return this.receiveDate;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setReceiveType(String receiveType) {
            this.receiveType = receiveType;
            return this;
        }
        public String getReceiveType() {
            return this.receiveType;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setRenderDate(String renderDate) {
            this.renderDate = renderDate;
            return this;
        }
        public String getRenderDate() {
            return this.renderDate;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setRenderStatus(Long renderStatus) {
            this.renderStatus = renderStatus;
            return this;
        }
        public Long getRenderStatus() {
            return this.renderStatus;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setSendDate(String sendDate) {
            this.sendDate = sendDate;
            return this;
        }
        public String getSendDate() {
            return this.sendDate;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setSendStatus(Long sendStatus) {
            this.sendStatus = sendStatus;
            return this;
        }
        public Long getSendStatus() {
            return this.sendStatus;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setSmsContent(String smsContent) {
            this.smsContent = smsContent;
            return this;
        }
        public String getSmsContent() {
            return this.smsContent;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTORecords setTemplateCode(String templateCode) {
            this.templateCode = templateCode;
            return this;
        }
        public String getTemplateCode() {
            return this.templateCode;
        }

    }

    public static class GetCardSmsDetailsResponseBodyCardSendDetailDTO extends TeaModel {
        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Long currentPage;

        /**
         * <p>The number of records per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The list of card SMS sending records.</p>
         */
        @NameInMap("Records")
        public java.util.List<GetCardSmsDetailsResponseBodyCardSendDetailDTORecords> records;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static GetCardSmsDetailsResponseBodyCardSendDetailDTO build(java.util.Map<String, ?> map) throws Exception {
            GetCardSmsDetailsResponseBodyCardSendDetailDTO self = new GetCardSmsDetailsResponseBodyCardSendDetailDTO();
            return TeaModel.build(map, self);
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTO setCurrentPage(Long currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Long getCurrentPage() {
            return this.currentPage;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTO setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTO setRecords(java.util.List<GetCardSmsDetailsResponseBodyCardSendDetailDTORecords> records) {
            this.records = records;
            return this;
        }
        public java.util.List<GetCardSmsDetailsResponseBodyCardSendDetailDTORecords> getRecords() {
            return this.records;
        }

        public GetCardSmsDetailsResponseBodyCardSendDetailDTO setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
