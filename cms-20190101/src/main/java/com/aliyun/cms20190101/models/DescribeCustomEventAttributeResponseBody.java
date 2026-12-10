// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeCustomEventAttributeResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * <blockquote>
     * <p>A value of 200 indicates success.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    @NameInMap("CustomEvents")
    public DescribeCustomEventAttributeResponseBodyCustomEvents customEvents;

    /**
     * <p>The returned message.</p>
     * 
     * <strong>example:</strong>
     * <p>userId:173651113438**** and name:&quot;BABEL_CHECK&quot;</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>60912C8D-B340-4253-ADE7-61ACDFD25CFC</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the operation was successful. Valid values:</p>
     * <ul>
     * <li><p>true: The operation was successful.</p>
     * </li>
     * <li><p>false: The operation failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static DescribeCustomEventAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCustomEventAttributeResponseBody self = new DescribeCustomEventAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCustomEventAttributeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeCustomEventAttributeResponseBody setCustomEvents(DescribeCustomEventAttributeResponseBodyCustomEvents customEvents) {
        this.customEvents = customEvents;
        return this;
    }
    public DescribeCustomEventAttributeResponseBodyCustomEvents getCustomEvents() {
        return this.customEvents;
    }

    public DescribeCustomEventAttributeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeCustomEventAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeCustomEventAttributeResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent extends TeaModel {
        @NameInMap("Content")
        public String content;

        @NameInMap("GroupId")
        public String groupId;

        @NameInMap("Id")
        public String id;

        @NameInMap("Name")
        public String name;

        @NameInMap("Time")
        public String time;

        public static DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent build(java.util.Map<String, ?> map) throws Exception {
            DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent self = new DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent();
            return TeaModel.build(map, self);
        }

        public DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

    }

    public static class DescribeCustomEventAttributeResponseBodyCustomEvents extends TeaModel {
        @NameInMap("CustomEvent")
        public java.util.List<DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent> customEvent;

        public static DescribeCustomEventAttributeResponseBodyCustomEvents build(java.util.Map<String, ?> map) throws Exception {
            DescribeCustomEventAttributeResponseBodyCustomEvents self = new DescribeCustomEventAttributeResponseBodyCustomEvents();
            return TeaModel.build(map, self);
        }

        public DescribeCustomEventAttributeResponseBodyCustomEvents setCustomEvent(java.util.List<DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent> customEvent) {
            this.customEvent = customEvent;
            return this;
        }
        public java.util.List<DescribeCustomEventAttributeResponseBodyCustomEventsCustomEvent> getCustomEvent() {
            return this.customEvent;
        }

    }

}
