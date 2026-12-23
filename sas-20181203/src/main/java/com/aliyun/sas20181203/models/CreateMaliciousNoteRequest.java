// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateMaliciousNoteRequest extends TeaModel {
    /**
     * <p>The ID of the alert event to which you want to add a note.</p>
     * <blockquote>
     * <p>You can obtain this parameter by calling the <a href="~~ListAgentlessMaliciousFiles~~">ListAgentlessMaliciousFiles</a> operation and viewing the NoteId field.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>80****</p>
     */
    @NameInMap("EventId")
    public Long eventId;

    /**
     * <p>The note to add.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Ignore</p>
     */
    @NameInMap("Note")
    public String note;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud accounts).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CreateMaliciousNoteRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMaliciousNoteRequest self = new CreateMaliciousNoteRequest();
        return TeaModel.build(map, self);
    }

    public CreateMaliciousNoteRequest setEventId(Long eventId) {
        this.eventId = eventId;
        return this;
    }
    public Long getEventId() {
        return this.eventId;
    }

    public CreateMaliciousNoteRequest setNote(String note) {
        this.note = note;
        return this;
    }
    public String getNote() {
        return this.note;
    }

    public CreateMaliciousNoteRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
