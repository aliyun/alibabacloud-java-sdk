// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSUpRecordsResponseBody extends TeaModel {
    /**
     * <p>The system parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>NONE</p>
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
     * <p>The response data.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;PageNo&quot;: 1,
     *     &quot;PageSize&quot;: 20,
     *     &quot;Total&quot;: 1,
     *     &quot;List&quot;: [
     *       {
     *         &quot;PhoneNumber&quot;: &quot;13500012345&quot;,
     *         &quot;SignName&quot;: &quot;[Test signature]&quot;,
     *         &quot;TemplateCode&quot;: &quot;SMS_123456789&quot;,
     *         &quot;SendTime&quot;: &quot;2026-11-01 10:00:10&quot;,
     *         &quot;UpType&quot;: &quot;INPUT&quot;,
     *         &quot;Content&quot;: &quot;Hello&quot;,
     *         &quot;RcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;,
     *         &quot;InReplyToRcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;
     *       }
     *     ]
     *   }</p>
     */
    @NameInMap("Data")
    public QueryRCSUpRecordsResponseBodyData data;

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
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryRCSUpRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSUpRecordsResponseBody self = new QueryRCSUpRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryRCSUpRecordsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryRCSUpRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryRCSUpRecordsResponseBody setData(QueryRCSUpRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryRCSUpRecordsResponseBodyData getData() {
        return this.data;
    }

    public QueryRCSUpRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryRCSUpRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryRCSUpRecordsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryRCSUpRecordsResponseBodyDataList extends TeaModel {
        /**
         * <p>The message content.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello</p>
         */
        @NameInMap("Content")
        public String content;

        /**
         * <p>The ID of the replied 5G message. The value is null for proactively sent messages.</p>
         * 
         * <strong>example:</strong>
         * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
         */
        @NameInMap("InReplyToRcsId")
        public String inReplyToRcsId;

        /**
         * <p>The phone number.</p>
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
         * <p>The time when the upstream message is sent from the terminal.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 10:00:10</p>
         */
        @NameInMap("SendTime")
        public String sendTime;

        /**
         * <p>The signature content.</p>
         * 
         * <strong>example:</strong>
         * <p>[Test signature]</p>
         */
        @NameInMap("SignName")
        public String signName;

        /**
         * <p>The template code corresponding to the InReplyToRcsId of the upstream record, if applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS_123456789</p>
         */
        @NameInMap("TemplateCode")
        public String templateCode;

        /**
         * <p>The upstream type. Valid values: INPUT (user-initiated input), REPLY (quick reply by the user), and ACTION (user click interaction).</p>
         * 
         * <strong>example:</strong>
         * <p>INPUT</p>
         */
        @NameInMap("UpType")
        public String upType;

        public static QueryRCSUpRecordsResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSUpRecordsResponseBodyDataList self = new QueryRCSUpRecordsResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public QueryRCSUpRecordsResponseBodyDataList setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public QueryRCSUpRecordsResponseBodyDataList setInReplyToRcsId(String inReplyToRcsId) {
            this.inReplyToRcsId = inReplyToRcsId;
            return this;
        }
        public String getInReplyToRcsId() {
            return this.inReplyToRcsId;
        }

        public QueryRCSUpRecordsResponseBodyDataList setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public QueryRCSUpRecordsResponseBodyDataList setRcsId(String rcsId) {
            this.rcsId = rcsId;
            return this;
        }
        public String getRcsId() {
            return this.rcsId;
        }

        public QueryRCSUpRecordsResponseBodyDataList setSendTime(String sendTime) {
            this.sendTime = sendTime;
            return this;
        }
        public String getSendTime() {
            return this.sendTime;
        }

        public QueryRCSUpRecordsResponseBodyDataList setSignName(String signName) {
            this.signName = signName;
            return this;
        }
        public String getSignName() {
            return this.signName;
        }

        public QueryRCSUpRecordsResponseBodyDataList setTemplateCode(String templateCode) {
            this.templateCode = templateCode;
            return this;
        }
        public String getTemplateCode() {
            return this.templateCode;
        }

        public QueryRCSUpRecordsResponseBodyDataList setUpType(String upType) {
            this.upType = upType;
            return this;
        }
        public String getUpType() {
            return this.upType;
        }

    }

    public static class QueryRCSUpRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The list of records.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *       {
         *         &quot;PhoneNumber&quot;: &quot;13500012345&quot;,
         *         &quot;SignName&quot;: &quot;[Test signature]&quot;,
         *         &quot;TemplateCode&quot;: &quot;SMS_123456789&quot;,
         *         &quot;SendTime&quot;: &quot;2026-11-01 10:00:10&quot;,
         *         &quot;UpType&quot;: &quot;INPUT&quot;,
         *         &quot;Content&quot;: &quot;Hello&quot;,
         *         &quot;RcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;,
         *         &quot;InReplyToRcsId&quot;: &quot;8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c&quot;
         *       }
         *     ]</p>
         */
        @NameInMap("List")
        public java.util.List<QueryRCSUpRecordsResponseBodyDataList> list;

        /**
         * <p>The current page number, starting from 1.</p>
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

        public static QueryRCSUpRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSUpRecordsResponseBodyData self = new QueryRCSUpRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryRCSUpRecordsResponseBodyData setList(java.util.List<QueryRCSUpRecordsResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<QueryRCSUpRecordsResponseBodyDataList> getList() {
            return this.list;
        }

        public QueryRCSUpRecordsResponseBodyData setPageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Long getPageNo() {
            return this.pageNo;
        }

        public QueryRCSUpRecordsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public QueryRCSUpRecordsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
