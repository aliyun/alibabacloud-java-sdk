// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteMaliciousNoteRequest extends TeaModel {
    /**
     * <p>The ID of the note record.
     * You can call the <a href="~~ListAgentlessMaliciousFiles~~">ListAgentlessMaliciousFiles</a> operation to obtain the value of the NoteId field.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NoteId")
    public Long noteId;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.
     * You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteMaliciousNoteRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteMaliciousNoteRequest self = new DeleteMaliciousNoteRequest();
        return TeaModel.build(map, self);
    }

    public DeleteMaliciousNoteRequest setNoteId(Long noteId) {
        this.noteId = noteId;
        return this;
    }
    public Long getNoteId() {
        return this.noteId;
    }

    public DeleteMaliciousNoteRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
