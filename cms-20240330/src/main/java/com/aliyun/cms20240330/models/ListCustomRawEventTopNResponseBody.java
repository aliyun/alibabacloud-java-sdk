// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListCustomRawEventTopNResponseBody extends TeaModel {
    /**
     * <p>The list of the most recent raw events reported for the custom event integration, sorted by receive time in descending order.</p>
     */
    @NameInMap("eventList")
    public java.util.List<String> eventList;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>cms_1234567890ab4cde8f0123456789abcd</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListCustomRawEventTopNResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCustomRawEventTopNResponseBody self = new ListCustomRawEventTopNResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCustomRawEventTopNResponseBody setEventList(java.util.List<String> eventList) {
        this.eventList = eventList;
        return this;
    }
    public java.util.List<String> getEventList() {
        return this.eventList;
    }

    public ListCustomRawEventTopNResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
