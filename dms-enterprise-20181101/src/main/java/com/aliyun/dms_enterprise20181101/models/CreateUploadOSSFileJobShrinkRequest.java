// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateUploadOSSFileJobShrinkRequest extends TeaModel {
    /**
     * <p>The file name.</p>
     * <blockquote>
     * <p>The file name must end with .txt or .sql, such as test.txt.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test.sql</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The purpose of uploading the attachment. Valid values:</p>
     * <ul>
     * <li><strong>datacorrect</strong>: data change ticket</li>
     * <li><strong>order_info_attachment</strong>: ticket attachment</li>
     * <li><strong>big-file</strong>: batch data import</li>
     * <li><strong>sqlreview</strong>: SQL review</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>datacorrect</p>
     */
    @NameInMap("FileSource")
    public String fileSource;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-1</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The OSS information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("UploadTarget")
    public String uploadTargetShrink;

    public static CreateUploadOSSFileJobShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadOSSFileJobShrinkRequest self = new CreateUploadOSSFileJobShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateUploadOSSFileJobShrinkRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateUploadOSSFileJobShrinkRequest setFileSource(String fileSource) {
        this.fileSource = fileSource;
        return this;
    }
    public String getFileSource() {
        return this.fileSource;
    }

    public CreateUploadOSSFileJobShrinkRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public CreateUploadOSSFileJobShrinkRequest setUploadTargetShrink(String uploadTargetShrink) {
        this.uploadTargetShrink = uploadTargetShrink;
        return this;
    }
    public String getUploadTargetShrink() {
        return this.uploadTargetShrink;
    }

}
