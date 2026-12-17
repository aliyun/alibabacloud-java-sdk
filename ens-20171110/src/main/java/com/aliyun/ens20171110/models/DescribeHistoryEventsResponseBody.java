// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeHistoryEventsResponseBody extends TeaModel {
    /**
     * <p>The events.</p>
     */
    @NameInMap("Events")
    public java.util.List<DescribeHistoryEventsResponseBodyEvents> events;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for paging in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5359599C-F656-57BD-8A0D-329A2FD511A6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeHistoryEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeHistoryEventsResponseBody self = new DescribeHistoryEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeHistoryEventsResponseBody setEvents(java.util.List<DescribeHistoryEventsResponseBodyEvents> events) {
        this.events = events;
        return this;
    }
    public java.util.List<DescribeHistoryEventsResponseBodyEvents> getEvents() {
        return this.events;
    }

    public DescribeHistoryEventsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeHistoryEventsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeHistoryEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeHistoryEventsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeHistoryEventsResponseBodyEvents extends TeaModel {
        /**
         * <p>The event ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e-d71ff150945b9c02eb6ebc0016328468</p>
         */
        @NameInMap("EventId")
        public String eventId;

        /**
         * <p>The specific event level. Valid values:</p>
         * <ul>
         * <li>CRITICAL: Critical.</li>
         * <li>WARN: Warning.</li>
         * <li>INFO: Information.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>WARN</p>
         */
        @NameInMap("EventLevel")
        public String eventLevel;

        /**
         * <p>The event status. Valid values:</p>
         * <ul>
         * <li>Inquiring: Inquiring.</li>
         * <li>Scheduled: Scheduled.</li>
         * <li>Executing: Executing.</li>
         * <li>Executed: Executed.</li>
         * <li>Failed: Failed.</li>
         * <li>Canceled: Canceled.</li>
         * <li>Avoided: Avoided.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Inquiring</p>
         */
        @NameInMap("EventStatus")
        public String eventStatus;

        /**
         * <p>The event type. Valid values:</p>
         * <ul>
         * <li>Instance:SystemFailure.Redeploy: The instance undergoes a new deployment due to a system failure.</li>
         * <li>Instance:SystemFailure.Reboot: The instance is restarted due to a system fault.</li>
         * <li>Instance:RegionNetworkDown: Edge zone network break.</li>
         * <li>Disk:Stalled: The cloud disk performance is impaired.</li>
         * <li>EnsRegion:NetworkMigration: Instance migration due to a system fault.</li>
         * <li>IP:SafeRisk: IP address alerting.</li>
         * <li>IP:SafeBan: The IP address is blocked.</li>
         * <li>Instance:SystemUpgrade.Migrate: Instance migration due to an underlying upgrade.</li>
         * <li>Instance:SystemMaintenance.Redeploy: The instance undergoes a new deployment due to system maintenance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Instance:SystemFailure.Reboot</p>
         */
        @NameInMap("EventType")
        public String eventType;

        /**
         * <p>The extended attributes.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("ExtendedAttribute")
        public String extendedAttribute;

        /**
         * <p>The scheduled execution time of the event, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1715578245000</p>
         */
        @NameInMap("NotBefore")
        public Long notBefore;

        /**
         * <p>The scheduled execution time of the event in UTC. The format is yyyy-MM-ddTHH:mm:ssZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-03-25T15:42:09Z</p>
         */
        @NameInMap("NotBeforeUtcTime")
        public String notBeforeUtcTime;

        /**
         * <p>The time when the event was published, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1715578245000</p>
         */
        @NameInMap("PublishTime")
        public Long publishTime;

        /**
         * <p>The time when the event was published in UTC. The format is yyyy-MM-ddTHH:mm:ssZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-03-20T15:42:09Z</p>
         */
        @NameInMap("PublishUtcTime")
        public String publishUtcTime;

        /**
         * <p>The cause of the event.</p>
         * 
         * <strong>example:</strong>
         * <p>The current system policy quota is insufficient</p>
         */
        @NameInMap("Reason")
        public String reason;

        /**
         * <p>The ID of the associated resource.</p>
         * 
         * <strong>example:</strong>
         * <p>i-55qi8m11rr53c4i964md8a00l</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        public static DescribeHistoryEventsResponseBodyEvents build(java.util.Map<String, ?> map) throws Exception {
            DescribeHistoryEventsResponseBodyEvents self = new DescribeHistoryEventsResponseBodyEvents();
            return TeaModel.build(map, self);
        }

        public DescribeHistoryEventsResponseBodyEvents setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

        public DescribeHistoryEventsResponseBodyEvents setEventLevel(String eventLevel) {
            this.eventLevel = eventLevel;
            return this;
        }
        public String getEventLevel() {
            return this.eventLevel;
        }

        public DescribeHistoryEventsResponseBodyEvents setEventStatus(String eventStatus) {
            this.eventStatus = eventStatus;
            return this;
        }
        public String getEventStatus() {
            return this.eventStatus;
        }

        public DescribeHistoryEventsResponseBodyEvents setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

        public DescribeHistoryEventsResponseBodyEvents setExtendedAttribute(String extendedAttribute) {
            this.extendedAttribute = extendedAttribute;
            return this;
        }
        public String getExtendedAttribute() {
            return this.extendedAttribute;
        }

        public DescribeHistoryEventsResponseBodyEvents setNotBefore(Long notBefore) {
            this.notBefore = notBefore;
            return this;
        }
        public Long getNotBefore() {
            return this.notBefore;
        }

        public DescribeHistoryEventsResponseBodyEvents setNotBeforeUtcTime(String notBeforeUtcTime) {
            this.notBeforeUtcTime = notBeforeUtcTime;
            return this;
        }
        public String getNotBeforeUtcTime() {
            return this.notBeforeUtcTime;
        }

        public DescribeHistoryEventsResponseBodyEvents setPublishTime(Long publishTime) {
            this.publishTime = publishTime;
            return this;
        }
        public Long getPublishTime() {
            return this.publishTime;
        }

        public DescribeHistoryEventsResponseBodyEvents setPublishUtcTime(String publishUtcTime) {
            this.publishUtcTime = publishUtcTime;
            return this;
        }
        public String getPublishUtcTime() {
            return this.publishUtcTime;
        }

        public DescribeHistoryEventsResponseBodyEvents setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public DescribeHistoryEventsResponseBodyEvents setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

    }

}
