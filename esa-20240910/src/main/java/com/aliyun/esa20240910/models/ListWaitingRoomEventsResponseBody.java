// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListWaitingRoomEventsResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>f3c3700a-4c0f-4a24-b576-fd7dbf9e7c55</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of waiting room events, which contains the specific information of each event.</p>
     */
    @NameInMap("WaitingRoomEvents")
    public java.util.List<ListWaitingRoomEventsResponseBodyWaitingRoomEvents> waitingRoomEvents;

    public static ListWaitingRoomEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWaitingRoomEventsResponseBody self = new ListWaitingRoomEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWaitingRoomEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWaitingRoomEventsResponseBody setWaitingRoomEvents(java.util.List<ListWaitingRoomEventsResponseBodyWaitingRoomEvents> waitingRoomEvents) {
        this.waitingRoomEvents = waitingRoomEvents;
        return this;
    }
    public java.util.List<ListWaitingRoomEventsResponseBodyWaitingRoomEvents> getWaitingRoomEvents() {
        return this.waitingRoomEvents;
    }

    public static class ListWaitingRoomEventsResponseBodyWaitingRoomEvents extends TeaModel {
        /**
         * <p>The custom content of the waiting room page. This parameter is required when the waiting room type is custom. The content must be URL-encoded.</p>
         * 
         * <strong>example:</strong>
         * <p>html-yets-maqi1111</p>
         */
        @NameInMap("CustomPageHtml")
        public String customPageHtml;

        /**
         * <p>The detailed description of the event.</p>
         * 
         * <strong>example:</strong>
         * <p>terraform-example</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Specifies whether session renewal is disabled. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("DisableSessionRenewalEnable")
        public String disableSessionRenewalEnable;

        /**
         * <p>The enabled status of the event. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("Enable")
        public String enable;

        /**
         * <p>The end time of the event. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1719814497</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>Specifies whether to enable JSON responses. If this feature is enabled and the Accept request header contains &quot;application/json&quot;, JSON data is returned. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("JsonResponseEnable")
        public String jsonResponseEnable;

        /**
         * <p>The language of the waiting room page. This parameter is required when the waiting room type is default. Valid values:</p>
         * <ul>
         * <li><strong>enus</strong>: English.</li>
         * <li><strong>zhcn</strong>: Simplified Chinese.</li>
         * <li><strong>zhhk</strong>: Traditional Chinese.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zhcn</p>
         */
        @NameInMap("Language")
        public String language;

        /**
         * <p>The event name, which is a custom event description.</p>
         * 
         * <strong>example:</strong>
         * <p>test event</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The number of new users per minute.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("NewUsersPerMinute")
        public String newUsersPerMinute;

        /**
         * <p>Specifies whether to enable pre-queuing. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("PreQueueEnable")
        public String preQueueEnable;

        /**
         * <p>The start time of pre-queuing. The value is a UNIX timestamp. This parameter is valid only when pre-queuing is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1719814097</p>
         */
        @NameInMap("PreQueueStartTime")
        public String preQueueStartTime;

        /**
         * <p>The queuing method. Valid values:</p>
         * <ul>
         * <li><strong>random</strong>: Random.</li>
         * <li><strong>fifo</strong>: First-in, first-out (FIFO).</li>
         * <li><strong>passthrough</strong>: Passthrough.</li>
         * <li><strong>reject-all</strong>: Reject all.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>fifo</p>
         */
        @NameInMap("QueuingMethod")
        public String queuingMethod;

        /**
         * <p>The waiting room status code. Valid values:</p>
         * <ul>
         * <li><strong>200</strong></li>
         * <li><strong>202</strong></li>
         * <li><strong>429</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("QueuingStatusCode")
        public String queuingStatusCode;

        /**
         * <p>Specifies whether to enable random pre-queuing. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("RandomPreQueueEnable")
        public String randomPreQueueEnable;

        /**
         * <p>The session duration, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("SessionDuration")
        public String sessionDuration;

        /**
         * <p>The start time of the event. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1719814398</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The total number of active users.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        @NameInMap("TotalActiveUsers")
        public String totalActiveUsers;

        /**
         * <p>The event ID, which uniquely identifies a waiting room event.</p>
         * 
         * <strong>example:</strong>
         * <p>89677721098****</p>
         */
        @NameInMap("WaitingRoomEventId")
        public Long waitingRoomEventId;

        /**
         * <p>The ID of the associated waiting room.</p>
         * 
         * <strong>example:</strong>
         * <p>5c938a045c9ca46607163d34966****</p>
         */
        @NameInMap("WaitingRoomId")
        public String waitingRoomId;

        /**
         * <p>The waiting room type. Valid values:</p>
         * <ul>
         * <li><strong>default</strong>: Default type.</li>
         * <li><strong>custom</strong>: Custom type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("WaitingRoomType")
        public String waitingRoomType;

        public static ListWaitingRoomEventsResponseBodyWaitingRoomEvents build(java.util.Map<String, ?> map) throws Exception {
            ListWaitingRoomEventsResponseBodyWaitingRoomEvents self = new ListWaitingRoomEventsResponseBodyWaitingRoomEvents();
            return TeaModel.build(map, self);
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setCustomPageHtml(String customPageHtml) {
            this.customPageHtml = customPageHtml;
            return this;
        }
        public String getCustomPageHtml() {
            return this.customPageHtml;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setDisableSessionRenewalEnable(String disableSessionRenewalEnable) {
            this.disableSessionRenewalEnable = disableSessionRenewalEnable;
            return this;
        }
        public String getDisableSessionRenewalEnable() {
            return this.disableSessionRenewalEnable;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setEnable(String enable) {
            this.enable = enable;
            return this;
        }
        public String getEnable() {
            return this.enable;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setJsonResponseEnable(String jsonResponseEnable) {
            this.jsonResponseEnable = jsonResponseEnable;
            return this;
        }
        public String getJsonResponseEnable() {
            return this.jsonResponseEnable;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setNewUsersPerMinute(String newUsersPerMinute) {
            this.newUsersPerMinute = newUsersPerMinute;
            return this;
        }
        public String getNewUsersPerMinute() {
            return this.newUsersPerMinute;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setPreQueueEnable(String preQueueEnable) {
            this.preQueueEnable = preQueueEnable;
            return this;
        }
        public String getPreQueueEnable() {
            return this.preQueueEnable;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setPreQueueStartTime(String preQueueStartTime) {
            this.preQueueStartTime = preQueueStartTime;
            return this;
        }
        public String getPreQueueStartTime() {
            return this.preQueueStartTime;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setQueuingMethod(String queuingMethod) {
            this.queuingMethod = queuingMethod;
            return this;
        }
        public String getQueuingMethod() {
            return this.queuingMethod;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setQueuingStatusCode(String queuingStatusCode) {
            this.queuingStatusCode = queuingStatusCode;
            return this;
        }
        public String getQueuingStatusCode() {
            return this.queuingStatusCode;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setRandomPreQueueEnable(String randomPreQueueEnable) {
            this.randomPreQueueEnable = randomPreQueueEnable;
            return this;
        }
        public String getRandomPreQueueEnable() {
            return this.randomPreQueueEnable;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setSessionDuration(String sessionDuration) {
            this.sessionDuration = sessionDuration;
            return this;
        }
        public String getSessionDuration() {
            return this.sessionDuration;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setTotalActiveUsers(String totalActiveUsers) {
            this.totalActiveUsers = totalActiveUsers;
            return this;
        }
        public String getTotalActiveUsers() {
            return this.totalActiveUsers;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setWaitingRoomEventId(Long waitingRoomEventId) {
            this.waitingRoomEventId = waitingRoomEventId;
            return this;
        }
        public Long getWaitingRoomEventId() {
            return this.waitingRoomEventId;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setWaitingRoomId(String waitingRoomId) {
            this.waitingRoomId = waitingRoomId;
            return this;
        }
        public String getWaitingRoomId() {
            return this.waitingRoomId;
        }

        public ListWaitingRoomEventsResponseBodyWaitingRoomEvents setWaitingRoomType(String waitingRoomType) {
            this.waitingRoomType = waitingRoomType;
            return this;
        }
        public String getWaitingRoomType() {
            return this.waitingRoomType;
        }

    }

}
