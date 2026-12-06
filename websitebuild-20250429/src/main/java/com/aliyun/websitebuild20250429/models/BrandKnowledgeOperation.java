// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeOperation extends TeaModel {
    /**
     * <p>The knowledge base document ID.</p>
     * 
     * <strong>example:</strong>
     * <p>bkd_example001</p>
     */
    @NameInMap("DocumentId")
    public String documentId;

    /**
     * <p>The processing status after the material operation.</p>
     * 
     * <strong>example:</strong>
     * <p>PARSING</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The task ID used to query the processing progress.</p>
     * 
     * <strong>example:</strong>
     * <p>bwb_example001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static BrandKnowledgeOperation build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeOperation self = new BrandKnowledgeOperation();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeOperation setDocumentId(String documentId) {
        this.documentId = documentId;
        return this;
    }
    public String getDocumentId() {
        return this.documentId;
    }

    public BrandKnowledgeOperation setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeOperation setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
