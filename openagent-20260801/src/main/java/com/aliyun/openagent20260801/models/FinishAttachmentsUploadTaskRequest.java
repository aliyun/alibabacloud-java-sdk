// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class FinishAttachmentsUploadTaskRequest extends TeaModel {
    /**
     * <p>The lowercase file extension without a leading dot. Keep this value consistent with the one used when creating the upload task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>md</p>
     */
    @NameInMap("fileExtension")
    public String fileExtension;

    /**
     * <p>The original file name. Include the file extension.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>report.md</p>
     */
    @NameInMap("sourceName")
    public String sourceName;

    /**
     * <p>The relative path of the file in the session workspace. Keep this value consistent with the workspacePath returned when creating the upload task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>source/att_12345678.md</p>
     */
    @NameInMap("workspacePath")
    public String workspacePath;

    public static FinishAttachmentsUploadTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        FinishAttachmentsUploadTaskRequest self = new FinishAttachmentsUploadTaskRequest();
        return TeaModel.build(map, self);
    }

    public FinishAttachmentsUploadTaskRequest setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
        return this;
    }
    public String getFileExtension() {
        return this.fileExtension;
    }

    public FinishAttachmentsUploadTaskRequest setSourceName(String sourceName) {
        this.sourceName = sourceName;
        return this;
    }
    public String getSourceName() {
        return this.sourceName;
    }

    public FinishAttachmentsUploadTaskRequest setWorkspacePath(String workspacePath) {
        this.workspacePath = workspacePath;
        return this;
    }
    public String getWorkspacePath() {
        return this.workspacePath;
    }

}
