// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSimilarSecurityEventsResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public DescribeSimilarSecurityEventsResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>9F4217C8-763F-51EF-84D4-5535E072B2D8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of similar alert events.</p>
     */
    @NameInMap("SecurityEventsResponse")
    public java.util.List<DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse> securityEventsResponse;

    public static DescribeSimilarSecurityEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSimilarSecurityEventsResponseBody self = new DescribeSimilarSecurityEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSimilarSecurityEventsResponseBody setPageInfo(DescribeSimilarSecurityEventsResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public DescribeSimilarSecurityEventsResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public DescribeSimilarSecurityEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSimilarSecurityEventsResponseBody setSecurityEventsResponse(java.util.List<DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse> securityEventsResponse) {
        this.securityEventsResponse = securityEventsResponse;
        return this;
    }
    public java.util.List<DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse> getSecurityEventsResponse() {
        return this.securityEventsResponse;
    }

    public static class DescribeSimilarSecurityEventsResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries on the current page during a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number during a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of alert events to return on each page during a paged query. Default value: <strong>20</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of alert events returned.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeSimilarSecurityEventsResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeSimilarSecurityEventsResponseBodyPageInfo self = new DescribeSimilarSecurityEventsResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public DescribeSimilarSecurityEventsResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public DescribeSimilarSecurityEventsResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public DescribeSimilarSecurityEventsResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeSimilarSecurityEventsResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse extends TeaModel {
        /**
         * <p>The name of the alert event.</p>
         * 
         * <strong>example:</strong>
         * <p>Trojan</p>
         */
        @NameInMap("EventName")
        public String eventName;

        /**
         * <p>The alert type. Valid values:
         * &lt;props=&quot;china&quot;&gt;</p>
         * <ul>
         * <li>Suspicious process</li>
         * <li>Web shell</li>
         * <li>Unusual logon</li>
         * <li>Suspicious event</li>
         * <li>Sensitive file tampering</li>
         * <li>Malicious process (cloud scan)</li>
         * <li>Suspicious network connection</li>
         * <li>Other</li>
         * <li>Suspicious account</li>
         * <li>Application intrusion event</li>
         * <li>Cloud service threat detection</li>
         * <li>Precision defense</li>
         * <li>Application whitelist</li>
         * <li>Persistence</li>
         * <li>Web application threat detection</li>
         * <li>Malicious script</li>
         * <li>Threat intelligence</li>
         * <li>Malicious network activity</li>
         * <li>Container cluster anomaly</li>
         * <li>Web shell (local scan)</li>
         * <li>Vulnerability exploits</li>
         * <li>Malicious process (local scan)</li>
         * <li>Trusted exception</li>
         * </ul>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <ul>
         * <li>Suspicious Process</li>
         * <li>Webshell</li>
         * <li>Unusual Logon</li>
         * <li>Malicious Software</li>
         * <li>Sensitive File Tampering</li>
         * <li>Suspicious Network Connection</li>
         * <li>Other</li>
         * <li>Suspicious Account</li>
         * <li>Cloud threat detection</li>
         * <li>Precision defense</li>
         * <li>Application Whitelist</li>
         * <li>Persistence</li>
         * <li>Web Application Threat Detection</li>
         * <li>Malicious scripts</li>
         * <li>Malicious Network Activity</li>
         * <li>K8s Abnormal Behavior</li>
         * <li>Website backdoor (local engine)</li>
         * <li>Vulnerability exploits</li>
         * <li>Image Scan</li>
         * <li>Trusted exception</li>
         * </ul>
         * <p>For more information about alert types, see <a href="https://help.aliyun.com/document_detail/68388.html">Security alert check items</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>Malicious Software</p>
         */
        @NameInMap("EventType")
        public String eventType;

        /**
         * <p>The timestamp when the alert was last triggered. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1648544361480</p>
         */
        @NameInMap("LastTime")
        public Long lastTime;

        /**
         * <p>The timestamp when the alert event was first triggered. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1648457961000</p>
         */
        @NameInMap("OccurrenceTime")
        public Long occurrenceTime;

        /**
         * <p>The ID of the alert event.</p>
         * 
         * <strong>example:</strong>
         * <p>158661</p>
         */
        @NameInMap("SecurityEventId")
        public Long securityEventId;

        /**
         * <p>The UUID of the server affected by the alert event.</p>
         * 
         * <strong>example:</strong>
         * <p>qweeqq-13232-daweq-w****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse build(java.util.Map<String, ?> map) throws Exception {
            DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse self = new DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse();
            return TeaModel.build(map, self);
        }

        public DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

        public DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

        public DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse setLastTime(Long lastTime) {
            this.lastTime = lastTime;
            return this;
        }
        public Long getLastTime() {
            return this.lastTime;
        }

        public DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse setOccurrenceTime(Long occurrenceTime) {
            this.occurrenceTime = occurrenceTime;
            return this;
        }
        public Long getOccurrenceTime() {
            return this.occurrenceTime;
        }

        public DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse setSecurityEventId(Long securityEventId) {
            this.securityEventId = securityEventId;
            return this;
        }
        public Long getSecurityEventId() {
            return this.securityEventId;
        }

        public DescribeSimilarSecurityEventsResponseBodySecurityEventsResponse setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

}
