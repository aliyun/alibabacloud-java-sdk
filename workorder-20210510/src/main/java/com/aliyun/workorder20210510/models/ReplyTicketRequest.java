// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20210510.models;

import com.aliyun.tea.*;

public class ReplyTicketRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Content")
    public String content;

    @NameInMap("SecContent")
    public String secContent;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("TicketId")
    public String ticketId;

    public static ReplyTicketRequest build(java.util.Map<String, ?> map) throws Exception {
        ReplyTicketRequest self = new ReplyTicketRequest();
        return TeaModel.build(map, self);
    }

    public ReplyTicketRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public ReplyTicketRequest setSecContent(String secContent) {
        this.secContent = secContent;
        return this;
    }
    public String getSecContent() {
        return this.secContent;
    }

    public ReplyTicketRequest setTicketId(String ticketId) {
        this.ticketId = ticketId;
        return this;
    }
    public String getTicketId() {
        return this.ticketId;
    }

}
