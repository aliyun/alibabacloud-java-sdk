// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeFileTitleRequest extends TeaModel {
    /**
     * <p>The database cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>am-bp19aaaaaa****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The file ID. Specify either FileId or FileLocation. You cannot specify both or neither. When you perform operations based on file search results, pass the matched_file_id value.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("FileId")
    public String fileId;

    /**
     * <p>The address of the knowledge base document. Specify either FileLocation or FileId. You cannot specify both or neither.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://bucket/doc.pdf</p>
     */
    @NameInMap("FileLocation")
    public String fileLocation;

    /**
     * <p>The file title. This parameter is required. Pass a string to set a custom title. The case of the input is preserved when saved. Pass JSON null to clear the custom title and restore the URL-decoded file name of the record. The title must be 1 to 255 characters in length after leading and trailing spaces are removed. Control characters and line breaks are not allowed. The file name extension can be omitted. If provided, it must match the original file name extension, ignoring case. Version numbers such as V2.0 are not considered file name extensions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Legend game delivery details</p>
     */
    @NameInMap("Title")
    public String title;

    public static UpdateKnowledgeFileTitleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeFileTitleRequest self = new UpdateKnowledgeFileTitleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeFileTitleRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public UpdateKnowledgeFileTitleRequest setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }
    public String getFileId() {
        return this.fileId;
    }

    public UpdateKnowledgeFileTitleRequest setFileLocation(String fileLocation) {
        this.fileLocation = fileLocation;
        return this;
    }
    public String getFileLocation() {
        return this.fileLocation;
    }

    public UpdateKnowledgeFileTitleRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
