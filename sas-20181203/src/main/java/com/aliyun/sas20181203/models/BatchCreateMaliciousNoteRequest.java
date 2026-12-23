// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class BatchCreateMaliciousNoteRequest extends TeaModel {
    /**
     * <p>The batch list.</p>
     */
    @NameInMap("ImageMaliciousFileList")
    public java.util.List<BatchCreateMaliciousNoteRequestImageMaliciousFileList> imageMaliciousFileList;

    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static BatchCreateMaliciousNoteRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateMaliciousNoteRequest self = new BatchCreateMaliciousNoteRequest();
        return TeaModel.build(map, self);
    }

    public BatchCreateMaliciousNoteRequest setImageMaliciousFileList(java.util.List<BatchCreateMaliciousNoteRequestImageMaliciousFileList> imageMaliciousFileList) {
        this.imageMaliciousFileList = imageMaliciousFileList;
        return this;
    }
    public java.util.List<BatchCreateMaliciousNoteRequestImageMaliciousFileList> getImageMaliciousFileList() {
        return this.imageMaliciousFileList;
    }

    public BatchCreateMaliciousNoteRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class BatchCreateMaliciousNoteRequestImageMaliciousFileList extends TeaModel {
        /**
         * <p>The ID of the alert. You can call the <a href="~~DescribeSuspEvents~~">DescribeSuspEvents</a> operation to query the ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("EventId")
        public Long eventId;

        /**
         * <p>The note.</p>
         * 
         * <strong>example:</strong>
         * <p>Malware sample</p>
         */
        @NameInMap("Note")
        public String note;

        public static BatchCreateMaliciousNoteRequestImageMaliciousFileList build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateMaliciousNoteRequestImageMaliciousFileList self = new BatchCreateMaliciousNoteRequestImageMaliciousFileList();
            return TeaModel.build(map, self);
        }

        public BatchCreateMaliciousNoteRequestImageMaliciousFileList setEventId(Long eventId) {
            this.eventId = eventId;
            return this;
        }
        public Long getEventId() {
            return this.eventId;
        }

        public BatchCreateMaliciousNoteRequestImageMaliciousFileList setNote(String note) {
            this.note = note;
            return this;
        }
        public String getNote() {
            return this.note;
        }

    }

}
