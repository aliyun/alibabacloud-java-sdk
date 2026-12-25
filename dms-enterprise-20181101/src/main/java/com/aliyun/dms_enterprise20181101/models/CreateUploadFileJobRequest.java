// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateUploadFileJobRequest extends TeaModel {
    /**
     * <p>The file name.</p>
     * <blockquote>
     * <p>The file name must end with .txt or .sql, such as test.txt or test.sql.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test.txt</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The purpose of the uploaded attachment. Valid values:</p>
     * <ul>
     * <li><strong>datacorrect</strong>: Data change ticket.</li>
     * <li><strong>order_info_attachment</strong>: Ticket attachment.</li>
     * <li><strong>big-file</strong>: Batch data import.</li>
     * <li><strong>sqlreview</strong>: SQL review.</li>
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
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The URL of the uploaded attachment. Only HTTP and HTTPS URLs are supported.</p>
     * <blockquote>
     * <p>You can upload an object to a bucket and obtain the shared URL of the object. For more information, see <a href="https://help.aliyun.com/document_detail/195674.html">Share objects</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://XXX.oss-cn-hangzhou.aliyuncs.com/test.txt">https://XXX.oss-cn-hangzhou.aliyuncs.com/test.txt</a></p>
     */
    @NameInMap("UploadURL")
    public String uploadURL;

    public static CreateUploadFileJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadFileJobRequest self = new CreateUploadFileJobRequest();
        return TeaModel.build(map, self);
    }

    public CreateUploadFileJobRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateUploadFileJobRequest setFileSource(String fileSource) {
        this.fileSource = fileSource;
        return this;
    }
    public String getFileSource() {
        return this.fileSource;
    }

    public CreateUploadFileJobRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public CreateUploadFileJobRequest setUploadURL(String uploadURL) {
        this.uploadURL = uploadURL;
        return this;
    }
    public String getUploadURL() {
        return this.uploadURL;
    }

}
