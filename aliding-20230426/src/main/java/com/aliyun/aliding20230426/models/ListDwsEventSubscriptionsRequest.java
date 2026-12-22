// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class ListDwsEventSubscriptionsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("cursorId")
    public Long cursorId;

    /**
     * <strong>example:</strong>
     * <p>user_im_message_receive_group</p>
     */
    @NameInMap("eventKey")
    public String eventKey;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeItems")
    public Boolean includeItems;

    /**
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("limit")
    public Integer limit;

    /**
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("state")
    public String state;

    /**
     * <strong>example:</strong>
     * <p>375509</p>
     */
    @NameInMap("userId")
    public String userId;

    public static ListDwsEventSubscriptionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDwsEventSubscriptionsRequest self = new ListDwsEventSubscriptionsRequest();
        return TeaModel.build(map, self);
    }

    public ListDwsEventSubscriptionsRequest setCursorId(Long cursorId) {
        this.cursorId = cursorId;
        return this;
    }
    public Long getCursorId() {
        return this.cursorId;
    }

    public ListDwsEventSubscriptionsRequest setEventKey(String eventKey) {
        this.eventKey = eventKey;
        return this;
    }
    public String getEventKey() {
        return this.eventKey;
    }

    public ListDwsEventSubscriptionsRequest setIncludeItems(Boolean includeItems) {
        this.includeItems = includeItems;
        return this;
    }
    public Boolean getIncludeItems() {
        return this.includeItems;
    }

    public ListDwsEventSubscriptionsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public ListDwsEventSubscriptionsRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public ListDwsEventSubscriptionsRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
