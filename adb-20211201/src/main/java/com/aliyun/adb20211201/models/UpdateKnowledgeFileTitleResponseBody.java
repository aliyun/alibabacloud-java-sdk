// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeFileTitleResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public UpdateKnowledgeFileTitleResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateKnowledgeFileTitleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeFileTitleResponseBody self = new UpdateKnowledgeFileTitleResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeFileTitleResponseBody setData(UpdateKnowledgeFileTitleResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateKnowledgeFileTitleResponseBodyData getData() {
        return this.data;
    }

    public UpdateKnowledgeFileTitleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateKnowledgeFileTitleResponseBodyData extends TeaModel {
        /**
         * <p>The file ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("FileId")
        public String fileId;

        /**
         * <p>The processing message or error description.</p>
         * 
         * <strong>example:</strong>
         * <p>The file title has been updated</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>Indicates whether the title update is completed.</p>
         */
        @NameInMap("Success")
        public Boolean success;

        /**
         * <p>The logical file title that takes effect after the update.</p>
         * 
         * <strong>example:</strong>
         * <p>Legend game delivery details</p>
         */
        @NameInMap("Title")
        public String title;

        public static UpdateKnowledgeFileTitleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeFileTitleResponseBodyData self = new UpdateKnowledgeFileTitleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeFileTitleResponseBodyData setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public UpdateKnowledgeFileTitleResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public UpdateKnowledgeFileTitleResponseBodyData setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

        public UpdateKnowledgeFileTitleResponseBodyData setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
