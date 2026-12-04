// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSSendRecordsResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial. This field is returned only when RAM authentication fails.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;PageNo&quot;: 1,
     *     &quot;PageSize&quot;: 20,
     *     &quot;Total&quot;: 6,
     *     &quot;List&quot;: [
     *       {
     *         &quot;SendTime&quot;: &quot;2026-11-25 13:25:00&quot;,
     *         &quot;SendStatus&quot;: &quot;SEND_FAILED&quot;,
     *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355424&quot;,
     *         &quot;RcsSize&quot;: 2,
     *         &quot;RcsTemplateFormat&quot;: &quot;PLAIN_TEXT&quot;,
     *         &quot;SignName&quot;: &quot;[Alibaba Cloud Communications]&quot;,
     *         &quot;ErrCode&quot;: &quot;MK:0005&quot;,
     *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_013&quot;,
     *         &quot;FallbackStatus&quot;: &quot;IN_PROGRESS&quot;,
     *         &quot;ReportTime&quot;: &quot;2026-11-25 13:25:20&quot;,
     *         &quot;ReadStatus&quot;: &quot;UNKNOWN&quot;,
     *         &quot;Content&quot;: &quot;5G message test-M-failed-falling back to digital SMS&quot;,
     *         &quot;SendType&quot;: &quot;REPLY&quot;,
     *         &quot;PhoneNumber&quot;: &quot;13612345678&quot;,
     *         &quot;OutId&quot;: &quot;TEST_RCS_M_20261125&quot;,
     *         &quot;FallbackType&quot;: &quot;DIGITAL_SMS&quot;,
     *         &quot;BizId&quot;: 811720287291026913,
     *         &quot;FallbackBizId&quot;: &quot;20261125DIGI0001&quot;,
     *         &quot;InReplyToRcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;
     *       },
     *       {
     *         &quot;SendTime&quot;: &quot;2026-11-25 13:05:00&quot;,
     *         &quot;ReadTime&quot;: &quot;2026-11-25 13:06:00&quot;,
     *         &quot;SendStatus&quot;: &quot;SEND_SUCCESS&quot;,
     *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355422&quot;,
     *         &quot;RcsSize&quot;: 1,
     *         &quot;RcsTemplateFormat&quot;: &quot;RCS&quot;,
     *         &quot;SignName&quot;: &quot;[Journey Ride-hailing]&quot;,
     *         &quot;ErrCode&quot;: &quot;DELIVERED&quot;,
     *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;,
     *         &quot;FallbackStatus&quot;: &quot;NO_NEED&quot;,
     *         &quot;ReportTime&quot;: &quot;2026-11-25 13:05:20&quot;,
     *         &quot;ReadStatus&quot;: &quot;READ&quot;,
     *         &quot;Content&quot;: &quot;5G message test-K-success-no fallback needed-read&quot;,
     *         &quot;SendType&quot;: &quot;INPUT&quot;,
     *         &quot;PhoneNumber&quot;: &quot;13800138000&quot;,
     *         &quot;OutId&quot;: &quot;TEST_RCS_K_20261125&quot;,
     *         &quot;BizId&quot;: 811720287291026911
     *       }
     *     ]
     *   }</p>
     */
    @NameInMap("Data")
    public QueryRCSSendRecordsResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>7d3f9c2a-1b2c-4d5e-8f90-123456789abc</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryRCSSendRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSSendRecordsResponseBody self = new QueryRCSSendRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryRCSSendRecordsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryRCSSendRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryRCSSendRecordsResponseBody setData(QueryRCSSendRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryRCSSendRecordsResponseBodyData getData() {
        return this.data;
    }

    public QueryRCSSendRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryRCSSendRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryRCSSendRecordsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryRCSSendRecordsResponseBodyDataList extends TeaModel {
        /**
         * <p>The ID of the send receipt, which is the send serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000001</p>
         */
        @NameInMap("BizId")
        public Long bizId;

        /**
         * <p>The content of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>Your verification code is 123456</p>
         */
        @NameInMap("Content")
        public String content;

        /**
         * <p>The error code for send exceptions.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        @NameInMap("ErrCode")
        public String errCode;

        /**
         * <p>The serial number of the fallback SMS product.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000002</p>
         */
        @NameInMap("FallbackBizId")
        public String fallbackBizId;

        /**
         * <p>The fallback status. Valid values: NOT_SET, NOT_ENTERED, NO_NEED, SPECIFIC_EXCEPTION, TIMEOUT, SUCCESS, FAILED, and IN_PROGRESS.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("FallbackStatus")
        public String fallbackStatus;

        /**
         * <p>The type of the fallback SMS product. Valid values: CARD, DIGITAL_SMS, and SMS.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS</p>
         */
        @NameInMap("FallbackType")
        public String fallbackType;

        /**
         * <p>The ID of the 5G message being replied to. This value is NULL for proactively sent messages.</p>
         * 
         * <strong>example:</strong>
         * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
         */
        @NameInMap("InReplyToRcsId")
        public String inReplyToRcsId;

        /**
         * <p>The custom serial number passed during sending.</p>
         * 
         * <strong>example:</strong>
         * <p>out-20261101-001</p>
         */
        @NameInMap("OutId")
        public String outId;

        /**
         * <p>The mobile phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>13500012345</p>
         */
        @NameInMap("PhoneNumber")
        public String phoneNumber;

        /**
         * <p>The globally unique ID of the 5G message.</p>
         * 
         * <strong>example:</strong>
         * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
         */
        @NameInMap("RcsId")
        public String rcsId;

        /**
         * <p>The number of messages. For text messages, every 210 bytes are counted as one message. For rich media messages, each request is counted as one message regardless of the content size.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("RcsSize")
        public Long rcsSize;

        /**
         * <p>The code of the template used for the message.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS_123456789</p>
         */
        @NameInMap("RcsTemplateCode")
        public String rcsTemplateCode;

        /**
         * <p>The format of the template used for the message. Valid values: PLAIN_TEXT and MULTIMEDIA.</p>
         * 
         * <strong>example:</strong>
         * <p>PLAIN_TEXT</p>
         */
        @NameInMap("RcsTemplateFormat")
        public String rcsTemplateFormat;

        /**
         * <p>The read status. Valid values: UNKNOWN and READ.</p>
         * 
         * <strong>example:</strong>
         * <p>READ</p>
         */
        @NameInMap("ReadStatus")
        public String readStatus;

        /**
         * <p>The time when the message was read.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 10:05:00</p>
         */
        @NameInMap("ReadTime")
        public String readTime;

        /**
         * <p>The time when the delivery report was received.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 10:00:10</p>
         */
        @NameInMap("ReportTime")
        public String reportTime;

        /**
         * <p>The send status. Valid values: SENDING, SEND_SUCCESS, and SEND_FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>SEND_SUCCESS</p>
         */
        @NameInMap("SendStatus")
        public String sendStatus;

        /**
         * <p>The time when the message was sent.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 10:00:00</p>
         */
        @NameInMap("SendTime")
        public String sendTime;

        /**
         * <p>The type of the sent message. Valid values: INPUT and REPLY.</p>
         * 
         * <strong>example:</strong>
         * <p>INPUT</p>
         */
        @NameInMap("SendType")
        public String sendType;

        /**
         * <p>The message signature.</p>
         * 
         * <strong>example:</strong>
         * <p>[Test Signature]</p>
         */
        @NameInMap("SignName")
        public String signName;

        public static QueryRCSSendRecordsResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSSendRecordsResponseBodyDataList self = new QueryRCSSendRecordsResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public QueryRCSSendRecordsResponseBodyDataList setBizId(Long bizId) {
            this.bizId = bizId;
            return this;
        }
        public Long getBizId() {
            return this.bizId;
        }

        public QueryRCSSendRecordsResponseBodyDataList setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public QueryRCSSendRecordsResponseBodyDataList setErrCode(String errCode) {
            this.errCode = errCode;
            return this;
        }
        public String getErrCode() {
            return this.errCode;
        }

        public QueryRCSSendRecordsResponseBodyDataList setFallbackBizId(String fallbackBizId) {
            this.fallbackBizId = fallbackBizId;
            return this;
        }
        public String getFallbackBizId() {
            return this.fallbackBizId;
        }

        public QueryRCSSendRecordsResponseBodyDataList setFallbackStatus(String fallbackStatus) {
            this.fallbackStatus = fallbackStatus;
            return this;
        }
        public String getFallbackStatus() {
            return this.fallbackStatus;
        }

        public QueryRCSSendRecordsResponseBodyDataList setFallbackType(String fallbackType) {
            this.fallbackType = fallbackType;
            return this;
        }
        public String getFallbackType() {
            return this.fallbackType;
        }

        public QueryRCSSendRecordsResponseBodyDataList setInReplyToRcsId(String inReplyToRcsId) {
            this.inReplyToRcsId = inReplyToRcsId;
            return this;
        }
        public String getInReplyToRcsId() {
            return this.inReplyToRcsId;
        }

        public QueryRCSSendRecordsResponseBodyDataList setOutId(String outId) {
            this.outId = outId;
            return this;
        }
        public String getOutId() {
            return this.outId;
        }

        public QueryRCSSendRecordsResponseBodyDataList setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public QueryRCSSendRecordsResponseBodyDataList setRcsId(String rcsId) {
            this.rcsId = rcsId;
            return this;
        }
        public String getRcsId() {
            return this.rcsId;
        }

        public QueryRCSSendRecordsResponseBodyDataList setRcsSize(Long rcsSize) {
            this.rcsSize = rcsSize;
            return this;
        }
        public Long getRcsSize() {
            return this.rcsSize;
        }

        public QueryRCSSendRecordsResponseBodyDataList setRcsTemplateCode(String rcsTemplateCode) {
            this.rcsTemplateCode = rcsTemplateCode;
            return this;
        }
        public String getRcsTemplateCode() {
            return this.rcsTemplateCode;
        }

        public QueryRCSSendRecordsResponseBodyDataList setRcsTemplateFormat(String rcsTemplateFormat) {
            this.rcsTemplateFormat = rcsTemplateFormat;
            return this;
        }
        public String getRcsTemplateFormat() {
            return this.rcsTemplateFormat;
        }

        public QueryRCSSendRecordsResponseBodyDataList setReadStatus(String readStatus) {
            this.readStatus = readStatus;
            return this;
        }
        public String getReadStatus() {
            return this.readStatus;
        }

        public QueryRCSSendRecordsResponseBodyDataList setReadTime(String readTime) {
            this.readTime = readTime;
            return this;
        }
        public String getReadTime() {
            return this.readTime;
        }

        public QueryRCSSendRecordsResponseBodyDataList setReportTime(String reportTime) {
            this.reportTime = reportTime;
            return this;
        }
        public String getReportTime() {
            return this.reportTime;
        }

        public QueryRCSSendRecordsResponseBodyDataList setSendStatus(String sendStatus) {
            this.sendStatus = sendStatus;
            return this;
        }
        public String getSendStatus() {
            return this.sendStatus;
        }

        public QueryRCSSendRecordsResponseBodyDataList setSendTime(String sendTime) {
            this.sendTime = sendTime;
            return this;
        }
        public String getSendTime() {
            return this.sendTime;
        }

        public QueryRCSSendRecordsResponseBodyDataList setSendType(String sendType) {
            this.sendType = sendType;
            return this;
        }
        public String getSendType() {
            return this.sendType;
        }

        public QueryRCSSendRecordsResponseBodyDataList setSignName(String signName) {
            this.signName = signName;
            return this;
        }
        public String getSignName() {
            return this.signName;
        }

    }

    public static class QueryRCSSendRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The list of records.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *       {
         *         &quot;SendTime&quot;: &quot;2026-11-25 13:25:00&quot;,
         *         &quot;SendStatus&quot;: &quot;SEND_FAILED&quot;,
         *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355424&quot;,
         *         &quot;RcsSize&quot;: 2,
         *         &quot;RcsTemplateFormat&quot;: &quot;PLAIN_TEXT&quot;,
         *         &quot;SignName&quot;: &quot;[Alibaba Cloud Communications]&quot;,
         *         &quot;ErrCode&quot;: &quot;MK:0005&quot;,
         *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_013&quot;,
         *         &quot;FallbackStatus&quot;: &quot;IN_PROGRESS&quot;,
         *         &quot;ReportTime&quot;: &quot;2026-11-25 13:25:20&quot;,
         *         &quot;ReadStatus&quot;: &quot;UNKNOWN&quot;,
         *         &quot;Content&quot;: &quot;5G message test-M-failed-falling back to digital SMS&quot;,
         *         &quot;SendType&quot;: &quot;REPLY&quot;,
         *         &quot;PhoneNumber&quot;: &quot;13612345678&quot;,
         *         &quot;OutId&quot;: &quot;TEST_RCS_M_20261125&quot;,
         *         &quot;FallbackType&quot;: &quot;DIGITAL_SMS&quot;,
         *         &quot;BizId&quot;: 811720287291026913,
         *         &quot;FallbackBizId&quot;: &quot;20261125DIGI0001&quot;,
         *         &quot;InReplyToRcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;
         *       },
         *       {
         *         &quot;SendTime&quot;: &quot;2026-11-25 13:05:00&quot;,
         *         &quot;ReadTime&quot;: &quot;2026-11-25 13:06:00&quot;,
         *         &quot;SendStatus&quot;: &quot;SEND_SUCCESS&quot;,
         *         &quot;RcsTemplateCode&quot;: &quot;SMS_467355422&quot;,
         *         &quot;RcsSize&quot;: 1,
         *         &quot;RcsTemplateFormat&quot;: &quot;RCS&quot;,
         *         &quot;SignName&quot;: &quot;[Journey Ride-hailing]&quot;,
         *         &quot;ErrCode&quot;: &quot;DELIVERED&quot;,
         *         &quot;RcsId&quot;: &quot;110000001738186_1530887_TEST_RCS_MT_011&quot;,
         *         &quot;FallbackStatus&quot;: &quot;NO_NEED&quot;,
         *         &quot;ReportTime&quot;: &quot;2026-11-25 13:05:20&quot;,
         *         &quot;ReadStatus&quot;: &quot;READ&quot;,
         *         &quot;Content&quot;: &quot;5G message test-K-success-no fallback needed-read&quot;,
         *         &quot;SendType&quot;: &quot;INPUT&quot;,
         *         &quot;PhoneNumber&quot;: &quot;13800138000&quot;,
         *         &quot;OutId&quot;: &quot;TEST_RCS_K_20261125&quot;,
         *         &quot;BizId&quot;: 811720287291026911
         *       }
         *     ]</p>
         */
        @NameInMap("List")
        public java.util.List<QueryRCSSendRecordsResponseBodyDataList> list;

        /**
         * <p>The current page number. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Long pageNo;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("Total")
        public Long total;

        public static QueryRCSSendRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSSendRecordsResponseBodyData self = new QueryRCSSendRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryRCSSendRecordsResponseBodyData setList(java.util.List<QueryRCSSendRecordsResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<QueryRCSSendRecordsResponseBodyDataList> getList() {
            return this.list;
        }

        public QueryRCSSendRecordsResponseBodyData setPageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Long getPageNo() {
            return this.pageNo;
        }

        public QueryRCSSendRecordsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public QueryRCSSendRecordsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
